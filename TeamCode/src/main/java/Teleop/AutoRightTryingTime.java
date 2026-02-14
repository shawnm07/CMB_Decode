// e org.firstinspires.ftc.teamcode;
// 
//  com.qualcomm.robotcore.eventloop.opmode.Disabled;
//  org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//  com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//  com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//  com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//  com.qualcomm.robotcore.hardware.DcMotor;
//  com.qualcomm.robotcore.util.ElapsedTime;
// 
//  com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
//  com.qualcomm.robotcore.hardware.IMU;
//  org.firstinspires.ftc.robotcore.external.navigation.Orientation;
//  com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//  com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//  com.qualcomm.hardware.bosch.BNO055IMU;
//  com.qualcomm.robotcore.hardware.DcMotor.RunMode;
//  com.qualcomm.robotcore.eventloop.opmode.OpMode;
//  com.qualcomm.robotcore.robot.Robot;
//  com.qualcomm.robotcore.hardware.Servo;
//  com.qualcomm.robotcore.util.Range;
// 
// omous //(name="Basic: Omni Linear OpMode", group="Linear OpMode")
// 
//  class AutoRightTryingTime extends LinearOpMode {
// 
//  Declare OpMode members for each of the 4 motors.
// ivate ElapsedTime runtime = new ElapsedTime();
// ivate DcMotor FL;
// ivate DcMotor BL;
// ivate DcMotor FR;
// ivate DcMotor BR;
// ivate DcMotor vertical;
// ivate Servo VSlideClaw;
// 
// ivate void SetTarget(int TargetPos) {
// 
// uble kp = 0.00016;
// 
// ile (Math.abs(FL.getCurrentPosition() - TargetPos) >= 100) {
// lemetry.addData("Left Encoder", FR.getCurrentPosition());  
// lemetry.addData("Right Encoder", FL.getCurrentPosition());
// lemetry.addData("Middle Encoder", BR.getCurrentPosition());
// lemetry.update();
// 
// uble speed = ((FL.getCurrentPosition() - TargetPos) * kp) * -1;
// eed = Range.clip(speed, -0.25, 0.25);
// 
// .setPower(speed); 
// .setPower(speed);
// .setPower(speed);
// .setPower(speed);
// 
// 
// .setPower(0);
// .setPower(0);
// .setPower(0);
// .setPower(0);
// 
// .setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
// .setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
// .setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
// .setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
// 
// .setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
// .setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
// .setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
// .setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
// 
// 
// vate void SetTargetStrafe(int TargetPos) {
// 
// .setPower(0.50 * Math.signum(TargetPos)); 
// .setPower(-0.50 * Math.signum(TargetPos));
// .setPower(-0.50 * Math.signum(TargetPos));
// .setPower(0.50 * Math.signum(TargetPos));
// 
// ile (Math.abs(BR.getCurrentPosition() - TargetPos) >= 100) {
// lemetry.addData("Left Encoder", FR.getCurrentPosition());  
// lemetry.addData("Right Encoder", FL.getCurrentPosition());
// lemetry.addData("Middle Encoder", BR.getCurrentPosition());
// lemetry.update();
// 
// 
// .setPower(0);
// .setPower(0);
// .setPower(0);
// .setPower(0);
// 
// .setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
// .setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
// .setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
// .setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
// 
// .setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
// .setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
// .setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
// .setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
// 
// 
// 
// verride
// blic void runOpMode() {
//   
//   FL = hardwareMap.get(DcMotor.class, "FL");
//   BL = hardwareMap.get(DcMotor.class, "BL");
//   FR = hardwareMap.get(DcMotor.class, "FR");
//   BR = hardwareMap.get(DcMotor.class, "BR");
//   vertical = hardwareMap.get(DcMotor.class, "vertical");
//   VSlideClaw = hardwareMap.get(Servo.class, "VSlideClaw");
//   
//   VSlideClaw.setPosition(0);
//   
//   FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//   FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//   BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//   BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//   
//   FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//   FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//   BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//   BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//   
//   FL.setDirection(DcMotor.Direction.REVERSE);
//   BL.setDirection(DcMotor.Direction.REVERSE);
//   
//   vertical.setDirection(DcMotor.Direction.REVERSE);
//   vertical.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//   vertical.setTargetPosition(0);
//   vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//   vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//   
//   
//   // Wait for the game to start (driver presses START)
//   telemetry.addData("Status", "Initialized");
//   telemetry.update();
// 
//   waitForStart();
// 
//   // run until the end of the match (driver presses STOP)
//       vertical.setTargetPosition(2804);
//       vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//       vertical.setPower(1);
//       while (vertical.isBusy()) {
//       telemetry.update();
//       }
//       SetTarget(26700);
//       sleep(500);
//       vertical.setTargetPosition(2100);
//       vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//       vertical.setPower(1);
//       while (vertical.isBusy()) {
//       telemetry.update();
//       }
//       VSlideClaw.setPosition(0.40);
//       sleep(500);
//       SetTarget(-3000);
//       sleep(500);
//       VSlideClaw.setPosition(0);
//       vertical.setTargetPosition(0);
//       vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//       vertical.setPower(1);
//       //strafe left
//       SetTargetStrafe(1500);
//       sleep(500);
//       //move forward
//       SetTarget(30000);
//       sleep(500);
//       //first block
//       SetTargetStrafe(700);
//       sleep(500);
//       SetTarget(-40000);
//       sleep(500);
//       //second block
//       SetTarget(40000);
//       sleep(500);
//       SetTargetStrafe(700);
//       sleep(500);
//       SetTarget(-40000);
//       sleep(500);
//       //SetTargetStrafe(-2000); // positive left, negative right
//       while (opModeIsActive()) {
//       
//       } 
//   }
// 
// 