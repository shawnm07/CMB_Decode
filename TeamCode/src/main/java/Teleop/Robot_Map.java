// package org.firstinspires.ftc.teamcode;
// import com.qualcomm.robotcore.hardware.HardwareMap;
// import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
// import com.qualcomm.robotcore.hardware.IMU;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.Servo;
// 
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
// import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.hardware.DcMotor.RunMode;
// import com.qualcomm.robotcore.eventloop.opmode.OpMode;
// import com.qualcomm.robotcore.robot.Robot;
// import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
// import com.qualcomm.robotcore.util.ElapsedTime;
// import com.qualcomm.robotcore.util.Range;
// 
// enum Level {
//   safePos(1030),
//   barHigh(2804),
//   wallLow(0),
//   wallHigh(676);
// 
//   private Level(int value) {
//     this.value = value;
//   }
//   private int value;
//   
//   public int getValue(){
//     return this.value;
//   }
// }
// 
// enum horizontalStop {
//   forwardLimit(2742),
//   reverseLimit(0);
//   
//   private horizontalStop(int limit) {
//     this.limit = limit;
//   }
//     private int limit;
//     
//     public int getLimit() {
//       return this.limit;
//     }
// } 
// 
// enum verticalStop {
//   heightLimit(4426),
//   bottomLimit(0);
//   
//   private verticalStop(int vlimit) {
//     this.vlimit = vlimit;
//   }
//     private int vlimit;
//     
//     public int getvLimit() {
//       return this.vlimit;
//     }
// } 
// 
// public class Robot_Map {
//     public IMU imu;
//     public DcMotor FR;
//     public DcMotor FL;
//     public DcMotor BR;
//     public DcMotor BL;
//     public DcMotor lift1;
//     public DcMotor vertical;
//     public DcMotor horizontal;
//     public Servo HSlideClaw;
//     public Servo HSlidePivot;
//     public Servo VSlideClaw;
//     
//     double throttle;
//     
//     
//     public Robot_Map(HardwareMap hardwareMap) {
//         imu = hardwareMap.get(IMU.class, "imu");
//         FR = hardwareMap.get(DcMotor.class, "FR");
//         FL = hardwareMap.get(DcMotor.class, "FL");
//         BR = hardwareMap.get(DcMotor.class, "BR");
//         BL = hardwareMap.get(DcMotor.class, "BL");
//         lift1 = hardwareMap.get(DcMotor.class, "lift1");
//         vertical = hardwareMap.get(DcMotor.class, "vertical");
//         horizontal = hardwareMap.get(DcMotor.class, "horizontal");
//         HSlideClaw = hardwareMap.get(Servo.class, "HSlideClaw");
//         HSlidePivot = hardwareMap.get(Servo.class, "HSlidePivot");
//         VSlideClaw = hardwareMap.get(Servo.class, "VSlideClaw");
//         
//         FL.setDirection(DcMotor.Direction.REVERSE);
//         BL.setDirection(DcMotor.Direction.REVERSE);
//         
//         vertical.setDirection(DcMotor.Direction.REVERSE);
//         vertical.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         vertical.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//         vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         
//         VSlideClaw.setPosition(0);
//         
//         lift1.setDirection(DcMotor.Direction.REVERSE);
//         lift1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         lift1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//         lift1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
// 
//         horizontal.setDirection(DcMotor.Direction.REVERSE);
//         horizontal.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         horizontal.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//         horizontal.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         
//         HSlideClaw.setPosition(0.65);
//         HSlidePivot.setPosition(0);
// 
//         IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
//                 RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
//                 RevHubOrientationOnRobot.UsbFacingDirection.UP));
//         imu.initialize(parameters);
//         
//     }
//     
//     public static final int MOVE1 = 0;
//     public static final double MOVE2 = 0;
//     public static final double MOVE3 = 0;
//     public static final double MOVE4 = 0;
//     public static final double MOVE5 = 0;
//     public static final double MOVE6 = 0;
//     public static final double MOVE7 = 0;
//     public static final double MOVE8 = 0;
//     public static final double MOVE9 = 0;
//     public static final double MOVE10 = 0;
//     public static final double MOVE11 = 0;
// 
//     
//     
// }
// 