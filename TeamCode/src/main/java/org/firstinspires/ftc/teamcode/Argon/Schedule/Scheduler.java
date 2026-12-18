package org.firstinspires.ftc.teamcode.Argon.Schedule;

import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Lifecycle.State;

public class Scheduler {

    private Schedule schedule = new Schedule();
    private

    public void update() {
        //Add the next waiting action into the running queue
        if(!schedule.ActionAvaliable()) return;
        schedule.R_next();

        Action update = schedule.R_updateNext();
        State updateState = update.onUpdate();
        if(updateState == State.FALIURE || updateState == State.SUCCESS) {
            update.onEnd();
            if(updateState == State.FALIURE) ReportFailure();
            schedule.R_pop();
        }

    }

     void ReportFailure() {

     }



}
