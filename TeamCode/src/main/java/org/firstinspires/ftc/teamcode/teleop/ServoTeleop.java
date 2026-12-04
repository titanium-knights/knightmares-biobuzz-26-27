package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.utilities.SubsystemManager;

import java.util.Locale;

@TeleOp(name = "Servo")
public class ServoTeleop extends OpMode {
    private SubsystemManager subsystemManager;
    private Servo servo_l;
    private Servo servo_r;
    private double rot;

    @Override
    public void init() {
        subsystemManager = new SubsystemManager(hardwareMap, telemetry);
        servo_l = hardwareMap.get(Servo.class, "flower_bar_l");
        servo_r = hardwareMap.get(Servo.class, "flower_bar_r");

        rot = servo_r.getPosition();

        telemetry.addLine("67");
        telemetry.update();
    }

    @Override
    public void loop() {
        if (gamepad1.leftTriggerWasPressed()) {
            servo_l.setPosition(0);
            servo_r.setPosition(0.76);
        }
        if (gamepad1.rightTriggerWasPressed()) {
            servo_l.setPosition(0.75);
            servo_r.setPosition(0.34);
        }

        if (gamepad1.dpadUpWasPressed()) {
            rot = Math.min(rot + 0.01, 1.0);
//            rot = 0.5;
//            servo_l.setPosition(0.75);
//            servo_r.setPosition();
        }
        if (gamepad1.dpadDownWasPressed()) {
            rot = Math.max(rot - 0.01, 0);
//            rot = 0;
//            servo_l.setPosition(0);
//            servo_r.setPosition();
        }

//        servo_l.setPosition(rot);
//        servo_r.setPosition(rot);

        telemetry.addLine(String.format(Locale.ENGLISH, "rot = %f", rot));
        telemetry.update();
    }
}
