package org.firstinspires.ftc.teamcode.Argon.Errors;

public enum ErrorType {
    ACTION_FAILED {
        public boolean validate(Error error) {
            return error.getAction() != null
                    && error.getPart() != null;
        }
    },
    PART_UNAVAILABLE {
        public boolean validate(Error error) {
            return error.getAction() != null
                && error.getPart() != null;
        }
    },
    TIMEOUT {
        public boolean validate(Error error) {
            return error.getAction() != null
                    && error.getDuration() != null;
        }
    };

    public abstract boolean validate(Error error);
}
