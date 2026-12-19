
package org.firstinspires.ftc.teamcode.Argon.Element.Action;

import org.firstinspires.ftc.teamcode.Argon.Element.Part.Part;
import org.firstinspires.ftc.teamcode.Argon.Lifecycle.State;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import lombok.Getter;

public abstract class Action {


    @Getter
    private final List<Part> requiredParts;

    private long startTime;
    private long endTime;

    @Getter
    private boolean releaseMe = false;

    private boolean started;
    private boolean ended;

    protected Action(Part... parts) {
        this.requiredParts = Collections.unmodifiableList(
                new ArrayList<>(Arrays.asList(parts))
        );
    }

    private void startTimer() {
        startTime = System.nanoTime();
        started = true;
        ended = false;
    }

    private void stopTimer() {
        if (!started || ended) return;

        endTime = System.nanoTime();
        ended = true;
    }

    public long getElapsedNanos() {
        if (!started) return 0;

        long end = ended ? endTime : System.nanoTime();
        return end - startTime;
    }

    public double getElapsedSeconds() {
        return getElapsedNanos() / 1_000_000_000.0;
    }

    public State onInit() {
        startTimer();
        return State.STARTING;
    }

    public abstract State onUpdate();

    public void onEnd() {
        stopTimer();
        releaseMe = true;
    }
}
