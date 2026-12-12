package org.firstinspires.ftc.teamcode.auton.pedro;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "v2", group = "Autonomous")
public class v2 extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(55.7924, 8.7267, 90);
    private final Pose prepareToShoot1 = poseFactory.of(56, 13, 90);
    private final Pose goToPositionIntake1 = poseFactory.of(29.9676, 9.9, 180);
    private final Pose goIntake1 = poseFactory.of(8.9183, 9.9, 180);
    private final Pose goBackToShootStart = poseFactory.of(8.9183, 9.9, 180);
    private final Pose goBackToShoot = poseFactory.of(54, 14.8211, 90);
    private final Pose goBackToShootControl1 = poseFactory.of(21.2821, 26.1614, 0);
    private final Pose lineUpToPark = poseFactory.of(55.7924, 8.7267, 90);
    private final Pose parkStart = poseFactory.of(55.7924, 8.7267, 90);
    private final Pose park = poseFactory.of(10.1748, 95.9085, 0);
    private final Pose parkControl1 = poseFactory.of(19.4106, 18.2237, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, prepareToShoot1()),
                follow(follower, goToPositionIntake1()),
                follow(follower, goIntake1()),
                follow(follower, goBackToShoot()),
                follow(follower, lineUpToPark()),
                follow(follower, park())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path prepareToShoot1() {
        return Paths.line(start, prepareToShoot1).constant(prepareToShoot1);
    }

    public Path goToPositionIntake1() {
        return Paths.line(prepareToShoot1, goToPositionIntake1).constant(goToPositionIntake1);
    }

    public Path goIntake1() {
        return Paths.line(goToPositionIntake1, goIntake1).constant(goIntake1);
    }

    public Path goBackToShoot() {
        return Paths.curve(goBackToShootStart, goBackToShootControl1, goBackToShoot).linear(goBackToShootStart, goBackToShoot);
    }

    public Path lineUpToPark() {
        return Paths.line(goBackToShoot, lineUpToPark).constant(lineUpToPark);
    }

    public Path park() {
        return Paths.curve(parkStart, parkControl1, park).linear(parkStart, park);
    }
}
