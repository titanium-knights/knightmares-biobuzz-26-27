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

import org.firstinspires.ftc.teamcode.auton.PedroAuton;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "TipsX2", group = "Autonomous")
public class TipsX2 extends PedroAuton {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

//    private final Pose start = poseFactory.of(61.6882, 8.9054, 90);
//    private final Pose prepareToShoot1 = poseFactory.of(56, 13, 90);
//    private final Pose goToPositionIntake1 = poseFactory.of(29.9676, 9.6112, 180);
//    private final Pose goIntake1 = poseFactory.of(15.0, 14, 180);
//    private final Pose goLineUpForSideSwitchStart = poseFactory.of(9.9013, 9.072, 180);
//    private final Pose goLineUpForSideSwitch = poseFactory.of(61.4679, 13.7179, 90);
//    private final Pose goLineUpForSideSwitchControl1 = poseFactory.of(21.2821, 26.1614, 0);
//    private final Pose point5 = poseFactory.of(61.5095, 10.7267, 90);
//    private final Pose point6Start = poseFactory.of(61.5095, 8.7267, 90);
//    private final Pose point6 = poseFactory.of(9.4812, 104.9367, 0);
//    private final Pose point6Control1 = poseFactory.of(13.6934, 26.9781, 0);

//    private final Pose start = poseFactory.of(66.879, 3.9222, 90);
//    private final Pose prepareToShoot1 = poseFactory.of(56, 13, 90);
//    private final Pose goToPositionIntake1 = poseFactory.of(27.3481, 14.237, 180);
//    private final Pose goIntake1 = poseFactory.of(13.858, 14.3114, 180);
//    private final Pose goLineUpForSideSwitchStart = poseFactory.of(13.858, 14.3114, 180);
//    private final Pose goLineUpForSideSwitch = poseFactory.of(67.593, 12.7836, 90);
//    private final Pose point5 = poseFactory.of(67.1156, 9.69, 90);
//    private final Pose point6Start = poseFactory.of(67.1156, 9.69, 90);
//    private final Pose point6 = poseFactory.of(8.5469, 86.8728, 0);
//    private final Pose point6Control1 = poseFactory.of(13.6934, 26.9781, 0);

    private final Pose start = poseFactory.of(61.792, 8.6977, 90);
    private final Pose prepareToShoot1 = poseFactory.of(56, 13, 90);
    private final Pose goToPositionIntake1 = poseFactory.of(28.3862, 9.2539, 180);
    private final Pose goIntake1 = poseFactory.of(9.2902, 9.0169, 180);
    private final Pose goLineUpForSideSwitchStart = poseFactory.of(9.2902, 9.0169, 180);
    private final Pose goLineUpForSideSwitch = poseFactory.of(59.4929, 26.435, -90);
    private final Pose goToShootStart = poseFactory.of(59.4929, 26.435, -90);
    private final Pose goToShoot = poseFactory.of(58.9999, 132.6867, -100);
    private final Pose turnToFlowerStart = poseFactory.of(58.9999, 132.6867, -100);
    private final Pose turnToFlower = poseFactory.of(46.9221, 107.9514, 90);
    private final Pose turnToFlowerControl1 = poseFactory.of(59.9372, 113.9772, 0);
    private final Pose pickupFromFlower = poseFactory.of(46.6448, 126.7755, 90);
    private final Pose point8 = poseFactory.of(47.0556, 108.0446, 91.2566);
    private final Pose point9Start = poseFactory.of(47.0556, 108.0446, 90);
    private final Pose point9 = poseFactory.of(58.1383, 132.3068, -95);
    private final Pose point9Control1 = poseFactory.of(59.5654, 113.1726, 0);
    private final Pose point10Start = poseFactory.of(58.1383, 132.3068, -90);
    private final Pose point10 = poseFactory.of(12.8942, 122.2337, 180);
    private final Pose point10Control1 = poseFactory.of(49.7611, 109.4184, 0);


    // Autonomous routine
    public Command autoRoutine() {
//start shooting pollen
        return sequential(
                runShooter,
                waitMs(1500),
                openPollen,
                waitMs(500),
                runIntake,
                waitMs(2500),
                pushPollen,
                waitMs(500),
                openPollen,
                stopShooter,
                stopIntake,
                stopPollen,
                routePollen,
                runIntake,
//start moving towards 4 pollen
                follow(follower, prepareToShoot1()),
                follow(follower, goToPositionIntake1()),
                follow(follower, goIntake1()),
                follow(follower, goLineUpForSideSwitch()),
//flower bar down
                stopIntake,
// start moving towards second shooting spot
                runShooter,
                follow(follower, goToShoot()),
//flower bar up ig
                openPollen,
                waitMs(500),
                runIntake,
                waitMs(2500),
                pushPollen,
                waitMs(500),
                openPollen,
                stopShooter,
                stopIntake,
                stopPollen,
                routePollen,
//pick up pollen from flower
                follow(follower, turnToFlower()),
//flower bar down
                waitMs(500),
                follow(follower, pickupFromFlower()),
                runIntake,
                waitMs(2000),
                follow(follower, path8()),
//flower bar up (no wait)
                runShooter,
                follow(follower, path9()),
                openPollen,
                waitMs(500),
                runIntake,
                waitMs(2500),
                pushPollen,
                waitMs(500),
                openPollen,
                stopShooter,
                stopIntake,
                stopPollen,
                routePollen,
                follow(follower, path10())



        );
    }

    @Override
    public void runOpMode() {
        super.runOpMode();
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

    public Path goLineUpForSideSwitch() {
        return Paths.line(goLineUpForSideSwitchStart, goLineUpForSideSwitch).linear(goLineUpForSideSwitchStart, goLineUpForSideSwitch);
    }

    public Path goToShoot() {
        return Paths.line(goToShootStart, goToShoot).linear(goToShootStart, goToShoot);
    }

    public Path turnToFlower() {
        return Paths.curve(turnToFlowerStart, turnToFlowerControl1, turnToFlower).linear(turnToFlowerStart, turnToFlower);
    }

    public Path pickupFromFlower() {
        return Paths.line(turnToFlower, pickupFromFlower).constant(pickupFromFlower);
    }

    public Path path8() {
        return Paths.line(pickupFromFlower, point8).reverseTangent();
    }

    public Path path9() {
        return Paths.curve(point8, point9Control1, point9).reverseTangent();
    }

    public Path path10() {
        return Paths.curve(point10Start, point10Control1, point10).linear(point10Start, point10);
    }
}

