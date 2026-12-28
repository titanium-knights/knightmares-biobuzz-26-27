package org.firstinspires.ftc.teamcode.config;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class Config {
  public static final String FRONT_LEFT = "fl";
  public static final DcMotorSimple.Direction FL_DIRECTION = DcMotorSimple.Direction.REVERSE;

  public static final String FRONT_RIGHT = "fr";
  public static final DcMotorSimple.Direction FR_DIRECTION = DcMotorSimple.Direction.FORWARD;

  public static final String BACK_LEFT = "bl";
  public static final DcMotorSimple.Direction BL_DIRECTION = DcMotorSimple.Direction.REVERSE;

  public static final String BACK_RIGHT = "br";
  public static final DcMotorSimple.Direction BR_DIRECTION = DcMotorSimple.Direction.FORWARD;

  @Deprecated
  public static final String DOOHICKEY = "br";
  @Deprecated
  public static final DcMotorSimple.Direction DOOHIKEY_DIRECTION = DcMotorSimple.Direction.FORWARD;


  public static final String LOWER_SHOOTER = "lower_shooter_motor";
  public static final DcMotorEx.Direction LOWER_SHOOTER_DIRECTION = DcMotorEx.Direction.FORWARD;

  public static final String LARGE_SHOOTER = "upper_shooter_motor";
  public static final DcMotorEx.Direction LARGE_SHOOTER_DIRECTION = DcMotorEx.Direction.FORWARD; // idk

  public static final String INTAKE = "intake";
  public static final DcMotorSimple.Direction IN_DIRECTION = DcMotorSimple.Direction.REVERSE;

  public static final String KICKER = "kicker"; // idk

  public static final double LOWER_SHOOTER_RPM = 3500.0;
  public static final double UPPER_SHOOTER_RPM = 4150.0; // TODO
  // 18in size x
  //  size y

  public static final String RIGHT_FLOWER_BAR = "flower_bar_r";
  public static final String LEFT_FLOWER_BAR = "flower_bar_l";

  public static final String TURRET_ROTATOR = "turret_rotator";


  //    public static final String OUTTAKE_LEFT = "out_l";
  //    public static final DcMotorSimple.Direction OUT_L_DIRECTION =
  // DcMotorSimple.Direction.FORWARD;
  //
  //    public static final String OUTTAKE_RIGHT = "out_r";
  //    public static final DcMotorSimple.Direction OUT_R_DIRECTION =
  // DcMotorSimple.Direction.REVERSE;
  //
  //    public static final String INTAKE = "in";
  //    public static final DcMotorSimple.Direction IN_DIRECTION = DcMotorSimple.Direction.FORWARD;

  //    public static final String LEFT_ODO = BACK_LEFT;
  //    public  static  final double LEFT_ODO_DIRECTION = Encoder.FORWARD;
  //
  //    public static final String RIGHT_ODO = OUTTAKE_LEFT;
  //    public static final double RIGHT_ODO_DIRECTION = Encoder.FORWARD;
  //
  //    public static final String BACK_ODO = BACK_RIGHT;
  //    public static final double BACK_ODO_DIRECTION = Encoder.FORWARD;
}
