package org.firstinspires.ftc.teamcode.Argon.Errors;

import lombok.Getter;

public class ErrorHandler {

    @Getter
    private final ErrorHandler INSTANCE;

    private final Error error;
    public ErrorHandler(Error error) {
        INSTANCE = new ErrorHandler(error);
        this.error = error;
    }



}
