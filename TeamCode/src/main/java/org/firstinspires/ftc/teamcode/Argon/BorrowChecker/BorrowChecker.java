package org.firstinspires.ftc.teamcode.Argon.BorrowChecker;

import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Element.Behaviour.Behaviour;
import org.firstinspires.ftc.teamcode.Argon.Element.Part.Part;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class BorrowChecker implements IBorrowChecker{

    private LinkedHashMap<Behaviour, HashMap<Action, Part>> connections = new LinkedHashMap<>();

    @Override
    public boolean canUse(Action action, Part part) {
        return false;
    }

    @Override
    public boolean running(Action action) {
        return false;
    }

    @Override
    public void addDependency(Behaviour behaviour, Action action, Part part) {

    }

    @Override
    public boolean checkDependency(Behaviour behaviour, Action action) {
        return false;
    }

    @Override
    public boolean checkDependency(Action action, Part part) {
        return false;
    }

    @Override
    public Behaviour getBehavUsages(Action action) {
        return null;
    }

    @Override
    public Part getPartUsages(Action action) {
        return null;
    }
}
