package org.firstinspires.ftc.teamcode.Argon.Schedule;

import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Lifecycle.State;

public class Scheduler {

    private Schedule schedule = new Schedule();


    public void update() {
        //Add the next waiting action into the running queue
        if(!schedule.ActionAvaliable()) return;
        schedule.R_next();

        Action update = schedule.R_updateNext();
        State updateState = update.onUpdate();
        if(!(updateState == State.FALIURE || updateState == State.SUCCESS)) return;

        update.onEnd();
        if(updateState == State.FALIURE) ReportFailure();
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
     private void ReportFailure() {
        StackTraceElement location = getActionCodeLocation();

        if(location != null) {
            String className = location.getClassName();
            String methodName = location.getMethodName();
            String fileName = location.getFileName();
            int lineNumber = location.getLineNumber();
        }
     }





}
