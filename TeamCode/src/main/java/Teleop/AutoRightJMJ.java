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
// public class AutoRightJMJ extends LinearOpMode {
// 
//     // Declare OpMode members for each of the 4 motors.
//     private ElapsedTime runtime = new ElapsedTime();
//     private DcMotor FL;
//     private DcMotor BL;
//     private DcMotor FR;
//     private DcMotor BR;
//     private DcMotor vertical;
//     private Servo VSlideClaw;
//     
//     private void SetTarget(int TargetPos) {
//     
//     double kp = 0.00016;
//     
//     while (Math.abs(FL.getCurrentPosition() - TargetPos) >= 100) {
//     telemetry.addData("Left Encoder", FR.getCurrentPosition());  
//     telemetry.addData("Right Encoder", FL.getCurrentPosition());
//     telemetry.addData("Middle Encoder", BR.getCurrentPosition());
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
//    private void SetTargetStrafe(int TargetPos) {
//     
//     FL.setPower(0.50 * Math.signum(TargetPos)); 
//     FR.setPower(-0.50 * Math.signum(TargetPos));
//     BL.setPower(-0.50 * Math.signum(TargetPos));
//     BR.setPower(0.50 * Math.signum(TargetPos));
//     
//     while (Math.abs(BR.getCurrentPosition() - TargetPos) >= 100) {
//     telemetry.addData("Left Encoder", FR.getCurrentPosition());  
//     telemetry.addData("Right Encoder", FL.getCurrentPosition());
//     telemetry.addData("Middle Encoder", BR.getCurrentPosition());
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
//     @Override
//     public void runOpMode() {
//         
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
//         FL.setDirection(DcMotor.Direction.REVERSE);
//         BL.setDirection(DcMotor.Direction.REVERSE);
//         
//         vertical.setDirection(DcMotor.Direction.REVERSE);
//         vertical.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         vertical.setTargetPosition(0);
//         vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//         vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         
//         
//         // Wait for the game to start (driver presses START)
//         telemetry.addData("Status", "Initialized");
//         telemetry.update();
// 
//         waitForStart();
// 
//         // run until the end of the match (driver presses STOP)
//             vertical.setTargetPosition(2804);
//             vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//             vertical.setPower(1);
//             while (vertical.isBusy()) {
//             telemetry.update();
//             }
//             //forward to submersible
//             SetTarget(26700);
//             sleep(500);
//             //click specimen on pole
//             vertical.setTargetPosition(2000);
//             vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//             vertical.setPower(1);
//             while (vertical.isBusy()) {
//             telemetry.update();
//             }
//             //open claw
//             VSlideClaw.setPosition(0.40);
//             sleep(500);
//             //back away from submersible
//             SetTarget(-3000);
//             sleep(500);
//             //close claw
//             VSlideClaw.setPosition(0);
//             //lower slides
//             vertical.setTargetPosition(0);
//             vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//             vertical.setPower(1);
//             //strafe left
//             SetTargetStrafe(1700);
//             sleep(500);
//             //move forward
//             SetTarget(30000);
//             sleep(500);
//             //strafe to first block
//             SetTargetStrafe(700);
//             sleep(500);
//             //backward push 1st block to zone
//             SetTarget(-40000);
//             sleep(500);
//             //move forward to second block
//             SetTarget(40000);
//             sleep(500);
//             //strafe to second block
//             SetTargetStrafe(700);
//             sleep(500);
//             //backward push 2ne block to zone
//             SetTarget(-40000);
//             sleep(500);
//             //SetTargetStrafe(-2000); // positive left, negative right
//             while (opModeIsActive()) {
//             
//             } 
//         }
// }
// 