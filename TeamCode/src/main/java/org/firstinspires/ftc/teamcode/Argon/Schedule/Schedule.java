
package org.firstinspires.ftc.teamcode.Argon.Schedule;

import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Element.Behaviour.Behaviour;
import org.firstinspires.ftc.teamcode.Argon.Pair;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Schedule {

    private final ArrayList<Action> nonRunningList = new ArrayList<>();
    private final LinkedHashMap<Action, Double> runningList = new LinkedHashMap<>();

    // Behaviour paired with the Actions it scheduled.
    private final ArrayList<Pair<Behaviour, List<Action>>> scheduledTasks =
            new ArrayList<>();

    public void AppendAction(Action action) {
        nonRunningList.add(action);
    }

    public boolean ActionAvailable() {
        return !nonRunningList.isEmpty();
    }

    public boolean isNonRunningListEmpty() {
        return nonRunningList.isEmpty();
    }

    public Action peekNextAction() {
        if (nonRunningList.isEmpty()) {
            return null;
        }

        return nonRunningList.get(0);
    }
    public Action getTopAction() {
        if (nonRunningList.isEmpty()) return null;
        return nonRunningList.get(0);
    }

    public void RemoveAction(Action action) {
        for (int i = 0; i < nonRunningList.size(); i++) {
            if (nonRunningList.get(i) == action) {
                nonRunningList.remove(i);
                return;
            }
        }
    }

    public int GetActionWaitingPosition(Action action) {
        for (int i = 0; i < nonRunningList.size(); i++) {
            if (nonRunningList.get(i) == action) {
                return i;
            }
        }
        return -1;
    }

    public void R_next() {
        if (nonRunningList.isEmpty()) return;

        Action action = nonRunningList.remove(0);

        runningList.put(action, 0D);
        action.onInit();
    }

    public void R_pop(Action action) {
        if (action != null) {
            runningList.remove(action);
        }
    }

    public Action R_updateNext() {
        if (runningList.isEmpty()) return null;

        Map.Entry<Action, Double> first =
                runningList.entrySet().iterator().next();

        Action action = first.getKey();
        Double value = first.getValue();

        runningList.remove(action);
        runningList.put(action, value);

        return action;
    }

    public void ScheduleActions(List<Action> actions, Behaviour behaviour) {
        scheduledTasks.add(new Pair<>(behaviour, actions));
    }
    public List<Action> getNextTaskedActions() {
        if (scheduledTasks.isEmpty()) return null;
        return scheduledTasks.get(0).second;
    }

    public List<Action> popNextTaskedActions() {
        if (scheduledTasks.isEmpty()) return null;
        return scheduledTasks.remove(0).second;
    }

    public Behaviour getNextTaskedBehaviour() {
        if (scheduledTasks.isEmpty()) return null;
        return scheduledTasks.get(0).first;
    }

    public Behaviour popNextTaskedBehaviour() {
        if (scheduledTasks.isEmpty()) return null;
        return scheduledTasks.remove(0).first;
    }
}
