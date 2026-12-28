package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.config.Config;

public class Turret {
    public DcMotor turret;

    public Turret(HardwareMap hmap) {
        this.turret = hmap.get(DcMotor.class, Config.TURRET_ROTATOR);
        this.turret.setDirection(DcMotorSimple.Direction.REVERSE);
    }

//    /// positive == turn clockwise
//    public void turn(double turnness) {
//        turret.getCurrentPosition();
//        turret.setPower();
//    }
}
