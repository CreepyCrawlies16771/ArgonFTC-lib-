package org.firstinspires.ftc.teamcode.Argon.BorrowChecker;

import android.util.Pair;

import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Element.Behaviour.Behaviour;
import org.firstinspires.ftc.teamcode.Argon.Element.Part.Part;
import org.firstinspires.ftc.teamcode.Argon.Errors.Error;
import org.firstinspires.ftc.teamcode.Argon.Errors.ErrorType;

import java.util.HashMap;

public class BorrowChecker {
    private final HashMap<Action, Behaviour> actionPool = new HashMap<>();
    private final HashMap<Part, Action> partPool = new HashMap<>();

    public boolean isActionAvailable(Action action) {
        return actionPool.containsKey(action);
    }

    public Pair<Error,Action> takeActionOwnership(Action action, Behaviour behaviour) {
        if(!actionPool.containsKey(action)) {
            actionPool.put(action, null);
        }

        if(isActionAvailable(action)) {
            actionPool.replace(action, behaviour);
            return new Pair<>(null, action);
        } else {
            Error error = new Error.Builder()
                    .affectedAction(action)
                    .affectedBehaviour(behaviour)
                    .setErrorType(ErrorType.DOUBLE_ACTION_ACCESS)
                    .build();
            return new Pair<>(error, null);
        }
    }

    public void releaseActionOwnership(Action action, Behaviour behaviour) {
        if(actionPool.containsValue(behaviour)) {
            actionPool.replace(action, behaviour, null);
        }
    }


}
