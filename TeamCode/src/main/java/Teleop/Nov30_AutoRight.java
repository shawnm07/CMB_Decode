// package org.firstinspires.ftc.teamcode;
// 
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
// import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.util.ElapsedTime;
// 
// import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
// import com.qualcomm.robotcore.hardware.IMU;
// import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.hardware.bosch.BNO055IMU;
// import com.qualcomm.robotcore.hardware.DcMotor.RunMode;
// import com.qualcomm.robotcore.eventloop.opmode.OpMode;
// import com.qualcomm.robotcore.robot.Robot;
// import com.qualcomm.robotcore.hardware.Servo;
// import com.qualcomm.robotcore.util.Range;
// 
// @Autonomous //(name="Basic: Omni Linear OpMode", group="Linear OpMode")
// 
// public class Nov30_AutoRight extends LinearOpMode {
// 
//     // Declare OpMode members for each of the 4 motors.
//     private ElapsedTime runtime = new ElapsedTime();
//     private DcMotor FL;
//     private DcMotor BL;
//     private DcMotor FR;
//     private DcMotor BR;
//     private DcMotor vertical;
//     private Servo VSlideClaw;
//     private IMU imu;
//     
//     private void SetTarget(int TargetPos) {
//     
//     ElapsedTime timer = new ElapsedTime();
//     
//     double kp = 0.00016;
//     
//     while (Math.abs(FL.getCurrentPosition() - TargetPos) >= 100 && timer.milliseconds() <= 3500) {
//     telemetry.addData("Left Encoder", FR.getCurrentPosition());  
//     telemetry.addData("Right Encoder", FL.getCurrentPosition());
//     telemetry.addData("BR FAKE Middle Encoder", BR.getCurrentPosition());
//     telemetry.addData("BL REAL Middle Encoder", BL.getCurrentPosition());
//     telemetry.addData("timer", timer.milliseconds());
//     telemetry.update();
//     
//     double speed = ((FL.getCurrentPosition() - TargetPos) * kp) * -1;
//     speed = Range.clip(speed, -0.25, 0.25);
//     
//     FL.setPower(speed); 
//     FR.setPower(speed);
//     BL.setPower(speed);
//     BR.setPower(speed);
//     }
//     
//     FL.setPower(0);
//     FR.setPower(0);
//     BL.setPower(0);
//     BR.setPower(0);
// 
//     FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     
//     FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//   }
//   
//     private void SetTargetWall(int TargetPos) {
//     
//     ElapsedTime timer = new ElapsedTime();
//     
//     double kp = 0.00016;
//     
//     while (Math.abs(FL.getCurrentPosition() - TargetPos) >= 100 && timer.milliseconds() <= 2000) {
//     telemetry.addData("Left Encoder", FR.getCurrentPosition());  
//     telemetry.addData("Right Encoder", FL.getCurrentPosition());
//     telemetry.addData("BR FAKE Middle Encoder", BR.getCurrentPosition());
//     telemetry.addData("BL REAL Middle Encoder", BL.getCurrentPosition());
//     telemetry.addData("timer", timer.milliseconds());
//     telemetry.update();
//     
//     double speed = ((FL.getCurrentPosition() - TargetPos) * kp) * -1;
//     speed = Range.clip(speed, -0.35, 0.35);
//     
//     FL.setPower(speed); 
//     FR.setPower(speed);
//     BL.setPower(speed);
//     BR.setPower(speed);
//     }
//     
//     FL.setPower(0);
//     FR.setPower(0);
//     BL.setPower(0);
//     BR.setPower(0);
// 
//     FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     
//     FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//   }
//   
//    private void SetTargetStrafe(int TargetPos) {
//     
//     ElapsedTime timer = new ElapsedTime();
//     //used to be .50, until using real encoder
//     FL.setPower(0.50 * Math.signum(TargetPos)); 
//     FR.setPower(-0.50 * Math.signum(TargetPos));
//     BL.setPower(-0.50 * Math.signum(TargetPos));
//     BR.setPower(0.50 * Math.signum(TargetPos));
//     
//     //used to use fake, for this version, using real middle encoder: BL
//     while (Math.abs(- BL.getCurrentPosition() - TargetPos) >= 100 && timer.milliseconds() <= 2000) {
//     telemetry.addData("BL REAL Middle Encoder", Math.abs(- BL.getCurrentPosition() - TargetPos));
//     //telemetry.addData("timer", timer.milliseconds());
//     telemetry.update();
//     }
//     
//     FL.setPower(0);
//     FR.setPower(0);
//     BL.setPower(0);
//     BR.setPower(0);
// 
//     FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     
//     FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//   }
//   
//   private void SetTargetTurn(int TargetPos) {
//     
//     ElapsedTime timer = new ElapsedTime();
//     
//     FL.setPower(-0.50 * Math.signum(TargetPos)); 
//     FR.setPower(0.50 * Math.signum(TargetPos));
//     BL.setPower(-0.50 * Math.signum(TargetPos));
//     BR.setPower(0.50 * Math.signum(TargetPos));
//     
//     while (Math.abs(BR.getCurrentPosition() - TargetPos) >= 45 && timer.milliseconds() <= 3000) {
//     telemetry.addData("Left Encoder", FR.getCurrentPosition());  
//     telemetry.addData("Right Encoder", FL.getCurrentPosition());
//     telemetry.addData("BR FAKE Middle Encoder", BR.getCurrentPosition());
//     telemetry.addData("BL REAL Middle Encoder", BL.getCurrentPosition());
//     telemetry.addData("timer", timer.milliseconds());
//     //telemetry.addData("botHeading", botHeading);
//     telemetry.update();
//     }
//     
//     FL.setPower(0);
//     FR.setPower(0);
//     BL.setPower(0);
//     BR.setPower(0);
// 
//     FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     
//     FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//   }
//   
// 
//   /*private void SetTargetTurn(int TargetPos) {
//     
//     FL.setPower(-0.50 * Math.signum(TargetPos)); 
//     FR.setPower(0.50 * Math.signum(TargetPos));
//     BL.setPower(-0.50 * Math.signum(TargetPos));
//     BR.setPower(0.50 * Math.signum(TargetPos));
//     
//     double botHeading;
//     botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
//     
//     while (Math.abs(botHeading - TargetPos) >= 1) {
//     botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
//     telemetry.addData("botHeading", botHeading);
//     telemetry.update();
//     }
//     
//     FL.setPower(0);
//     FR.setPower(0);
//     BL.setPower(0);
//     BR.setPower(0);
// 
//     FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//     
//     FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//     BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//   }*/
//   
//     @Override
//     public void runOpMode() {
//         
//         imu = hardwareMap.get(IMU.class, "imu");
//         FL = hardwareMap.get(DcMotor.class, "FL");
//         BL = hardwareMap.get(DcMotor.class, "BL");
//         FR = hardwareMap.get(DcMotor.class, "FR");
//         BR = hardwareMap.get(DcMotor.class, "BR");
//         vertical = hardwareMap.get(DcMotor.class, "vertical");
//         VSlideClaw = hardwareMap.get(Servo.class, "VSlideClaw");
//         
//         VSlideClaw.setPosition(0);
//         
//         FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         
//         FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//         FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//         BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//         BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//         
//         FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         
//         FL.setDirection(DcMotor.Direction.REVERSE);
//         BL.setDirection(DcMotor.Direction.REVERSE);
//         
//         vertical.setDirection(DcMotor.Direction.REVERSE);
//         vertical.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         vertical.setTargetPosition(0);
//         vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//         vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         
//         /*IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
//                 RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
//                 RevHubOrientationOnRobot.UsbFacingDirection.UP));
//         imu.initialize(parameters);
//         
//         imu.resetYaw();*/
//         
//         //double botHeading;
//         //double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
//         
//         // Wait for the game to start (driver presses START)
//         telemetry.addData("Status", "Initialized");
//         //telemetry.addData("botHeading", botHeading);
//         telemetry.update();
// 
//         waitForStart();
//       
//         //run until the end of the match (driver presses STOP)
//             //raise slides
//             vertical.setTargetPosition(2804);
//             vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//             vertical.setPower(1);
//             
//             //forward to submersible
//             SetTarget(28345); //left encoder
//             sleep(500);
//             
//             //click specimen on pole
//             vertical.setTargetPosition(2000);
//             vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//             vertical.setPower(1);
//             while (vertical.isBusy()) {
//             telemetry.update();
//             }
//             
//             //open claw
//             VSlideClaw.setPosition(0.40);
//             sleep(500);
//             
//             //back away from submersible
//             SetTarget(-6740); //-3000
//             sleep(500);
//             
//             //close claw
//             VSlideClaw.setPosition(0);
//             
//             //lower slides
//             vertical.setTargetPosition(0);
//             vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//             vertical.setPower(1);
//             
//             //turn 180 degrees counter clockwise
//             SetTargetTurn(2060); //2060, not changing turns currently
//             sleep(500);
//             
//             //open claw
//             VSlideClaw.setPosition(0.40);
//            
//             //strafe left for bot to observation zone
//             SetTargetStrafe(-24500); // used to be -20300
//             sleep(500);
//             
//             //drive against wall towards specimen 2
//             SetTarget(17100); // -100 Other v. was 17000, 6000 new 14250
//             sleep(500);
//             
//             //close claw
//             VSlideClaw.setPosition(0);
//             sleep(600);
//             
//             //raise slides
//             vertical.setTargetPosition(2804);
//             vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//             vertical.setPower(1);
//             sleep(1000);
//             
//             //back away
//             SetTarget(-10000); //other = -6000
//             sleep(500);
//             
//             //strafe right for bot back to pole
//             SetTargetStrafe(25700); // FAKE = 2475, to wall is 3300, 2125 perfect line up except for forward drift
//             sleep(500);
//             
//             //turn towards pole
//             SetTargetTurn(2170); //2100
//             sleep(500);
//             
//             //drive forward towards pole
//             SetTarget(9900); //used to be: 7000, 8000
//             sleep(500);
//             
//             //click 2nd specimen on pole
//             vertical.setTargetPosition(2000);
//             vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//             vertical.setPower(1);
//             while (vertical.isBusy()) {
//             telemetry.update();
//             }
//             
//             //open claw
//             VSlideClaw.setPosition(0.40);
//             sleep(500);
//             
//             //back away from submersible to wall 
//             SetTarget(-23000); //old = -3100, -3000
//             
//             //lower slides
//             vertical.setTargetPosition(0);
//             vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//             vertical.setPower(1);
//             
//             //close claw
//             VSlideClaw.setPosition(0);
//             
//             //strafe right of bot to park
//             SetTargetStrafe(34550); //old = 1700
//             sleep(100);
//             
//             
//             
//             /*while (vertical.isBusy()) {
//             telemetry.update();
//             }*/
//             
//             //turn 90 degrees
//             //SetTargetTurn(8500);
//             //sleep(2000);
//     
//             while (opModeIsActive()) {
//             //botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
//             //telemetry.addData("botHeading", botHeading);
//             telemetry.update();
//             } 
//         }
// }
// 
// 