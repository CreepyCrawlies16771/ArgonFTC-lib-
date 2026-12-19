package org.firstinspires.ftc.teamcode.Argon.Schedule;

import android.util.Pair;

import org.firstinspires.ftc.teamcode.Argon.BorrowChecker.BorrowChecker;
import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Element.Behaviour.Behaviour;
import org.firstinspires.ftc.teamcode.Argon.Errors.Error;
import org.firstinspires.ftc.teamcode.Argon.Errors.ErrorType;
import org.firstinspires.ftc.teamcode.Argon.Lifecycle.State;

import java.util.ArrayList;
import java.util.List;

public class Scheduler {

    private final Schedule schedule = new Schedule();
    private final List<Error> runtimeErrors = new ArrayList<>();
    private final List<Pair<Behaviour, Action>> actionUsageList = new ArrayList<>();

    private final BorrowChecker borrowChecker;

    public Scheduler(BorrowChecker borrowChecker) {
        this.borrowChecker = borrowChecker;
    }




    public void update() {
        //Add the next waiting action into the running queue
        if(!schedule.ActionAvaliable()) return;
        schedule.R_next();

        Action update = schedule.R_updateNext();
        State updateState = update.onUpdate();
        if(!(updateState == State.FALIURE || updateState == State.SUCCESS)) return;

        update.onEnd();
        if(updateState == State.FALIURE) ReportFailure(update ,getActionCodeLocation());

        if(update.isReleaseMe()) borrowChecker.releaseActionOwnership(update, );





        schedule.R_pop();

    }

    private static StackTraceElement getActionCodeLocation() {
        StackTraceElement[] traceElements =
                Thread.currentThread().getStackTrace();
        for(StackTraceElement element : traceElements) {
           try{
               Class<?> clazz = Class.forName(element.getClassName());
               if(Action.class.isAssignableFrom(clazz)
                    && clazz != Action.class) {
                    return element;
               }
           } catch (ClassNotFoundException ignored) {

           }
        }
        return null;
    }
     private void ReportFailure(Action action, StackTraceElement stackTrace) {
        Error error = new Error.Builder()
                .setErrorType(ErrorType.ACTION_FAILED)
                .affectedAction(action)
                .affectedPart(action.getRequiredParts())
                .stackTrace(stackTrace)
                .build();
        runtimeErrors.add(error);
     }





}
