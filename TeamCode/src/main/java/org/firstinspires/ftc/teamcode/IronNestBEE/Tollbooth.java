package org.firstinspires.ftc.teamcode.IronNestBEE;

import com.pedropathing.ivy.Command;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import javax.tools.Tool;
public class Tollbooth {
    private final Servo servo;
    private Timer timer;
    private boolean timerUsed;

    private double launchAdjustState = 0;

    public Tollbooth(HardwareMap hardwareMap, boolean inverse){
        if(inverse) {
            servo = hardwareMap.get(Servo.class, "tollBoothL");
        }else{
            servo = hardwareMap.get(Servo.class, "tollBoothR");
        }
    }
    public void open(boolean inverse){
        if(inverse) {
            servo.setPosition(0.2);
        }else{
            servo.setPosition(0.575);
        }

    }
    public void close(boolean inverse){
        if(inverse) {
            servo.setPosition(0.525);
        }else{
            servo.setPosition(0.25);
        }
    }
    public Command Hold(Gamepad gamepad, Gamepad secondaryGamepad, boolean inverse){
        timer = new Timer();
        return Command.build()
                .setExecute(()->{
                    if (gamepad.dpad_down || secondaryGamepad.dpad_down) {
                        // pollen position
                        launchAdjustState = 0;
                    }
                    if (gamepad.dpad_up || secondaryGamepad.dpad_up) {
                        // nectar position
                        launchAdjustState = 1;
                    }
                    if (gamepad.dpad_right || secondaryGamepad.dpad_right) {
                        // receiving position
                        launchAdjustState = 2;
                    }
                    if(gamepad.right_trigger>0.2 || gamepad.right_bumper){

                        if(!timerUsed){
                            timer.reset();
                            timerUsed = true;
                        }
                        // Wait a certain amount of time depending on what we're firing, unless we're already spun up
                        if((launchAdjustState == 1 && timer.seconds() >= 1.5) || (launchAdjustState == 0 && timer.seconds() >= 0.8) || launchAdjustState == 2 || secondaryGamepad.right_trigger>0.2 || gamepad.left_bumper) {
                            this.open(inverse);
                        }

                    }else{
                        this.close(inverse);
                        timerUsed = false;
                    }
                }).requiring(this);
    }
    public Command autoHold(double time, boolean inverse){
        timer = new Timer();
        return Command.build()
                .setStart(()->{timer.reset();})
                .setExecute(()->{this.open(inverse);})
                .setDone(()->timer.seconds() >= time)
                .setEnd(endCondition -> this.close(inverse))
                .requiring(this);
    }
}
