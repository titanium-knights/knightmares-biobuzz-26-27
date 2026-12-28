package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class ShooterHelpers {
//    private final double CENTER = 0.475;
    private final double CENTER = 0.63;
    private final double NECTAR = 0.32;
    private final double POLLEN = 0.675;
    private final Servo kicker;
    private final Servo gate;
    public ShooterHelpers(HardwareMap hmap) {
        this.kicker = hmap.get(Servo.class, "kicker");
        this.gate = hmap.get(Servo.class, "gate");
    }

//    public void sort(BallDeterminer.BallType ballType) {
////        switch (ballType) {
////            case Nectar:
////                sorter.setPosition(NECTAR);
////                break;
////            case Pollen:
////                sorter.setPosition(POLLEN);
////                break;
////            default:
////                sorter.setPosition(CENTER);
////                break;
////        }
//        sorter.setPosition(0.6);
//    }

    public void openGate() {
        gate.setPosition(0.5);
    }

    public void closeGate() {
        gate.setPosition(0.0);
    }

    public void stepAside() {
        kicker.setPosition(POLLEN);
    }

    public void routePollen() {
        kicker.setPosition(POLLEN);
        openGate();
    }

    public void kickUp() {
        kicker.setPosition(0.8);
    }
    public void unKick() {
        kicker.setPosition(0.5);
    }

    public void routePollenButKeepGateClosed() {
        kicker.setPosition(POLLEN);
    }
}
