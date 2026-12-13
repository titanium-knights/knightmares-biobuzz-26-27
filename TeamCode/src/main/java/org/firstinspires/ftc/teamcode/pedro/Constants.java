package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
//    public static Follower create(HardwareMap h) {
//        // return new Follower(Drivetrain, Localizer, Foresight);
//        return null;
//    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("fl");
        c.frontRightName.set("fr");
        c.backLeftName.set("bl");
        c.backRightName.set("br");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);

//        c.xPodOffset.set(-4.385842150590551);
//        c.yPodOffset.set(-0.005048270535281324);

//        hand-calc-ed measurements
//        c.xPodOffset.set(-5.0);
//        c.yPodOffset.set(-5.25);

//        re-autotuned
        c.xPodOffset.set(-3.2815804068497787);
        c.yPodOffset.set(-5.663771141232469);

        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.28278696215767823);
                Controller secondaryTranslationalForward = Controller.proportional(0.10448222631046859);
                Controller primaryTranslationalLateral = Controller.proportional(0.5823477494727989);
                Controller secondaryTranslationalLateral = Controller.proportional(0.21516193281174928);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.01836131554949144));
                c.brake.set(Controller.proportionalFeedforward(0.015607118217067725));

                c.headingFeedback.set(Controller.proportional(4.131904844406922));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.045267692059373824, 0.008353866903382173));

                c.linearBrakeCoefficients.set(Matrix.diag(0.05709151812855553, 0.06491945103418657));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0026646855450763577, 0.0018476377096659988));

                c.maxAchievableForwardVelocity.set(56.05418229658384);
                c.maxAchievableStrafeVelocity.set(45.21566967232705);
                c.naturalForwardDeceleration.set(31.13724671053467);
                c.naturalStrafeDeceleration.set(63.57268526497098);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}