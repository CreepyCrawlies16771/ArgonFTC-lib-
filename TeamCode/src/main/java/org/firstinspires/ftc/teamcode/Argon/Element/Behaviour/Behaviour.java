package org.firstinspires.ftc.teamcode.Argon.Element.Behaviour;

import android.util.Pair;

import org.firstinspires.ftc.teamcode.Argon.BorrowChecker.BorrowChecker;
import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Errors.Error;

import java.util.ArrayList;
import java.util.List;

public abstract class Behaviour {
    List<Action> actions = new ArrayList<>();

    private final BorrowChecker borrowCheckerInstance;

    public Behaviour(BorrowChecker borrowChecker) {
        this.borrowCheckerInstance = borrowChecker;
    }
    public void call(Action action) {
        Pair<Error, Action> result = borrowCheckerInstance.takeActionOwnership(action, this);
        if(result.first != null) return;
        actions.add(result.second);
    }
}
