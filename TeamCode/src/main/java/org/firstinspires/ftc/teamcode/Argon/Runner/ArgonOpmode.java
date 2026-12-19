package org.firstinspires.ftc.teamcode.Argon.Runner;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Argon.BorrowChecker.BorrowChecker;
import org.firstinspires.ftc.teamcode.Argon.Schedule.Scheduler;

public abstract class ArgonOpmode<T extends OpModeType> extends OpMode {

    public abstract void onInit();
    public abstract void onLoop();

    protected T opMopeType;

    final BorrowChecker borrowChecker = new BorrowChecker();
    final Scheduler scheduler = new Scheduler(borrowChecker);

    @Override
    public void init() {
        onInit();
    }



    @Override
    public void loop() {
        scheduler.update();
        onLoop();
    }
}
