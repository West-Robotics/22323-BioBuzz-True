package org.firstinspires.ftc.teamcode.IronNestBEE;

import androidx.annotation.NonNull;

import com.pedropathing.ivy.Command;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
private final DcMotorEx Intake;
    private Timer timer;
public Intake(@NonNull HardwareMap hardwareMap){
    Intake = hardwareMap.get(DcMotorEx.class, "intake");
}

public void spin(){
    Intake.setPower(-1);
}
public void stop(){
    Intake.setPower(0);
}
public void spinBack(){
    Intake.setPower(1);
}
public void spin(double power){
    Intake.setPower(power);
}
public double getSpeed(){
    return Intake.getVelocity();
}
public void setSpeed(double speed){
    Intake.setVelocity(speed);
}
public Command IntakeIt(Gamepad gamepad, Gamepad secondaryGamepad){
    return Command.build()
            .setExecute(()->{
                if(gamepad.right_bumper || gamepad.left_trigger>.2 || secondaryGamepad.left_trigger>.2){
                    this.spin();
                }else{
                    if(gamepad.dpad_left || secondaryGamepad.left_bumper){
                        this.spinBack();
                    }
                    this.stop();
                }
            }).requiring(this);
}

    public Command autoTake(double seconds){
        timer = new Timer();
        return Command.build()
                .setStart(()->{timer.reset();})
                .setExecute(this::spin)
                .setDone(()->timer.seconds() >= seconds)
                .setEnd(endCondition -> this.stop())
                .requiring(this);
    }
}
