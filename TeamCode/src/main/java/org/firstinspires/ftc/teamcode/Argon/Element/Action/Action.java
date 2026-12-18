package org.firstinspires.ftc.teamcode.Argon.Element.Action;

import org.firstinspires.ftc.teamcode.Argon.Lifecycle.State;

public abstract class Action {

    private long startTime;
    private long endTime;

    private boolean started;
    private boolean ended;
    private void startTimer() {
        startTime = System.nanoTime();
        started = true;
        ended = false;
    }

    private void stopTimer() {
        if(!started || ended) return;
        endTime = System.nanoTime();
        ended = true;
    }

    public long getElapsedNanos() {
        if(!started) return 0;

        long end = ended ? endTime : System.nanoTime();
        return end - startTime;
    }

    public double getElapsedSeconds() {
        return getElapsedNanos() * 1_000_000L;
    }
    public State onInit(){
        startTimer();
        return State.STARTING;
    }
    public abstract State onUpdate();
    public void onEnd(){
        stopTimer();
    }

}
