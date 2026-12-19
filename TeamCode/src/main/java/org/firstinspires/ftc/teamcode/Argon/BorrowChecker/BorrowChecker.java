package org.firstinspires.ftc.teamcode.Argon.BorrowChecker;

import android.util.Pair;

import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Element.Behaviour.Behaviour;
import org.firstinspires.ftc.teamcode.Argon.Element.Part.Part;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class BorrowChecker implements IBorrowChecker{

    private LinkedHashMap<Behaviour, List<HashMap<Action, List<Part>>>> connections = new LinkedHashMap<>();


    private Pair<Behaviour, List<Pair<Action, List<Part>>>> getDependencyTree(int depth) {

    }
    private Pair<Behaviour, List<Action>> getBehaviourActionDependency() {

    }
    private Pair<Action, List<Part>> getActionPartDependency() {

    }
    private List<Part> getUsingParts() {

    }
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
