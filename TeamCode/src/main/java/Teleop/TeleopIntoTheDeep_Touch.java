// 
// package org.firstinspires.ftc.teamcode;
// 
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
// import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
// import com.qualcomm.robotcore.hardware.IMU;
// import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.hardware.bosch.BNO055IMU;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.DcMotor.RunMode;
// import com.qualcomm.robotcore.eventloop.opmode.OpMode;
// import com.qualcomm.robotcore.robot.Robot;
// import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.Servo;
// import com.qualcomm.robotcore.hardware.TouchSensor;
// import com.qualcomm.robotcore.util.ElapsedTime;
// import com.qualcomm.robotcore.util.Range;
// 
// enum Level {
//   safePos(1137),
//   barHigh(2804),
//   wallLow(0),
//   wallHigh(1137);
// 
//   private Level(int value) {
//     this.value = value;
//   }
//   
//   private int value;
//   
//   public int getValue(){
//     return this.value;
//   }
// }
// 
// enum HSlidePos {
//   zero(0);
// 
//   private HSlidePos (int value) {
//     this.value = value;
//   }
//   
//   private int value;
//   
//   public int getPos(){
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
//   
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
//   
//     private int vlimit;
//     
//     public int getvLimit() {
//       return this.vlimit;
//     }
// } 
// 
// @TeleOp
// 
// public class TeleopIntoTheDeep_Touch extends LinearOpMode {
//     
//     private IMU imu;
//     private DcMotor FR;
//     private DcMotor FL;
//     private DcMotor BR;
//     private DcMotor BL;
//     private DcMotor lift1;
//     private DcMotor lift2;
//     private DcMotor vertical;
//     private DcMotor horizontal;
//     private Servo HSlideClaw;
//     private Servo HSlidePivot;
//     private Servo VSlideClaw;
//     private TouchSensor VTouch;
//     private TouchSensor HTouch;
//     
//     double throttle;
//     Orientation angles;
// 
//     @Override
//     public void runOpMode() {
//         
//         boolean Last_Value_of_1Y;
//         boolean Last_Value_of_2Y;
// 
//         imu = hardwareMap.get(IMU.class, "imu");
//         FR = hardwareMap.get(DcMotor.class, "FR");
//         FL = hardwareMap.get(DcMotor.class, "FL");
//         BR = hardwareMap.get(DcMotor.class, "BR");
//         BL = hardwareMap.get(DcMotor.class, "BL");
//         lift1 = hardwareMap.get(DcMotor.class, "lift1");
//         lift2 = hardwareMap.get(DcMotor.class, "lift2");
//         vertical = hardwareMap.get(DcMotor.class, "vertical");
//         horizontal = hardwareMap.get(DcMotor.class, "horizontal");
//         HSlideClaw = hardwareMap.get(Servo.class, "HSlideClaw");
//         HSlidePivot = hardwareMap.get(Servo.class, "HSlidePivot");
//         VSlideClaw = hardwareMap.get(Servo.class, "VSlideClaw");
//         VTouch = hardwareMap.get(TouchSensor.class, "VTouch");
//         HTouch = hardwareMap.get(TouchSensor.class, "HTouch");
//         
//         //motor initialization
//         FL.setDirection(DcMotor.Direction.REVERSE);
//         BL.setDirection(DcMotor.Direction.REVERSE);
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
//         //slides and claw init
//         vertical.setDirection(DcMotor.Direction.REVERSE);
//         vertical.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         vertical.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//         vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         
//         VSlideClaw.setPosition(0);
//         
//         lift1.setDirection(DcMotor.Direction.REVERSE);
//         lift1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         lift1.setTargetPosition(0);
//         lift1.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//         lift1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         
//         lift2.setDirection(DcMotor.Direction.FORWARD);
//         lift2.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         lift2.setTargetPosition(0);
//         lift2.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//         lift2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
// 
//         horizontal.setDirection(DcMotor.Direction.REVERSE);
//         horizontal.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         horizontal.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//         horizontal.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         horizontal.setTargetPosition(0);
//       
//         //old claw
//         HSlideClaw.setPosition(0); //old claw 0.65
//         HSlidePivot.setPosition(0);
// 
//         IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
//                 RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
//                 RevHubOrientationOnRobot.UsbFacingDirection.UP));
//         imu.initialize(parameters);
//             
//         telemetry.addData("Status", "Initialized");
//         telemetry.update();
//        
//         // Wait for the game to start (driver presses PLAY)
//         waitForStart();
//         // run until the end of the match (driver presses STOP)
//         
//         //All Touch Movement
//           //Are both touched?
//         if (HTouch.isPressed() == true && VTouch.isPressed() == true) {
//           telemetry.addData("HTouch", "PRESSED");
//           horizontal.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//           horizontal.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//           horizontal.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//           
//           telemetry.addData("VTouch", "PRESSED");
//           vertical.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//           vertical.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//           vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         } 
//         else if (HTouch.isPressed() == true && VTouch.isPressed() == false) {
//           
//           telemetry.addData("HTouch", "PRESSED");
//           horizontal.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//           horizontal.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//           horizontal.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
// 
//           // Bring down VSlide
//           telemetry.addData("VTouch", "NOT PRESSED");
//           vertical.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//           vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//           do {
//           vertical.setPower(-1);
//           } while (VTouch.isPressed() == false);
//           vertical.setPower(0);
//         }
//         else if (HTouch.isPressed() == false && VTouch.isPressed() == false) {
//          
//           // Bring in HSlide 1st
//             telemetry.addData("HTouch", "NOT PRESSED");
//             horizontal.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//             horizontal.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//             do {
//             horizontal.setPower(-1);
//             } while (HTouch.isPressed() == false);
//             horizontal.setPower(0);
//             
//           //Bring down VSlide next
//             telemetry.addData("VTouch", "NOT PRESSED");
//             vertical.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//             vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//             do {
//             vertical.setPower(-1);
//             } while (VTouch.isPressed() == false);
//             vertical.setPower(0);
//             
//         }
//         
//         
//         
//         //HSlide TouchSensor
//             // is it pressed?
//             if (HTouch.isPressed() == true) {
//             // button is pressed.
//             telemetry.addData("HTouch", "PRESSED");
//             horizontal.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//             horizontal.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//             horizontal.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//             } else {
//             // button is not pressed.
//             telemetry.addData("HTouch", "NOT PRESSED");
//             horizontal.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//             horizontal.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//             do {
//             horizontal.setPower(-1);
//             } while (HTouch.isPressed() == false);
//             horizontal.setPower(0);
//             }
//             
//         //VSlide TouchSensor
//             // is it pressed?
//             if (VTouch.isPressed() == true) {
//             // button is pressed.
//             telemetry.addData("VTouch", "PRESSED");
//             vertical.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//             vertical.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//             vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//             } else {
//             // button is not pressed.
//             telemetry.addData("VTouch", "NOT PRESSED");
//             vertical.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//             vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//             do {
//             vertical.setPower(-1);
//             } while (VTouch.isPressed() == false);
//             vertical.setPower(0);
//             }
//             
//             telemetry.update();
//             
//             vertical.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//             vertical.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//             vertical.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//             
//             horizontal.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//             horizontal.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//             horizontal.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         
//         while (opModeIsActive()) {
//             
//             telemetry.addData("Status", "Running");
// 
//             throttle = 0.35;
//     
//             if (gamepad1.left_bumper) {
//               throttle = 0.35;
//             }
//             if (gamepad1.right_bumper) {
//               throttle = 1;
//             } 
//             
//             double y = -gamepad1.left_stick_y;
//             double x = gamepad1.left_stick_x * 1.1;
//             double rx = gamepad1.right_stick_x;
//             
//              if (gamepad1.x) {
//                 imu.resetYaw();
//             }
//             
//             double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
// 
//             // Rotate the movement direction counter to the bot's rotation
//             double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
//             double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);
//             
//             double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
//             double powerFL = ((rotY + rotX + rx) / denominator) * throttle;
//             double powerBL = ((rotY - rotX + rx) / denominator) * throttle;
//             double powerFR = ((rotY - rotX - rx) / denominator) * throttle;
//             double powerBR = ((rotY + rotX - rx) / denominator) * throttle;
//           
//             FL.setPower(powerFL);
//             BL.setPower(powerBL);
//             FR.setPower(powerFR);
//             BR.setPower(powerBR);
// 
//         
//         //manual lift movement   
//         /*if (gamepad1.y) {
//           lift1.setPower(1);
//         } else if (gamepad1.a) {
//           lift1.setPower(-1);
//         } else {
//           lift1.setPower(0);
//         }*/
//         
//         if (gamepad1.y) {
//           lift1.setTargetPosition(2189);
//           lift2.setTargetPosition(2189);
//           lift1.setPower(1);
//           lift2.setPower(1);
//         } else if (gamepad1.a) {
//           lift1.setTargetPosition(0);
//           lift2.setTargetPosition(0);
//           lift1.setPower(1);
//           lift2.setPower(1);
//         }
//         
//       //one button new Hclaw
//         if (gamepad2.right_trigger > 0) {
//            // move to open position
//            HSlideClaw.setPosition(0.60);
//         } else {
//             // move to 0, closed position
//            HSlideClaw.setPosition(0);
//         } 
//         
//       //flip pivot up, pull Hslide in preset
//       if (gamepad2.right_bumper) {
//           // move pivot to up pos
//           HSlidePivot.setPosition(0);
//           //move Hslide in
//           horizontal.setTargetPosition(HSlidePos.zero.getPos());
//           horizontal.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//           horizontal.setPower(1);
//         } 
//         
//       //new Hclaw
//        // check to see if we need to move the servo.
//         /*if (gamepad2.right_bumper) {
//            // move to open position
//            HSlideClaw.setPosition(0.60);
//         } else if (gamepad2.right_trigger > 0) {
//             // move to 0, closed position
//            HSlideClaw.setPosition(0);
//         } */
//        
//         //old Hclaw
//         /*if (gamepad2.right_bumper) {
//             // open
//             HSlideClaw.setPosition(0);
//          } else if (gamepad2.right_trigger > 0) {
//              // close
//             HSlideClaw.setPosition(0.65);
//         } */
//         
//         if (gamepad2.left_bumper) {
//               // move to up pos
//              HSlidePivot.setPosition(0);
//           } else if (gamepad2.left_trigger > 0) {
//               // move to down pos
//              HSlidePivot.setPosition(1);
//           }
// 
//         telemetry.addData("Servo Claw Position", HSlideClaw.getPosition());
//         telemetry.addData("Servo Pivot Position", HSlidePivot.getPosition());
//         
//         //VERTICAL POSITIONING IN ADDITION TO MANUAL
//         if (gamepad2.y) {
//           vertical.setTargetPosition(Level.barHigh.getValue());
//           vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//           vertical.setPower(1);
//         } else if (gamepad2.x) {
//           vertical.setTargetPosition(Level.safePos.getValue());
//           vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//           vertical.setPower(1);
//         } else if (gamepad2.a) {
//           vertical.setTargetPosition(Level.wallLow.getValue());
//           vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//           vertical.setPower(1);
//         } else if (gamepad2.b) {
//           vertical.setTargetPosition(Level.wallHigh.getValue());
//           vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//           vertical.setPower(1);
//         } 
//         
//         double powerVertical = -gamepad2.right_stick_y; 
//         if (vertical.getCurrentPosition() >= verticalStop.heightLimit.getvLimit() && powerVertical > 0) {
//          
//         } else if (vertical.getCurrentPosition() <= verticalStop.bottomLimit.getvLimit() && powerVertical < 0) {
//          
//         } else if (Math.abs(-gamepad2.right_stick_y) > 0.5) { 
//         vertical.setTargetPosition((int)vertical.getCurrentPosition() + (int)(200 * (-gamepad2.right_stick_y)));
//         vertical.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//         vertical.setPower(1);
//         }
//         
//         double powerHorizontal = -gamepad2.left_stick_y; 
//         if (horizontal.getCurrentPosition() >= horizontalStop.forwardLimit.getLimit() && powerHorizontal > 0) {
//         //horizontal.setPower(0);  
//         } else if (horizontal.getCurrentPosition() <= horizontalStop.reverseLimit.getLimit() && powerHorizontal < 0) {
//         //horizontal.setPower(0); 
//         } else {
//         horizontal.setPower(powerHorizontal);   
//         }
//         
//         if (gamepad2.dpad_left) {
//            // move to 0 degrees.
//            VSlideClaw.setPosition(0.40);
//         } else if (gamepad2.dpad_right) {
//             // move to 90 degrees.
//            VSlideClaw.setPosition(0);
//         } 
//         
//         telemetry.addData("botHeading", botHeading);
//         telemetry.addData("vertical", vertical.getCurrentPosition());
//         telemetry.addData("horizontal", horizontal.getCurrentPosition());
//         telemetry.addData("lift1", lift1.getCurrentPosition());
//         telemetry.addData("VSlideClaw", VSlideClaw.getPosition());
//         telemetry.addData("throttle", throttle);
//         telemetry.addData("Left Encoder", FL.getCurrentPosition());  
//         telemetry.addData("Right Encoder", FR.getCurrentPosition());
//         telemetry.addData("BR FAKE Middle Encoder", BR.getCurrentPosition());
//         telemetry.addData("BL REAL Middle Encoder", BL.getCurrentPosition());
//         telemetry.update();
//         telemetry.update();
//         
//         }
//     }
// }
// 