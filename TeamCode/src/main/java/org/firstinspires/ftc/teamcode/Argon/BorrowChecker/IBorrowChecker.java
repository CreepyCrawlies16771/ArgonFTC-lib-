package org.firstinspires.ftc.teamcode.Argon.BorrowChecker;

import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Element.Behaviour.Behaviour;
import org.firstinspires.ftc.teamcode.Argon.Element.Part.Part;

public interface IBorrowChecker {
    boolean canUse(Action action, Part part);
    boolean running(Action action);
    void addDependency(Behaviour behaviour, Action action, Part part);
    boolean checkDependency(Behaviour behaviour, Action action);
    boolean checkDependency(Action action, Part part);

    Behaviour getBehavUsages(Action action);
    Part getPartUsages(Action action);
}
