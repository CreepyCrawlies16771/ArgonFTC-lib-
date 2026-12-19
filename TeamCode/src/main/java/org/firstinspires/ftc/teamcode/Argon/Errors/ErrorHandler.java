package org.firstinspires.ftc.teamcode.Argon.Errors;

import lombok.Getter;

//TODO
//Put this where the scheduler will run.
public class ErrorHandler {

    @Getter
    private final ErrorHandler INSTANCE;

    private final Error error;
    public ErrorHandler(Error error) {
        INSTANCE = new ErrorHandler(error);
        this.error = error;
    }



}
