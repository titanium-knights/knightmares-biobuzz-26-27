package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.config.Config;
import org.firstinspires.ftc.teamcode.macros.ScoreMacro;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.BallDeterminer;
import org.firstinspires.ftc.teamcode.utilities.SubsystemManager;

import java.util.Locale;

@TeleOp(name = "TeleOp")
public class Teleop extends OpMode {

    double driveSpeedModifier = 1.0;

    double shootSpeed = Config.SMALL_SHOOTER_RPM;

    private SubsystemManager subsystemManager;
    private ScoreMacro scoreMacro;
    private Follower follower;

    // Corner pose for resetting position when driven into the corner (x=0, y=0, heading=0 rad)
    private static final Pose CORNER_POSE = new Pose(0, 0, 0);

    @Override
    public void init() {
        subsystemManager = new SubsystemManager(hardwareMap, telemetry);
        scoreMacro = new ScoreMacro(telemetry, subsystemManager.shooters, subsystemManager.intake, subsystemManager.ballSorter);

        follower = Constants.create(hardwareMap);
        follower.setPose(CORNER_POSE);
        follower.update();

        telemetry.addLine("67");
        telemetry.update();
    }

    @Override
    public void loop() {
        subsystemManager.drive.move(
            gamepad1.left_stick_x * driveSpeedModifier,
            -gamepad1.left_stick_y * driveSpeedModifier, // negated bc y value is opposite on the stick
            gamepad1.right_stick_x * driveSpeedModifier
        );

        if (gamepad1.dpadUpWasPressed())
            driveSpeedModifier = 1.0;
        if (gamepad1.dpadDownWasPressed())
            driveSpeedModifier = 0.5;
        telemetry.addLine(String.format(Locale.ENGLISH, "modifier = %f", driveSpeedModifier));


//        ====================================== TUNING STUFF ======================================
/*
        if (gamepad1.dpadRightWasPressed())
            shootSpeed += 100;
        if (gamepad1.dpadLeftWasPressed())
            shootSpeed -= 100;

        PIDFCoefficients smallPIDFNew = subsystemManager.shooters.getSmallPIDFNew();
        PIDFCoefficients smallPIDFOriginal = subsystemManager.shooters.getSmallPIDFOriginal();

        telemetry.addLine("---- small ----");
        telemetry.addLine("   old      new");
        telemetry.addLine(String.format(Locale.ENGLISH, "P: %.04f | %.04f", smallPIDFOriginal.p, smallPIDFNew.p));
        telemetry.addLine(String.format(Locale.ENGLISH, "I: %.04f | %.04f", smallPIDFOriginal.i, smallPIDFNew.i));
        telemetry.addLine(String.format(Locale.ENGLISH, "D: %.04f | %.04f", smallPIDFOriginal.d, smallPIDFNew.d));
        telemetry.addLine(String.format(Locale.ENGLISH, "F: %.04f | %.04f", smallPIDFOriginal.f, smallPIDFNew.f));

        telemetry.addLine("shot sped = " + shootSpeed);

        if (gamepad2.dpadUpWasPressed())
            subsystemManager.shooters.setSmallP(subsystemManager.shooters.getSmallP() + 0.25);
        if (gamepad2.dpadDownWasPressed())
            subsystemManager.shooters.setSmallP(subsystemManager.shooters.getSmallP() - 0.25);

        if (gamepad2.dpadRightWasPressed())
            subsystemManager.shooters.setSmallD(subsystemManager.shooters.getSmallD() + 0.25);
        if (gamepad2.dpadLeftWasPressed())
            subsystemManager.shooters.setSmallD(subsystemManager.shooters.getSmallD() - 0.25);

        if (gamepad2.yWasPressed())
            subsystemManager.shooters.setSmallI(subsystemManager.shooters.getSmallI() + 0.25);
        if (gamepad2.aWasPressed())
            subsystemManager.shooters.setSmallI(subsystemManager.shooters.getSmallI() - 0.25);

        if (gamepad2.bWasPressed())
            subsystemManager.shooters.setSmallF(subsystemManager.shooters.getSmallF() + 0.25);
        if (gamepad2.xWasPressed())
            subsystemManager.shooters.setSmallF(subsystemManager.shooters.getSmallF() - 0.25);

*/
//      ==================================== END OF TUNING STUFF ===================================


        scoreMacro.update(gamepad1.left_trigger_pressed || gamepad2.left_trigger_pressed);
//        if (gamepad1.left_trigger_pressed || gamepad2.left_trigger_pressed) {
//          subsystemManager.shooters.shootSmall();
//        }
//        else subsystemManager.shooters.stopSmall();

        if (gamepad1.right_trigger_pressed || gamepad2.right_trigger_pressed) {
          subsystemManager.intake.intakeRun();
        } else if (gamepad1.right_bumper || gamepad2.right_bumper) {
            subsystemManager.intake.intakeReversed();
        } else subsystemManager.intake.intakeStop();

//        BallDeterminer.BallType ball = subsystemManager.ballDeterminer.determine();

        if (gamepad1.b || gamepad2.b) {
            subsystemManager.ballSorter.pushPollen();
        }

        if (gamepad1.aWasPressed() || gamepad2.aWasPressed())
            subsystemManager.flowerPlunger.toggle();

        // Update Pedro Pathing localizer
        follower.update();

        // When driven into a corner, press X on gamepad1 or gamepad2 to reset pose to the corner
        if (gamepad1.xWasPressed() || gamepad2.xWasPressed()) {
            follower.setPose(CORNER_POSE);
        }

        // Display robot position on telemetry using Pedro's pose
        Pose pose = follower.pose();
        telemetry.addData("Pedro X", pose.x());
        telemetry.addData("Pedro Y", pose.y());
        telemetry.addData("Pedro Heading (deg)", Math.toDegrees(pose.heading()));
        telemetry.addData("Pedro Heading (rad)", pose.heading());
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
