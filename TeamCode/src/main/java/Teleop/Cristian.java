//  package org.firstinspires.ftc.teamcode;
// 
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import com.qualcomm.hardware.bosch.BNO055IMU;
// import com.qualcomm.robotcore.eventloop.opmode.OpMode;
// import com.qualcomm.robotcore.robot.Robot;
// import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.util.ElapsedTime;
// import com.qualcomm.robotcore.util.Range;
// 
// @Autonomous(name="AutoTestwithSample", group="Test")
// public class Cristian extends LinearOpMode {
//     private BNO055IMU imu;
//     private DcMotor FR;
//     private DcMotor FL;
//     private DcMotor BR;
//     private DcMotor BL;
//     
//     private DcMotor EncoderRight;
//     private DcMotor EncoderLeft;
//     private DcMotor EncoderBack;
//    
//     private int startingPos;
//     private int yTarget;
//     private int xTarget;
//     
//     //keep track of odemetry encoders between updates:
//     public int currentRightPos = 0;
//     public int currentLeftPos = 0;
//     public int currentBackPos = 0;
//     
//     public int oldRightPos = 0;
//     public int oldLeftPos = 0;
//     public int oldBackPos = 0;
//     
//     
//     //private oldRightPos undefined;
//     //private oldLeftPos undefined;
//     //private oldBackPos undefined;
//     
//     
//     @Override
//     public void runOpMode() {
//         
//         imu = hardwareMap.get(BNO055IMU.class, "imu");
//         FR = hardwareMap.get(DcMotor.class, "FR");
//         FL = hardwareMap.get(DcMotor.class, "FL");
//         BR = hardwareMap.get(DcMotor.class, "BR");
//         BL = hardwareMap.get(DcMotor.class, "BL");
//         
//         FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         
//         FL.setDirection(DcMotor.Direction.REVERSE);
//         BL.setDirection(DcMotor.Direction.REVERSE);
//         
//         startingPos = 0;
//         yTarget = 0;
//         xTarget = 0;
//         
//         telemetry.addData("Status", "Initialized");
//         telemetry.update();
// 
//         waitForStart();
//         
//         //drive forward with method
//         driveForward(1000, 1);
//         
//     }
// 
//     //XyhVector is a tuple (x, y, h) where h is hte heading of the robot
//     
//     private void XyhVector(int pos.x, int pos.y, int Math.toRadians(pos.h)) {
// 
//     EncoderRight.setTargetPosition(pos.x);
//     EncoderLeft.setTargetPosition(pos.x);
//     EncoderBack.setTargetPosition(pos.y);
//     
//     }
//     
//     public XyhVector START_POS = new XyhVector(213, 102, Math.toRadians(-174));
//     public XyhVector pos = new XyhVector(START_POS);
//     
//     public void odometry(){
//         // This whole part here is finding where on the coordinate graph our robot has landed
//         double L = 37.465; //distance between encoder 1 and 2 in cm (11 inches)
//         double B = 1.95; //distance between the midpoint of encoder 1 & 2
//         double R = 1.65; //the radius of the odometry wheel in cm
//         int T = 8192; //encoder ticks per revolution
//         double cm_per_tick = 2.0 * Math.PI * R / T;
//         
//         //make note of old position from previous loop
//         int oldRightPos = currentRightPos;
//         int oldLeftPos = currentLeftPos;
//         int oldBackPos = currentBackPos;
//         
//         //read current position from encoder values
//         currentRightPos =  -EncoderRight.getCurrentPosition();
//         currentLeftPos = -EncoderLeft.getCurrentPosition();
//         currentBackPos = EncoderBack.getCurrentPosition();
//         
//         //get the delta n1,2,3 from the difference between the current and old pos
//         int Dn1 = currentRightPos - oldRightPos;
//         int Dn2 = currentLeftPos - oldLeftPos;
//         int Dn3 = currentBackPos - oldBackPos;
//         
//         //compute delta theta, dx, & dy (robot has moved a tiny bit between two measurements
//         double dtheta = cm_per_tick * (Dn2-Dn1) / L;
//         double dx = cm_per_tick * (Dn1 + Dn2) / 2.0;
//         double dy = cm_per_tick * (Dn3 - (Dn2 - Dn1) * B / L);
//         
//       
//         //small movement of the root gets added to the field coordinate system
//         double theta = pos.h + (dtheta / 2.0);
//         pos.x += dx * Math.cos(theta) - dy * Math.sin(theta);
//         pos.y += dx * Math.sin(theta) + dy * Math.cos(theta);
//         pos.h += dtheta;
//     }
//         
//    //drive method
//     void driveForward(int yTarget, double speed) {
// 
//     int R = 1.65; //the radius of the odometry wheel in cm
//     int T = 8192; //Amount of ticks per revolution
//     int cm_per_tick = 2.0 * Math.Pi * R / T; //this is important
//     
//     int currentRightPos = 0;
//     int currentLeftPos = 0;
//     int currentBackPos = 0;
//     
//     int oldRightPos = 0;
//     int oldLeftPos = 0;
//     int oldBackPos = 0;
//  
//     FL.setTargetPosition(yTarget);
//     BL.setTargetPosition(yTarget);
//     BR.setTargetPosition(yTarget);
//     FR.setTargetPosition(yTarget);
//     
// 
//     FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     FR.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//     BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     
//     FL.setPower(speed);
//     FR.setPower(speed);
//     BL.setPower(speed);
//     BR.setPower(speed);
//     
//     while(opModeIsActive() && FL.isBusy() && FR.isBusy()) {
//         idle();
//         }
//     }
//     
// }
// 
//   
//   
// 
// 
// 
// 