//package Teleop;
//
//import com.acmerobotics.roadrunner.Pose2d;
//import com.qualcomm.hardware.limelightvision.LLResult;
//import com.qualcomm.hardware.limelightvision.Limelight3A;
//import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
//import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.IMU;
//import com.qualcomm.robotcore.hardware.CRServo;
//import com.qualcomm.robotcore.hardware.PIDFCoefficients;
//import com.qualcomm.robotcore.hardware.Servo;
//import com.qualcomm.robotcore.util.Range;
//
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
//import org.firstinspires.ftc.teamcode.MecanumDrive;
//import org.firstinspires.ftc.teamcode.PoseStorage;
//
//@TeleOp
//public class BLUE_V2TeleOp extends LinearOpMode {
//
//    boolean red = false;
//
//    private IMU imu;
//    private DcMotor FR, FL, BR, BL;
//    private DcMotorEx FWL, FWR;
//    private DcMotor Intake;
//    private CRServo SorterLeft, SorterRight;
//    private Rev2mDistanceSensor DL, DR;
//    private Servo RHS, LHS;
//    private DcMotor Indexer;
//
//    double throttle;
//    double farHood = 0.445;
//    double hoodPos = farHood;
//
//    boolean fwOn = true;
//    public double p = 100, i = 0, d = 0, f = 13.5;
//
//    boolean loaded = false;
//
//    //------------SHOOTING---------
//    public double farVel = 1480;
//    public double targVel = farVel;
//    private static final double CLOSE_TA_THRESH = 0.50;
//
//    //------------AIM----------
//    private Limelight3A ll;
//    boolean llValid = false;
//    boolean close = false;
//    double tx;
//    double ta;
//
//    //-----RoadRunner Driving-----
//    private MecanumDrive drive;
//
//    // Goal coords (y is mirrored by alliance using your old pattern)
//    private static final double GOAL_X = -70.0;
//    private static final double GOAL_Y_ABS = 70.0;
//    double goalY = red ? GOAL_Y_ABS : -GOAL_Y_ABS;
//    private static final double goalX = GOAL_X;
//
//    // RR heading lock (fallback when LL not visible)
//    private double headingKp = 3.0;
//    private double headingKd = 0.2;
//    private double lastHeadingErr = 0;
//    private double lastHeadingT = 0;
//    private double maxOmega = 0.8;
//    private double omegaDeadBand = 1.5;
//
//    //------------TX AIM (Limelight override)----------
//    double aimthresh = 1;
//    double maxPower = 1;
//    double offset = .08;
//    double PowerMult = 0.06;
//    double root = 1.6;
//    public double aimPower = 0;
//    public double maxAimDelta = 0.3;
//    public double desiredAimPower = 0;
//    double txOffset = -2.5;
//    double lastAimTime = 0;
//
//    public double getDistanceLeft()  { return DL.getDistance(DistanceUnit.CM); }
//    public double getDistanceRight() { return DR.getDistance(DistanceUnit.CM); }
//
//    @Override
//    public void runOpMode() {
//
//        imu = hardwareMap.get(IMU.class, "imu");
//        FR = hardwareMap.get(DcMotor.class, "FR");
//        FL = hardwareMap.get(DcMotor.class, "FL");
//        BR = hardwareMap.get(DcMotor.class, "BR");
//        BL = hardwareMap.get(DcMotor.class, "BL");
//
//        FWL = hardwareMap.get(DcMotorEx.class, "FlyWheelLeft");
//        FWR = hardwareMap.get(DcMotorEx.class, "FlyWheelRight");
//        Intake = hardwareMap.get(DcMotor.class, "Intake");
//        SorterLeft = hardwareMap.get(CRServo.class, "SorterLeft");
//        SorterRight = hardwareMap.get(CRServo.class, "SorterRight");
//        RHS = hardwareMap.get(Servo.class, "RightHoodServo");
//        LHS = hardwareMap.get(Servo.class, "LeftHoodServo");
//        Indexer = hardwareMap.get(DcMotor.class, "Indexer");
//        DL = hardwareMap.get(Rev2mDistanceSensor.class, "DL");
//        DR = hardwareMap.get(Rev2mDistanceSensor.class, "DR");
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
//        //--------RoadRunner localization ONLY--------
//        drive = new MecanumDrive(hardwareMap, PoseStorage.currentPose);
//        drive.localizer.setPose(PoseStorage.currentPose);
//
//        // Limelight ONLY for tx/ta aiming + distance logic (no pose fusion)
//        ll = hardwareMap.get(Limelight3A.class, "limelight");
//        ll.pipelineSwitch(red ? 1 : 0);
//        ll.start();
//
//        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
//                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
//                RevHubOrientationOnRobot.UsbFacingDirection.UP));
//        imu.initialize(parameters);
//
//        //------FLYWHEEL------
//        FWR.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
//        FWL.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
//        FWR.setDirection(DcMotorEx.Direction.REVERSE);
//
//        PIDFCoefficients pidfCof = new PIDFCoefficients(p, 0, 0, f);
//        FWR.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCof);
//        FWL.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCof);
//
//        Intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        Intake.setDirection(DcMotor.Direction.REVERSE);
//
//        SorterLeft.setDirection(CRServo.Direction.REVERSE);
//
//        Indexer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        Indexer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//        telemetry.addData("Status", "Initialized");
//        telemetry.update();
//
//        waitForStart();
//
//        lastHeadingT = getRuntime();
//        lastAimTime = getRuntime();
//
//        while (opModeIsActive()) {
//
//            drive.updatePoseEstimate();
//            Pose2d odoPose = drive.localizer.getPose();
//
//            // Keep LL orientation updated (helps tx stability on some setups)
//            double imuYaw = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
//            ll.updateRobotOrientation(Math.toDegrees(imuYaw));
//
//            // ---- Read limelight (NO botpose) ----
//            LLResult llr = ll.getLatestResult();
//            llValid = (llr != null && llr.isValid());
//            if (llValid) {
//                tx = llr.getTx();
//                ta = llr.getTa();
//                close = ta > CLOSE_TA_THRESH;
//            }
//
//            //----------FLYWHEEL SPEEDS---------
//            if (llValid) {
//                if (close) {
//                    targVel = -99.17 * ta + 1324;
//                    hoodPos = -0.033 * ta + 0.25;
//                } else {
//                    targVel = -877.192982456 * ta + 1834.21052632;
//                    hoodPos = farHood;
//                }
//            }
//
//            // Throttle
//            throttle = 0.35;
//            if (gamepad1.right_bumper) throttle = 1.0;
//            if (gamepad1.left_bumper)  throttle = 0.35;
//
//            // Driver translation
//            double y = -gamepad1.left_stick_y;
//            double x = gamepad1.left_stick_x * 1.1;
//
//            // Manual rotation
//            double rxManual = gamepad1.right_stick_x;
//            double rx = rxManual;
//
//            // Aim mode (same as before)
//            boolean aimMode = (gamepad1.a || gamepad2.a || gamepad2.right_trigger > 0);
//
//            // If aiming and driver isn't manually turning:
//            if (aimMode && Math.abs(rxManual) < 0.2) {
//                if (llValid) {
//                    // OVERRIDE rx using tx aim when target is visible
//                    rx = computeTxAimRx(llr);
//                } else {
//                    // FALL BACK to RR goal lock when LL not visible
//                    rx = computeGoalLockRx(odoPose);
//                }
//            } else {
//                // not aiming -> slowly decay aimPower so it doesn't "stick"
//                aimPower *= 0.8;
//            }
//
//            // Optional reset heading / pose
//            if (gamepad1.x) {
//                imu.resetYaw();
//                Pose2d p = drive.localizer.getPose();
//                drive.localizer.setPose(new Pose2d(p.position.x, p.position.y, 0));
//                odoPose = drive.localizer.getPose();
//
//                // reset controllers so they don't spike
//                lastHeadingErr = 0;
//                lastHeadingT = getRuntime();
//                aimPower = 0;
//                desiredAimPower = 0;
//                lastAimTime = getRuntime();
//            }
//
//            // Field-centric drive using RR heading
//            double botHeading = odoPose.heading.toDouble();
//            double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
//            double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);
//
//            double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
//            double powerFL = ((rotY + rotX + rx) / denominator) * throttle;
//            double powerBL = ((rotY - rotX + rx) / denominator) * throttle;
//            double powerFR = ((rotY - rotX - rx) / denominator) * throttle;
//            double powerBR = ((rotY + rotX - rx) / denominator) * throttle;
//
//            FL.setPower(powerFL);
//            BL.setPower(powerBL);
//            FR.setPower(powerFR);
//            BR.setPower(powerBR);
//
//            // LOADED
//            if (DR.getDistance(DistanceUnit.CM) < 8) loaded = true;
//
//            // SORTER
//            if (gamepad2.start) {
//                SorterLeft.setPower(1);
//                SorterRight.setPower(1);
//            } else if (gamepad2.right_bumper) {
//                SorterLeft.setPower(-1);
//                SorterRight.setPower(-1);
//            } else {
//                SorterLeft.setPower(0);
//                SorterRight.setPower(0);
//            }
//
//            // INTAKE SHOOT
//            if (gamepad2.left_bumper) {
//                Intake.setPower(1);
//                SorterLeft.setPower(1);
//                SorterRight.setPower(1);
//                if (!loaded) Indexer.setPower(1);
//                else Indexer.setPower(0);
//            } else {
//                Intake.setPower(0);
//                Indexer.setPower(0);
//            }
//
//            // ALL SHOOT
//            if (gamepad2.right_trigger > 0) {
//                loaded = false;
//                Intake.setPower(1);
//                SorterLeft.setPower(1);
//                SorterRight.setPower(1);
//                Indexer.setPower(1);
//            }
//
//            // SORT RETRIEVE
//            if (gamepad2.left_trigger > 0) {
//                Intake.setPower(-1);
//                SorterLeft.setPower(-1);
//                SorterRight.setPower(-1);
//            }
//
//            // Flywheel + hood
//            FWL.setVelocity(fwOn ? targVel : 0);
//            FWR.setVelocity(fwOn ? targVel : 0);
//            RHS.setPosition(hoodPos);
//            LHS.setPosition(1 - hoodPos);
//
//            //Tuning
//            if (gamepad1.dpadUpWasPressed()) PowerMult += 0.03;
//            if (gamepad1.dpadDownWasPressed()) PowerMult -= 0.03;
//            if (gamepad1.dpadLeftWasPressed()) root -= 0.03;
//            if (gamepad1.dpadRightWasPressed()) root += 0.03;
//            if (gamepad2.dpadUpWasPressed()) offset += 0.03;
//            if (gamepad2.dpadDownWasPressed()) offset -= 0.03;
//            if (gamepad2.dpadLeftWasPressed()) headingKp -= 0.05;
//            if (gamepad2.dpadRightWasPressed()) headingKp += 0.05;
//
//
//            // ---- Telemetry ----
//            telemetry.addData("LL valid", llValid);
//            telemetry.addData("tx", llValid ? tx : 0);
//            telemetry.addData("ta", llValid ? ta : 0);
//            telemetry.addData("aimMode", aimMode);
//            telemetry.addData("rxManual", rxManual);
//            telemetry.addData("rxUsed", rx);
//
//            telemetry.addData("RR Pose", odoPose);
//            //telemetry.addData("HeadingKp", headingKp);
//            //telemetry.addData("HeadingKd", headingKd);
//            telemetry.addData("PowerMult", PowerMult);
//            telemetry.addData("root", root);
//            telemetry.addData("offset", offset);
//            telemetry.addData("headingKp", headingKp);
//
//            telemetry.addData("Target Velocity", targVel);
//            telemetry.addData("FlyWheel RPM", FWL.getVelocity());
//            telemetry.addData("Hood Pos", hoodPos);
//
//            telemetry.update();
//        }
//    }
//
//    // --- RR fallback heading lock ---
//    private double computeGoalLockRx(Pose2d pose) {
//        double dx = goalX - pose.position.x;
//        double dy = goalY - pose.position.y;
//
//        double targetHeading = Math.atan2(dy, dx);
//        double currentHeading = pose.heading.toDouble();
//
//        double err = wrapAngle(targetHeading - currentHeading);
//
//        double now = getRuntime();
//        double dt = now - lastHeadingT;
//        if (dt <= 1e-3) dt = 1e-3;
//        lastHeadingT = now;
//
//        double derr = (err - lastHeadingErr) / dt;
//        lastHeadingErr = err;
//
//        double omega = headingKp * err + headingKd * derr;
//
//        omega = Range.clip(omega, -maxOmega, maxOmega);
//        omega *= (0.4 + 0.6 * throttle);
//
//        if (Math.abs(err) < Math.toRadians(omegaDeadBand)) omega = 0;
//
//        return omega;
//    }
//
//    // --- Limelight tx override aiming (returns rx, DOES NOT set motor powers) ---
//    private double computeTxAimRx(LLResult llr) {
//        if (llr == null || !llr.isValid()) return 0;
//
//        double now = getRuntime();
//        double dt = now - lastAimTime;
//        if (dt <= 1e-3) dt = 1e-3;
//        lastAimTime = now;
//
//        double maxDelta = maxAimDelta * dt;
//
//        // same offset logic you had
//        double txAdj = llr.getTx() + (txOffset * (red ? -1 : 1));
//
//        // deadzone: if close enough, return 0 and decay aimPower
//        if (Math.abs(txAdj) <= aimthresh) {
//            aimPower *= 0.7;
//            return 0;
//        }
//
//        double shapedTx = Math.signum(txAdj) * Math.pow(Math.abs(txAdj), 1.0 / root);
//        double txSign = Math.signum(txAdj);
//
//        desiredAimPower = (PowerMult * shapedTx) - (txSign * offset);
//        desiredAimPower = Range.clip(desiredAimPower, -maxPower, maxPower);
//
//        // ramp limit like you were doing
//        aimPower += Range.clip(desiredAimPower - aimPower, -maxDelta, maxDelta);
//
//        // IMPORTANT: aimPower is what we return as rx
//        return aimPower;
//    }
//
//    private double wrapAngle(double angle) {
//        while (angle > Math.PI) angle -= 2 * Math.PI;
//        while (angle < -Math.PI) angle += 2 * Math.PI;
//        return angle;
//    }
//}
