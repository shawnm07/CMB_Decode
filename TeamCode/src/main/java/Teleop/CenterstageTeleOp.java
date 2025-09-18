// kage org.firstinspires.ftc.teamcode;
// 
// ort com.qualcomm.hardware.bosch.BNO055IMU;
// ort com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// ort com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// ort com.qualcomm.robotcore.hardware.DcMotor;
// ort com.qualcomm.robotcore.hardware.Servo;
// ort com.qualcomm.robotcore.util.ElapsedTime;
// ort com.qualcomm.robotcore.util.Range;
// ort org.firstinspires.ftc.robotcore.external.JavaUtil;
// ort org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
// ort org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
// ort org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
// 
// leOp(name = "CenterstageTeleOp (Blocks to Java)")
// lic class CenterstageTeleOp extends LinearOpMode {
// 
// rivate BNO055IMU imu;
// rivate Servo elbow;
// rivate Servo flap;
// rivate Servo platform;
// rivate Servo claw;
// rivate DcMotor FR;
// rivate DcMotor FL;
// rivate DcMotor BR;
// rivate DcMotor BL;
// rivate DcMotor arm;
// rivate DcMotor LSML;
// rivate DcMotor LSMR;
// 
// loat startHeading;
// oolean RobotView;
// ouble throttle;
// 
// **
// * This function is executed when this Op Mode is selected from the Driver Station.
// */
// Override
// ublic void runOpMode() {
//  BNO055IMU.Parameters imu_peram;
//  boolean dpadPresed;
//  double LidThrottle;
//  int flapplacement;
//  ElapsedTime flaptimer;
//  boolean Last_Value_of_1Y;
//  boolean WasAPressed;
//  boolean wasgampad2leftbumperpresed;
// 
//  imu = hardwareMap.get(BNO055IMU.class, "imu");
//  elbow = hardwareMap.get(Servo.class, "elbow");
//  flap = hardwareMap.get(Servo.class, "flap");
//  platform = hardwareMap.get(Servo.class, "platform");
//  claw = hardwareMap.get(Servo.class, "claw");
//  FR = hardwareMap.get(DcMotor.class, "FR");
//  FL = hardwareMap.get(DcMotor.class, "FL");
//  BR = hardwareMap.get(DcMotor.class, "BR");
//  BL = hardwareMap.get(DcMotor.class, "BL");
//  arm = hardwareMap.get(DcMotor.class, "arm");
//  LSML = hardwareMap.get(DcMotor.class, "LSML");
//  LSMR = hardwareMap.get(DcMotor.class, "LSMR");
// 
//  // Put initialization blocks here.
//  imu_peram = new BNO055IMU.Parameters();
//  imu_peram.angleUnit = BNO055IMU.AngleUnit.DEGREES;
//  imu.initialize(imu_peram);
//  startHeading = imu.getAngularOrientation(AxesReference.EXTRINSIC, AxesOrder.XYZ, AngleUnit.DEGREES).thirdAngle;
//  dpadPresed = false;
//  RobotView = false;
//  flapplacement = 0;
//  elbow.setDirection(Servo.Direction.REVERSE);
//  flap.setPosition(flapplacement);
//  elbow.setPosition(flapplacement);
//  flaptimer = new ElapsedTime();
//  flaptimer.reset();
//  platform.setPosition(0);
//  claw.setPosition(0);
//  FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//  FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//  BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//  BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//  FL.setDirection(DcMotor.Direction.REVERSE);
//  BL.setDirection(DcMotor.Direction.REVERSE);
//  arm.setDirection(DcMotor.Direction.REVERSE);
//  LSML.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//  LSMR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//  LSML.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//  LSMR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//  LSML.setDirection(DcMotor.Direction.REVERSE);
//  LSML.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//  LSMR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//  arm.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//  arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//  
//  waitForStart();
//  if (opModeIsActive()) {
//    // Put run blocks here.
//    throttle = 0.35;
//    LidThrottle = 0.5;
//    Last_Value_of_1Y = false;
//    WasAPressed = false;
//    wasgampad2leftbumperpresed = false;
//   
//   while (opModeIsActive()) {
//      // Put loop blocks here.
//      
//      if (!WasAPressed && gamepad1.a) {
//        RobotView = !RobotView;
//        startHeading = imu.getAngularOrientation(AxesReference.EXTRINSIC, AxesOrder.XYZ, AngleUnit.DEGREES).thirdAngle;
//        WasAPressed = true;
//      } else {
//        WasAPressed = false;
//      }
//      
//      if (gamepad1.left_bumper) {
//        throttle = 0.35;
//      }
//      
//      if (gamepad1.right_bumper) {
//        throttle = 1;
//      }
//      
//      throttle = Range.clip(throttle, 0, 1);
//      
//      meccanumdrive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
//      
//      if (gamepad1.x) {
//        LSML.setPower(LidThrottle * 1);
//        LSMR.setPower(LidThrottle * 1);
//      } else if (gamepad1.b) {
//        LSML.setPower(LidThrottle * -1);
//        LSMR.setPower(LidThrottle * -1);
//      } else {
//        LSML.setPower(LidThrottle * 0);
//        LSMR.setPower(LidThrottle * 0);
//      }
//      
//      if (Last_Value_of_1Y == false && gamepad1.y == true) {
//        if (LidThrottle == 1) {
//          LidThrottle = 0.5;
//        } else {
//          LidThrottle = 1;
//        }
//      }
//      
//      Last_Value_of_1Y = gamepad1.y;
//      if (gamepad2.y) {
//        arm.setPower(1);
//      } else if (gamepad2.a) {
//        arm.setPower(-1);
//      } else {
//        arm.setPower(0);
//      }
//      
//      if (gamepad2.left_bumper) {
//        flap.setPosition(0.74);
//        elbow.setPosition(0.74);
//      }
//      if (gamepad2.right_bumper) {
//        flap.setPosition(0);
//        elbow.setPosition(0);
//      }
//      
//      if (gamepad2.b) {
//        flap.setPosition(0.1);
//        elbow.setPosition(0.1);
//      }
//      
//      if (gamepad2.dpad_left) {
//        claw.setPosition(0.125);
//      }
//      
//      if (gamepad2.dpad_right) {
//        claw.setPosition(0);
//      }
//      
//      if (gamepad2.x) {
//        platform.setPosition(0.4);
//      }
//      
//      telemetry.addData("Lid Position Left", LSML.getCurrentPosition());
//      telemetry.addData("Lid Position Right", LSMR.getCurrentPosition());
//      telemetry.update();
//    }
//  }
// 
// 
// **
// * Describe this function...
// */
// rivate void meccanumdrive(double Forward, double strafe, float turn) {
//  float ROT;
//  double denominator;
//  double newForward;
//  double NewStraife;
// 
//  if (opModeIsActive()) {
//    // Put loop blocks here.
//    Forward = Forward * Math.abs(Forward);
//    strafe = strafe * Math.abs(strafe);
//    turn = turn * Math.abs(turn);
//    if (!RobotView) {
//      ROT = imu.getAngularOrientation(AxesReference.EXTRINSIC, AxesOrder.XYZ, AngleUnit.DEGREES).thirdAngle - startHeading;
//      //ROT = ROT - startHeading;
//      newForward = strafe * -Math.sin(ROT / 180 * Math.PI) + Forward * Math.cos(ROT / 180 * Math.PI);
//      NewStraife = strafe * Math.cos(ROT / 180 * Math.PI) + Forward * Math.sin(ROT / 180 * Math.PI);
//      Forward = newForward;
//      strafe = NewStraife;
//    }
//    denominator = JavaUtil.maxOfList(JavaUtil.createListWith(1, Math.abs(Forward) + Math.abs(strafe) + Math.abs(turn)));
//    FL.setPower(((Forward + strafe + turn) / denominator) * throttle);
//    BL.setPower((((Forward - strafe) + turn) / denominator) * throttle);
//    FR.setPower((((Forward - strafe) - turn) / denominator) * throttle);
//    BR.setPower(((Forward + (strafe - turn)) / denominator) * throttle);
//    telemetry.addData("forward", Forward);
//    telemetry.addData("straife", strafe);
//    telemetry.addData("turn", turn);
//    telemetry.addData("StartHeading", startHeading);
//    telemetry.addData("ROT", ROT);
//    telemetry.addData("RobotView", RobotView);
//    telemetry.addData("Throttle", throttle);
//  }
// 
// 
// 