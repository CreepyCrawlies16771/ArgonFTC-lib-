
package org.firstinspires.ftc.teamcode.Argon.Errors;

import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Element.Behaviour.Behaviour;
import org.firstinspires.ftc.teamcode.Argon.Element.Part.Part;

import java.util.List;

import lombok.Getter;

@Getter
public class Error {

    private final ErrorType type;
    private final Action action;
    private final List<Part> part;
    private final StackTraceElement location;
    private final int lineNumber;
    private final Long elapsedTime;
    private final Behaviour behaviour;

    public Error(Builder builder) {
        this.type = builder.type;
        this.action = builder.action;
        this.part = builder.part;
        this.location = builder.location;
        this.elapsedTime = builder.elapsedTime;
        this.lineNumber = builder.lineNumber;
        this.behaviour = builder.behaviour;

        if (type == null) {
            throw new IllegalArgumentException("Error type cannot be null");
        }

        if (!type.validate(this)) {
            throw new IllegalArgumentException(
                    "Missing required information for " + type
            );
        }
    }



    public static class Builder {

        private ErrorType type;
        private Action action;
        private List<Part> part;
        private StackTraceElement location;
        private Long elapsedTime;
        private int lineNumber;
        private Behaviour behaviour;

        /** Sets the type of error being created. */
        public Builder setErrorType(ErrorType errorType) {
            this.type = errorType;
            return this;
        }

        /** Sets the Action responsible for the error. */
        public Builder affectedAction(Action affectedAction) {
            this.action = affectedAction;
            return this;
        }

        /** Sets the Part associated with the error. */
        public Builder affectedPart(List<Part> affectedPart) {
            this.part = affectedPart;
            return this;
        }

        public Builder affectedBehaviour(Behaviour behaviour) {
            this.behaviour = behaviour;
            return this;
        }

        /** Sets the source-code location where the error occurred. */
        public Builder stackTrace(StackTraceElement stackTraceElement) {
            StackTraceElement location = stackTraceElement;

            if(location != null) {
                //methodName = location.getMethodName();
                //fileName = location.getFileName();
                lineNumber = location.getLineNumber();
            }
            return this;
        }


        /** Sets the elapsed time associated with the error. */
        public Builder elapsedTime(long elapsedTime) {
            this.elapsedTime = elapsedTime;
            return this;
        }

        /** Validates and creates the Error. */
        public Error build() {
            return new Error(this);
        }
    }
}
