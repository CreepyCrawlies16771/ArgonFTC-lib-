package org.firstinspires.ftc.teamcode.Argon.Element.Action;

import org.firstinspires.ftc.teamcode.Argon.Element.Part.Part;

public abstract class Action2<P1 extends Part, P2 extends Part> extends Action {

    protected P1 firstPart;
    protected P2 secondPart;

    public Action2(P1 firstPart, P2 secondPart) {
        super(firstPart, secondPart);
        this.firstPart = firstPart;
        this.secondPart = secondPart;
    }

}
