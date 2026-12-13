package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class BallSorter {
//    private final double CENTER = 0.475;
    private final double CENTER = 0.63;
    private final double NECTAR = 0.32;
    private final double POLLEN = 0.675;
    private final Servo sorter;
    private final Servo gate;
    public BallSorter(HardwareMap hmap) {
        this.sorter = hmap.get(Servo.class, "sort");
        this.gate = hmap.get(Servo.class, "gate");
    }

    public void sort(BallDeterminer.BallType ballType) {
//        switch (ballType) {
//            case Nectar:
//                sorter.setPosition(NECTAR);
//                break;
//            case Pollen:
//                sorter.setPosition(POLLEN);
//                break;
//            default:
//                sorter.setPosition(CENTER);
//                break;
//        }
        sorter.setPosition(0.6);
    }

    public void pushPollen() {
        sorter.setPosition(0);
    }

    public void stopPollen() {
        gate.setPosition(0.5);
    }

    public void openGate() {
        gate.setPosition(1);
    }

    public void closeGate() {
        gate.setPosition(0.5);
    }

    public void stepAside() {
        sorter.setPosition(POLLEN);
    }

    public void routePollen() {
        sorter.setPosition(POLLEN);
        openGate();
    }

    public void routePollenButKeepGateClosed() {
        sorter.setPosition(POLLEN);
    }
}
