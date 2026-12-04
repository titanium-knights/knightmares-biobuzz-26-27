package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerPlunger {
    private boolean down;

    private Servo servoLeft;
    private Servo servoRight;

    public FlowerPlunger(HardwareMap hmap) {
        this.servoLeft = hmap.get(Servo.class, "flower_bar_l");
        this.servoRight = hmap.get(Servo.class, "flower_bar_r");

        this.servoLeft.setPosition(0.75);
        this.servoRight.setPosition(0.34);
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
        servoLeft.setPosition(0.75);
        servoRight.setPosition(0.34);
    }

    public void lower() {
        servoLeft.setPosition(0);
        servoRight.setPosition(0.76);
    }
}
