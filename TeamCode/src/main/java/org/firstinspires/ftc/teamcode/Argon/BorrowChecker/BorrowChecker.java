package org.firstinspires.ftc.teamcode.Argon.BorrowChecker;

import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Element.Behaviour.Behaviour;
import org.firstinspires.ftc.teamcode.Argon.Element.Part.Part;
import org.firstinspires.ftc.teamcode.Argon.Errors.Error;
import org.firstinspires.ftc.teamcode.Argon.Errors.ErrorType;
import org.firstinspires.ftc.teamcode.Argon.Robot.Robot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BorrowChecker {
    private final HashMap<Action, Behaviour> actionPool = new HashMap<>();
    private final HashMap<Part, Action> partPool = new HashMap<>();

    public boolean isActionAvailable(Action action) {
            return actionPool.containsKey(action) && actionPool.get(action) == null;
    }

    /***
     * This should only be called by the scheduler or running opmode
     * @param robot
     */
    public void initPartPool(Robot robot) {
        for(Part part : robot.getRegisteredParts()) {
            partPool.put(part, null);
        }
    }
    public boolean isPartAvailable(Part part) {
        return partPool.containsKey(part) && partPool.get(part) == null;
    }
    //WARNING this does not work for multithreaded code, it will cause a race condtition!
    //TODO When adding multithreads fix race condition
    public BorrowResult<Error,Action> takeActionOwnership(Action action, Behaviour behaviour) {
        if(!actionPool.containsKey(action)) {
            actionPool.put(action, null);
        }

        if(isActionAvailable(action)) {
            actionPool.replace(action, behaviour);
            return new BorrowResult<>(null, action);
        } else {
            Error error = new Error.Builder()
                    .affectedAction(action)
                    .affectedBehaviour(behaviour)
                    .setErrorType(ErrorType.DOUBLE_ACTION_ACCESS)
                    .build();
            return new BorrowResult<>(error, null);
        }
    }

    public boolean releaseActionOwnership(Action action, Behaviour behaviour) {
       return actionPool.replace(action, behaviour, null);
    }

    //WARNING this does not work for multithreaded code, it will cause a race condtition!
    //TODO When adding multithreads fix race condition
    public BorrowResult<Error, Part> takePartOwnerShip(Part part, Action action) {
        if(!partPool.containsKey(part)){
            return new BorrowResult<>(new Error.Builder()
                    .setErrorType(ErrorType.UNREGISTERED_PART)
                    .affectedPart(Collections.singletonList(part))
                    .affectedAction(action)
                    .build()
                    ,null);
        }

        if(isPartAvailable(part)) {
            partPool.replace(part, action);
            return new BorrowResult<>(null, part);
        } else {
            Error error = new Error.Builder()
                    .affectedAction(action)
                    .affectedPart(Collections.singletonList(part))
                    .setErrorType(ErrorType.DOUBLE_PART_ACCESS)
                    .build();
            return new BorrowResult<>(error, null);
        }
    }

    public boolean releasePartOwnership(Part part, Action action) {
            return partPool.replace(part, action, null);
    }

}
