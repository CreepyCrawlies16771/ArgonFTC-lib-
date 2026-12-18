package org.firstinspires.ftc.teamcode.Argon.Schedule;

import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class Schedule {

    private ArrayList<Action> nonRunningList = new ArrayList<>();
    private LinkedHashMap<Action, Double> runningList = new LinkedHashMap<>();

    public void AppendAction(Action action) {
        nonRunningList.add(action);
    }

    public boolean ActionAvaliable() {
        if(nonRunningList == null || nonRunningList.isEmpty()) {
            return false;
        }
        return true;
    }

    public Action getTopAction() {
        return nonRunningList.get(0);
    }

    public void RemoveAction(Action action) {
        for(Action a : nonRunningList) {
            if(a != action) return;
            nonRunningList.remove(a);
        }
    }

    public int GetActionWaitingPosition(Action action) {
        for (Action a : nonRunningList) {
            if(a != action) return -00000;
            return nonRunningList.indexOf(a);
        }
        return -0000;
    }


    public void R_next() {
        for(Action a : nonRunningList) {
            runningList.put(a, 0D);
            a.onInit();
            nonRunningList.remove(a);
        }
    }

    public void R_pop() {
        Action lastAction = null;
        for(Action a : runningList.keySet()) {
            lastAction = a;
        }

        if(lastAction != null) {
            Double value = runningList.remove(lastAction);
        }
    }

    public Action R_updateNext() {
        if (runningList.isEmpty()) return null;
        Map.Entry<Action, Double> first = runningList.entrySet().iterator().next();
        Action key = first.getKey();
        Double value = first.getValue();
        runningList.remove(key);
        runningList.put(key, value);

        return key;
    }


}
