package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.BallDeterminer;
import org.firstinspires.ftc.teamcode.utilities.SubsystemManager;

import java.util.Locale;

@TeleOp(name = "TeleOp")
public class Teleop extends OpMode {

    double driveDirectionModifier = 1.0;
    double driveSpeedModifier = 1.0;

    int shootSpeed;

    private SubsystemManager subsystemManager;

    @Override
    public void init() {
        subsystemManager = new SubsystemManager(hardwareMap, telemetry);

        telemetry.addLine("67");
        telemetry.update();
    }

    @Override
    public void loop() {
        subsystemManager.drive.move(
            gamepad1.left_stick_x * (driveDirectionModifier * driveSpeedModifier),
            -gamepad1.left_stick_y * (driveDirectionModifier * driveSpeedModifier), // negated bc y value is opposite on the stick
            gamepad1.right_stick_x * (driveDirectionModifier * driveSpeedModifier)
        );

        if (gamepad1.rightBumperWasPressed())
            driveDirectionModifier *= -1;

        if (gamepad1.dpadUpWasPressed())
            driveSpeedModifier = 1.0;
        if (gamepad1.dpadDownWasPressed())
            driveSpeedModifier = 0.5;

        if (gamepad1.dpadRightWasPressed())
            shootSpeed += 100;
        if (gamepad1.dpadLeftWasPressed())
            shootSpeed -= 100;

        telemetry.addLine("shot sped = " + shootSpeed);


        telemetry.addLine(String.format(Locale.ENGLISH, "modifier = %f", (driveDirectionModifier * driveSpeedModifier)));

//        if (gamepad1.right_trigger_pressed) subsystemManager.shooters.shootBoth();
//        else subsystemManager.shooters.stopBoth();

        if (gamepad1.right_trigger_pressed) subsystemManager.shooters.shootLarge(shootSpeed);
        else subsystemManager.shooters.stopLarge();

        if (gamepad1.left_trigger_pressed) subsystemManager.shooters.shootSmall(shootSpeed);
        else subsystemManager.shooters.stopSmall();

        if (gamepad1.x) subsystemManager.intake.intakeRun();
        else subsystemManager.intake.intakeStop();

        BallDeterminer.BallType ball = subsystemManager.ballDeterminer.determine();

        if (gamepad1.b) {
            subsystemManager.ballSorter.pushPollen();
        } else {
            subsystemManager.ballSorter.sort(ball);
        }

        telemetry.addLine(String.valueOf(ball));

        if (gamepad1.aWasPressed())
            subsystemManager.flowerPlunger.toggle();



//        if (gamepad1.left_trigger_pressed) {
//            subsystemManager.intake.intakeRun();
//        } else if (gamepad1.left_bumper) {
//            subsystemManager.intake.intakeReversed();
//        } else {
//            subsystemManager.intake.intakeStop();
//        }

//        if (gamepad1.rightTriggerWasPressed()) subsystemManager.scoreMacro.start();
//        if (gamepad1.rightTriggerWasReleased()) subsystemManager.scoreMacro.stop();
//        subsystemManager.scoreMacro.update();

        telemetry.update();
    }
}

/*
Gamepad 1:
rt-intake
lt-outtake
joysticks-movement
x - set yaw angle
y - go to yaw angle

Gamepad 2:
rt-intake
lt-outtake
ld-left gate
rd-right gate
ud-both gate
rb-right shooter
lb-left shooter


 */
