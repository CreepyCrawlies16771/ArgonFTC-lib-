package org.firstinspires.ftc.teamcode.Argon.Element.Action;

import org.firstinspires.ftc.teamcode.Argon.Element.Part.Part;
import org.firstinspires.ftc.teamcode.Argon.Lifecycle.State;

import java.util.Stack;

public abstract class Action1<P extends Part> extends Action{
    protected P reliantPart;

    public Action1(P part) {
        super(part);
        this.reliantPart = part;
    }

    @Override
    public abstract State onUpdate();
}
