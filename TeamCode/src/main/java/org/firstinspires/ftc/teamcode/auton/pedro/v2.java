//package org.firstinspires.ftc.teamcode.auton.pedro;
//
//import static com.pedropathing.api.Paths.*;
//import com.pedropathing.api.Paths;
//
//import com.pedropathing.api.PoseFactory;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.math.Pose;
//import com.pedropathing.paths.Path;
//import com.pedropathing.ivy.Command;
//import com.pedropathing.ivy.Scheduler;
//import static com.pedropathing.ivy.Scheduler.schedule;
//import static com.pedropathing.ivy.commands.Commands.*;
//import static com.pedropathing.ivy.groups.Groups.sequential;
//import static com.pedropathing.ivy.pedro.PedroCommands.follow;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//
//import org.firstinspires.ftc.teamcode.auton.PedroAuton;
//import org.firstinspires.ftc.teamcode.pedro.Constants;
//
//@Autonomous(name = "v2", group = "Autonomous")
//public class v2 extends PedroAuton {
//
//    private Follower follower;
//
//    private final PoseFactory poseFactory = PoseFactory.degrees();
//
////    private final Pose start = poseFactory.of(61.6882, 8.9054, 90);
////    private final Pose prepareToShoot1 = poseFactory.of(56, 13, 90);
////    private final Pose goToPositionIntake1 = poseFactory.of(29.9676, 9.6112, 180);
////    private final Pose goIntake1 = poseFactory.of(15.0, 14, 180);
////    private final Pose goLineUpForSideSwitchStart = poseFactory.of(9.9013, 9.072, 180);
////    private final Pose goLineUpForSideSwitch = poseFactory.of(61.4679, 13.7179, 90);
////    private final Pose goLineUpForSideSwitchControl1 = poseFactory.of(21.2821, 26.1614, 0);
////    private final Pose point5 = poseFactory.of(61.5095, 10.7267, 90);
////    private final Pose point6Start = poseFactory.of(61.5095, 8.7267, 90);
////    private final Pose point6 = poseFactory.of(9.4812, 104.9367, 0);
////    private final Pose point6Control1 = poseFactory.of(13.6934, 26.9781, 0);
//
////    private final Pose start = poseFactory.of(66.879, 3.9222, 90);
////    private final Pose prepareToShoot1 = poseFactory.of(56, 13, 90);
////    private final Pose goToPositionIntake1 = poseFactory.of(27.3481, 14.237, 180);
////    private final Pose goIntake1 = poseFactory.of(13.858, 14.3114, 180);
////    private final Pose goLineUpForSideSwitchStart = poseFactory.of(13.858, 14.3114, 180);
////    private final Pose goLineUpForSideSwitch = poseFactory.of(67.593, 12.7836, 90);
////    private final Pose point5 = poseFactory.of(67.1156, 9.69, 90);
////    private final Pose point6Start = poseFactory.of(67.1156, 9.69, 90);
////    private final Pose point6 = poseFactory.of(8.5469, 86.8728, 0);
////    private final Pose point6Control1 = poseFactory.of(13.6934, 26.9781, 0);
//
//    private final Pose start = poseFactory.of(61.792, 8.6977, 90);
//    private final Pose prepareToShoot1 = poseFactory.of(56, 13, 90);
//    private final Pose goToPositionIntake1 = poseFactory.of(28.3862, 9.2539, 180);
//    private final Pose goIntake1 = poseFactory.of(9.2902, 9.0169, 180);
//    private final Pose goLineUpForSideSwitchStart = poseFactory.of(9.2902, 9.0169, 180);
//    private final Pose goLineUpForSideSwitch = poseFactory.of(67.593, 12.7836, 180);
//    private final Pose point5 = poseFactory.of(61.4057, 10.6243, 90);
//    private final Pose point6Start = poseFactory.of(61.4057, 10.6243, 90);
//    private final Pose point6 = poseFactory.of(14.4644, 95.178, 0);
//    private final Pose point6Control1 = poseFactory.of(13.6934, 26.9781, 0);
//
//    // Autonomous routine
//    public Command autoRoutine() {
//        return sequential(
//                runShooter,
//                waitMs(2000),
//                openPollen,
//                waitMs(500),
//                runIntake,
//                waitMs(3000),
//                pushPollen,
//                waitMs(500),
//                openPollen,
//                stopShooter,
//                stopIntake,
//                stopPollen,
//                routePollen,
//
//                runIntake,
//
//                follow(follower, prepareToShoot1()),
//                follow(follower, goToPositionIntake1()),
//                follow(follower, goIntake1()),
//                follow(follower, goLineUpForSideSwitch()),
//                stopIntake,
//                follow(follower, path5()),
//
//                runShooter,
//                waitMs(4000),
//                openPollen,
//                waitMs(500),
//                runIntake,
//                waitMs(3000),
//                pushPollen,
//                waitMs(500),
//                openPollen,
//                stopShooter,
//                stopIntake,
//                stopPollen,
//                routePollen,
//
//                follow(follower, path6())
//        );
//    }
//
//    @Override
//    public void runOpMode() {
//        super.runOpMode();
//        Scheduler.reset();
//        follower = Constants.create(hardwareMap);
//        follower.setPose(start);
//        follower.update();
//
//        waitForStart();
//        schedule(autoRoutine());
//
//        while (opModeIsActive()) {
//            follower.update();
//            Scheduler.execute();
//
//            telemetry.addData("x", follower.pose().x());
//            telemetry.addData("y", follower.pose().y());
//            telemetry.addData("heading", follower.pose().heading());
//
//            if (follower.currentPath() != null) {
//                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
//                telemetry.addData("Path number", follower.pathIndex());
//            }
//
//            telemetry.update();
//        }
//    }
//
//    public Path prepareToShoot1() {
//        return Paths.line(start, prepareToShoot1).constant(prepareToShoot1);
//    }
//
//    public Path goToPositionIntake1() {
//        return Paths.line(prepareToShoot1, goToPositionIntake1).constant(goToPositionIntake1);
//    }
//
//    public Path goIntake1() {
//        return Paths.line(goToPositionIntake1, goIntake1).constant(goIntake1);
//    }
//
//    public Path goLineUpForSideSwitch() {
//        return Paths.line(goLineUpForSideSwitchStart, goLineUpForSideSwitch).linear(goLineUpForSideSwitchStart, goLineUpForSideSwitch);
//    }
//
//    public Path path5() {
//        return Paths.line(goLineUpForSideSwitch, point5).constant(point5);
//    }
//
//    public Path path6() {
//        return Paths.curve(point6Start, point6Control1, point6).linear(point6Start, point6);
//    }
//}
