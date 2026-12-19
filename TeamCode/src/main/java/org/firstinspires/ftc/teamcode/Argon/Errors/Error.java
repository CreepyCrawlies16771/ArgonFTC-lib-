package org.firstinspires.ftc.teamcode.Argon.Errors;


import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;

public class Error {
    private final ErrorType type;
    private final Action action;
    private final Object part;
    private final StackTraceElement location;
    private final Long duration;

    public Error(
            ErrorType type,
            Action action,
            Object part,
            StackTraceElement location,
            Long duration
    ) {
        this.type = type;
        this.action = action;
        this.part = part;
        this.location = location;
        this.duration = duration;

        if (!type.validate(this)) {
            throw new IllegalArgumentException(
                    "Missing required information for " + type
            );
        }
    }

    public ErrorType getType() { return type; }
    public Action getAction() { return action; }
    public Object getPart() { return part; }
    public StackTraceElement getLocation() { return location; }
    public Long getDuration() { return duration; }


}
