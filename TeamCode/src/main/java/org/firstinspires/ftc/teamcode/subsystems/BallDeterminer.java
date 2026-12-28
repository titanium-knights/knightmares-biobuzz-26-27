//package org.firstinspires.ftc.teamcode.subsystems;
//
//import android.graphics.Color;
//
//import com.qualcomm.robotcore.hardware.DistanceSensor;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
//import com.qualcomm.robotcore.hardware.NormalizedRGBA;
//
//import org.firstinspires.ftc.robotcore.external.Telemetry;
//import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
//
//import java.util.Arrays;
//
//public class BallDeterminer {
//
//    public enum BallType {
//        Nectar,
//        Pollen,
//        None,
//    }
//
//    public enum BallColor {
//        Red,
//        Blue,
//        Yellow,
//        None,
//    }
//
//    public float gain = 15;
//    public final NormalizedColorSensor colorSensor;
//
//    float[] hsvValues = new float[3];
//    private final int HUE = 0;
//    private final int SATURATION = 1;
//    private final int ALPHA = 2;
//
//    public static Telemetry telemetry;
//
//
//    public BallDeterminer(HardwareMap hmap, Telemetry telemetry) {
//        this.colorSensor = hmap.get(NormalizedColorSensor.class, "col_sens");
//        this.colorSensor.setGain(gain);
//        BallDeterminer.telemetry = telemetry;
//
//    }
//
//    public BallColor getColor() {
//        NormalizedRGBA colors = colorSensor.getNormalizedColors();
//        Color.colorToHSV(colors.toColor(), hsvValues);
//
//        if ((((DistanceSensor) colorSensor).getDistance(DistanceUnit.CM)) > 15) {
//            return BallColor.None;
//        }
//
//        telemetry.addLine(Arrays.toString(hsvValues));
//
//        if (hsvValues[HUE] < 27 || 344 < hsvValues[HUE]) {
//            return BallColor.Red;
//        } else if (160 < hsvValues[HUE] && hsvValues[HUE] < 274) {
//            return BallColor.Blue;
//        } else if (34 <= hsvValues[HUE] && hsvValues[HUE] < 80) {
//            return BallColor.Yellow;
//        } else {
//            return BallColor.None;
//        }
//    }
//
//    public BallType determine() {
//        BallColor ballColor = getColor();
//
//        switch (ballColor) {
//            case Red:
//            case Blue:
//                return BallType.Nectar;
//            case Yellow:
//                return BallType.Pollen;
//            default:
//                return BallType.None;
//        }
//    }
//}
