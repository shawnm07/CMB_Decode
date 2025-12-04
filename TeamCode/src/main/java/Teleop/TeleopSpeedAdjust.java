//package Teleop;
//
//import com.qualcomm.hardware.limelightvision.LLResult;
//import com.qualcomm.hardware.limelightvision.Limelight3A;
//import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//import com.qualcomm.robotcore.hardware.IMU;
//import com.qualcomm.robotcore.hardware.CRServo;
//import com.qualcomm.robotcore.util.ElapsedTime;
//import com.qualcomm.robotcore.util.Range;
//
//
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
//
//@TeleOp
//public class TeleopSpeedAdjust extends LinearOpMode {
//
//    private IMU imu;
//    private DcMotor FR;
//    private DcMotor FL;
//    private DcMotor BR;
//    private DcMotor BL;
//    private DcMotorEx FlyWheel;
//    private DcMotor Intake;
//    private CRServo SorterLeft;
//    private CRServo SorterRight;
//    private DcMotor Indexer;
//    private Limelight3A ll;
//    double throttle;
//
//
//    boolean ButtonNumber;
//
//    boolean FlyWheelOn = false;
//
//    boolean llv =  false;
//
//    double fwMult = 2;
//    double fwOff = 0;
//
//    long lastPressTime = 0;
//    long debounceDelay = 200; // milliseconds, adjust as needed
//
//    @Override
//    public void runOpMode() {
//
//        imu = hardwareMap.get(IMU.class, "imu");
//        FR = hardwareMap.get(DcMotor.class, "FR");
//        FL = hardwareMap.get(DcMotor.class, "FL");
//        BR = hardwareMap.get(DcMotor.class, "BR");
//        BL = hardwareMap.get(DcMotor.class, "BL");
//        FlyWheel = hardwareMap.get(DcMotorEx.class, "FlyWheel");
//        Intake = hardwareMap.get(DcMotor.class, "Intake");
//        SorterLeft = hardwareMap.get(CRServo.class, "SorterLeft");
//        SorterRight = hardwareMap.get(CRServo.class, "SorterRight");
//        Indexer = hardwareMap.get(DcMotor.class, "Indexer");
//
//        ll = hardwareMap.get(Limelight3A.class, "limelight");
//        ll.pipelineSwitch(0);
//        ll.start();
//
//        FL.setDirection(DcMotor.Direction.REVERSE);
//        BL.setDirection(DcMotor.Direction.REVERSE);
//
//        FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//
//        FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//
//        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
//                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
//                RevHubOrientationOnRobot.UsbFacingDirection.UP));
//        imu.initialize(parameters);
//
//        FlyWheel.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        FlyWheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        FlyWheel.setDirection(DcMotorEx.Direction.REVERSE);
//        FlyWheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
//
//        Intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        Intake.setDirection(DcMotor.Direction.REVERSE);
//
//        SorterRight.setDirection(CRServo.Direction.REVERSE);
//
//        Indexer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        Indexer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        Indexer.setDirection(DcMotor.Direction.REVERSE);
//
//        ButtonNumber = true;
//
//        telemetry.addData("Status", "Initialized");
//        telemetry.update();
//
//        // Wait for the game to start (driver presses PLAY)
//        waitForStart();
//        // run until the end of the match (driver presses STOP)
//
//        while (opModeIsActive()) {
//
//            telemetry.addData("Status", "Running");
//
//            throttle = 0.35;
//
//            if (gamepad1.left_bumper) {
//                throttle = 0.35;
//            }
//            if (gamepad1.right_bumper) {
//                throttle = 1;
//            }
//
//            double y = -gamepad1.left_stick_y;
//            double x = gamepad1.left_stick_x * 1.1;
//            double rx = gamepad1.right_stick_x;
//
//            if (gamepad1.x) {
//                imu.resetYaw();
//            }
//
//            double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
//
//            // Rotate the movement direction counter to the bot's rotation
//            double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
//            double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);
//
//            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
//            double powerFL = ((rotY + rotX + rx) / denominator) * throttle;
//            double powerBL = ((rotY - rotX + rx) / denominator) * throttle;
//            double powerFR = ((rotY - rotX - rx) / denominator) * throttle;
//            double powerBR = ((rotY + rotX - rx) / denominator) * throttle;
//
//            double speedRPM = FlyWheel.getVelocity() / FlyWheel.getMotorType().getTicksPerRev() * 60;
//
//            LLResult llr = ll.getLatestResult();
//
//            if ((llr != null)&&( llr.isValid())){
//                llv = true;
//                telemetry.addData("tx", llr.getTx());
//                telemetry.addData("ty", llr.getTy());
//                telemetry.addData("pose", llr.getBotpose());
//            } else llv = false;
//            telemetry.addData("AprilTag Found", llv);
//
//            FL.setPower(powerFL);
//            BL.setPower(powerBL);
//            FR.setPower(powerFR);
//            BR.setPower(powerBR);
//
//            //FLYWHEEL ALTERNATE
//            if (gamepad2.b||gamepad1.b) {
//                FlyWheelOn = !FlyWheelOn;
//                double toggle = FlyWheelOn ? 1:0;
//                llr = ll.getLatestResult();
//                if (llr != null && llr.isValid()) {
//                    FlyWheel.setPower((llr.getTa()*fwMult+fwOff)*toggle); //speed based on ta
//                }
//            }
//
//
//            //AIM HEADING Gamepad1 A
//
//            if (gamepad1.a) {
//
//                double aimthresh = .2;
//                double SpeedMult = .02;
//                double SearchTime = 2;
//                Aim(aimthresh, SpeedMult, SearchTime);
//                /*while (Math.abs(ll.getLatestResult().getTx()) > aimthresh) {
//                    if (Math.abs(ll.getLatestResult().getTx()) == ll.getLatestResult().getTx()) {
//                        llr = ll.getLatestResult();
//                        while (llr!=null && llr.isValid() && llr.getTx() > aimthresh) {
//                            hSpeed = llr.getTx()*SpeedMult;
//                            FL.setPower(hSpeed);
//                            BL.setPower(hSpeed);
//                            FR.setPower(-hSpeed);
//                            BR.setPower(-hSpeed);
//                            LLResult llr2 = ll.getLatestResult();
//                            if (llr2 != null && llr2.isValid()) llr = llr2;
//                        }
//                    } else {
//                        llr = ll.getLatestResult();
//                        while (llr!=null && llr.isValid() && llr.getTx() < aimthresh) {
//                            hSpeed = llr.getTx()*SpeedMult;
//                            FL.setPower(-hSpeed);
//                            BL.setPower(-hSpeed);
//                            FR.setPower(hSpeed);
//                            BR.setPower(hSpeed);
//                            LLResult llr2 = ll.getLatestResult();
//                            if (llr2 != null && llr2.isValid()) llr = llr2;
//                        }
//                    }
//                    FL.setPower(0);
//                    BL.setPower(0);
//                    FR.setPower(0);
//                    BR.setPower(0);
//                } */
//            }
//
//            //INTAKE
//            if (gamepad2.dpad_up) {
//                Intake.setPower(1); //intake in //used to be .9
//            } else if (gamepad2.dpad_down) {
//                Intake.setPower(-1); //intake out
//            } else {
//                Intake.setPower(0);
//            }
//
//            //SORTER
//            if (gamepad2.start) {
//                SorterLeft.setPower(1); //sorter in
//                SorterRight.setPower(1);
//            } else if (gamepad2.right_bumper) {
//                SorterLeft.setPower(-1); //sorter reverse
//                SorterRight.setPower(-1);
//            } else {
//                SorterLeft.setPower(0);
//                SorterRight.setPower(0);
//            }
//
//            //INDEXER
//            if (gamepad2.right_trigger > 0) {
//                Indexer.setPower(1); //indexer on
//            } else if (gamepad2.y) {
//                Indexer.setPower(-1);
//            } else if (gamepad2.dpad_left) {
//                Indexer.setPower(1); //indexer on
//                sleep(250);
//                Indexer.setPower(0);
//            } else {
//                Indexer.setPower(0); //indexer off
//            }
//
//
//            if (gamepad2.y) {
//                Indexer.setPower(-1);
//            }
//
//            //INTAKE SORT
//            if (gamepad2.back) {
//                Intake.setPower(1); //intake forward
//                SorterLeft.setPower(-1); //sorter reverse
//                SorterRight.setPower(-1);
//            }
//
//            //INTAKE SHOOT
//            if (gamepad2.left_bumper) {
//                Intake.setPower(1); //intake forward
//                SorterLeft.setPower(1); //sorter forward
//                SorterRight.setPower(1);
//                //Indexer.setPower(1);
//            }
//
//            //SORT RETRIEVE
//            if (gamepad2.left_trigger > 0) {
//                Intake.setPower(-1); //intake forward
//                SorterLeft.setPower(1); //sorter reverse
//                SorterRight.setPower(1);
//            }
//
////                if (gamepad2.b && gamepad2.bWasPressed() && ButtonNumber) {
////                    FlyWheel.setPower(1);
////                    ButtonNumber = false;
////                }
////
////                if (gamepad2.b && gamepad2.bWasPressed() && !ButtonNumber) {
////                    FlyWheel.setPower(0);
////                    ButtonNumber = false;
////                }
//
//
//
//            telemetry.addData("botHeading", botHeading);
//            telemetry.addData("ButtonNumber = ", ButtonNumber);
//            telemetry.addData("throttle", throttle);
//            telemetry.addData("speedRPM", speedRPM);
//            telemetry.addData("FL pose", FL.getCurrentPosition());
//            telemetry.addData("FR pose", FR.getCurrentPosition());
//            telemetry.addData("BR pose", BR.getCurrentPosition());
//            telemetry.addData("BL pose", BL.getCurrentPosition());
//            telemetry.addData("Apriltag", ll.getLatestResult() != null && ll.getLatestResult().isValid());
//            telemetry.update();
//        }
//    }
//
//    public void Aim(double aimThresh, double speedMult, double maxSearchTime) {
//        ElapsedTime timer = new ElapsedTime();
//        boolean hasSeenTag = false;
//
//        while (opModeIsActive() && timer.seconds() < maxSearchTime) {
//
//            LLResult llr = ll.getLatestResult();
//            telemetry.addData("SEARCHING FOR APRIL TAG\nTime Left", maxSearchTime-timer.seconds());
//            telemetry.addData("Apriltag", llr != null && llr.isValid());
//            telemetry.addData("TX", llr.getTx());
//            telemetry.addData("TA", llr.getTa());
//            telemetry.update();
//
//            if (llr != null && llr.isValid()) {
//                hasSeenTag = true;
//
//                double tx = llr.getTx(); // horizontal offset in degrees
//
//                // Are we already aimed well enough?
//                if (Math.abs(tx) <= aimThresh) {
//                    break; // done aiming
//                }
//
//                // Proportional turn speed
//                double hSpeed = tx * speedMult;
//
//                //clamp max speed
//                hSpeed = Range.clip(hSpeed, -0.4, 0.4);
//
//                FL.setPower( hSpeed);
//                BL.setPower( hSpeed);
//                FR.setPower(-hSpeed);
//                BR.setPower(-hSpeed);
//
//            } else {
//                // No valid tag this frame
//
//                if (hasSeenTag) {
//                    //lost tag
//                    break;
//                } else {
//                    // no tag. search
//                    double searchPower = 0.15;
//
//                    FL.setPower( searchPower);
//                    BL.setPower( searchPower);
//                    FR.setPower(-searchPower);
//                    BR.setPower(-searchPower);
//                }
//            }
//
//            //idle();
//        }
//
//        //stop drive at the end
//        FL.setPower(0);
//        BL.setPower(0);
//        FR.setPower(0);
//        BR.setPower(0);
//    }
//}
