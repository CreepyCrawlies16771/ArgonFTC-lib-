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
                    && error.getElapsedTime() != null;
        }
    },
    DOUBLE_ACTION_ACCESS {
        public boolean validate(Error error) {
            return error.getBehaviour() != null
                    && error.getAction() != null;
        }
    },
    DOUBLE_PART_ACCESS {
        public boolean validate(Error error) {
            return error.getAction() != null
                    && error.getPart() != null;
        }
    },
    UNREGISTERED_PART {
        public boolean validate(Error error) {
            return error.getPart() != null;
        }
    };



    public abstract boolean validate(Error error);
}
