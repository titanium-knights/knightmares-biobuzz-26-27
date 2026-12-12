package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.config.Config;

public class Intake {

    public static Telemetry telemetry;
    public static final double intakePower = 0.9;
    public final DcMotor intake;

    public Intake(HardwareMap hmap, Telemetry telemetry) {
        this.intake = hmap.dcMotor.get(Config.INTAKE);
        this.intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        this.intake.setDirection(Config.IN_DIRECTION);
        Intake.telemetry = telemetry;
    }

    public void intakeRun() {
        intake.setPower(intakePower);
        telemetry.addLine(" intake is running");
    }

    public void intakeStop() {
        intake.setPower(0.0);
        telemetry.addLine(" intake is stopped");
    }

    public void intakeReversed() {
        intake.setPower(-intakePower);
        telemetry.addLine(" intake is reversing");
    }
}
