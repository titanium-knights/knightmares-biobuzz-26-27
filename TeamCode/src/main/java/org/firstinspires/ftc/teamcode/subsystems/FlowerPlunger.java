package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.config.Config;

public class FlowerPlunger {
    private boolean down;

    private Servo servoLeft; // doesn't work
    private Servo servoRight;

    public FlowerPlunger(HardwareMap hmap) {
        this.servoLeft = hmap.get(Servo.class, Config.LEFT_FLOWER_BAR);
        this.servoRight = hmap.get(Servo.class, Config.RIGHT_FLOWER_BAR);

        raise();
        this.down = false;
    }

    public void toggle() {
        if (down) {
            raise();
        } else {
            lower();
        }

        down = !down;
    }

    public void raise() {
        servoLeft.setPosition(0.60);
        servoRight.setPosition(0.58);
    }

    public void lower() {
        servoLeft.setPosition(0);
        servoRight.setPosition(0.0);
    }
}
