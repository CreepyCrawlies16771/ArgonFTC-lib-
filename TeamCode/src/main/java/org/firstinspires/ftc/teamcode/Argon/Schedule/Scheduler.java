
package org.firstinspires.ftc.teamcode.Argon.Schedule;

import org.firstinspires.ftc.teamcode.Argon.BorrowChecker.BorrowChecker;
import org.firstinspires.ftc.teamcode.Argon.BorrowChecker.BorrowResult;
import org.firstinspires.ftc.teamcode.Argon.Element.Action.Action;
import org.firstinspires.ftc.teamcode.Argon.Element.Part.Part;
import org.firstinspires.ftc.teamcode.Argon.Errors.Error;
import org.firstinspires.ftc.teamcode.Argon.Lifecycle.State;

import java.util.ArrayList;
import java.util.List;

public class Scheduler {

    private final Schedule schedule = new Schedule();
    private final List<Error> runtimeErrors = new ArrayList<>();

    private final BorrowChecker borrowChecker;

    public Scheduler(BorrowChecker borrowChecker) {
        this.borrowChecker = borrowChecker;
    }

    public void update() {

        // Try to admit one waiting Action.
        if (schedule.ActionAvailable()) {

            Action next = schedule.peekNextAction();
            List<Part> acquiredParts = new ArrayList<>();
            boolean acquiredAll = true;

            // Acquire every required Part before starting the Action.
            for (Part part : next.getRequiredParts()) {

                BorrowResult<Error, Part> result =
                        borrowChecker.takePartOwnerShip(part, next);

                if (result.getFirst() != null) {
                    runtimeErrors.add(result.getFirst());
                    acquiredAll = false;
                    break;
                }

                acquiredParts.add(part);
            }

            // Roll back partial ownership if acquisition failed.
            if (!acquiredAll) {
                for (Part part : acquiredParts) {
                    borrowChecker.releasePartOwnership(part, next);
                }
            } else {
                // Moves the Action into the running queue and calls onInit().
                schedule.R_next();
            }
        }

        // Update a running Action, even if no waiting Actions exist.
        Action update = schedule.R_updateNext();

        if (update == null) {
            return;
        }

        State updateState = update.onUpdate();

        // Keep the Action running if it hasn't finished.
        if (updateState != State.FALIURE &&
                updateState != State.SUCCESS) {
            return;
        }

        // Finish the Action.
        update.onEnd();

        if (updateState == State.FALIURE) {
            ReportFailure(update);
        }

        // Release its Parts only when requested by the Action.
        if (update.isReleaseMe()) {
            for (Part part : update.getRequiredParts()) {
                borrowChecker.releasePartOwnership(part, update);
            }
        }

        schedule.R_pop(update);
    }

    private void ReportFailure(Action action) {
        Error error = new Error.Builder()
                .setErrorType(
                        org.firstinspires.ftc.teamcode.Argon.Errors.ErrorType.ACTION_FAILED
                )
                .affectedAction(action)
                .affectedPart(action.getRequiredParts())
                .build();

        runtimeErrors.add(error);
    }
}
