package org.firstinspires.ftc.teamcode.IronNestBEE;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.groups.Groups;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "BetoWork", group = "TeleOp")
@Config
public class BeeWorkInstructions extends OpMode {
    private DriveTrain bee;
    private Launcher Ln;
    private Intake In;
    private Tollbooth TbR;
    private Tollbooth TbL;
    private FlowerThingy FT;
    private Hood doomAndDespair;
    public static double goalRpm;
    @Override
    public void init() {
        Scheduler.reset();
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        // 2. Initialize them here using hardwareMap
        bee = new DriveTrain(hardwareMap);
        Ln = new Launcher(hardwareMap,telemetry);
        TbR = new Tollbooth(hardwareMap, false);
        TbL = new Tollbooth(hardwareMap,true);
        In = new Intake(hardwareMap);
        FT = new FlowerThingy(hardwareMap);
        doomAndDespair = new Hood(hardwareMap);
    }

    @Override
    public void start() {
        FT.up();
        TbR.close(false);
        TbL.close(true);
        Ln.pollen();
        schedule(
                Groups.loop(
                        bee.Drive(gamepad1)
                                .with(Ln.Launch(gamepad1, gamepad2, goalRpm))
                                .with(TbR.Hold(gamepad1,gamepad2,false))
                                .with(TbL.Hold(gamepad1,gamepad2,true))
                                .with(In.IntakeIt(gamepad1, gamepad2))
                                .with(FT.upDown(gamepad1, gamepad2))
                                .with(doomAndDespair.block(gamepad1, gamepad2))
                )
        );
    }

    @Override
    public void loop() {
        Scheduler.execute();
    }
}