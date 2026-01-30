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
//
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
//import org.firstinspires.ftc.teamcode.MecanumDrive;
//import org.firstinspires.ftc.teamcode.PoseStorage;
//
//
//@TeleOp
//public class BLUE_RRTeleOp extends LinearOpMode {
//
//    boolean red = false;
//
//    private IMU imu;
//    private DcMotor FR;
//    private DcMotor FL;
//    private DcMotor BR;
//    private DcMotor BL;
//    private DcMotorEx FWL;
//    private DcMotorEx FWR;
//    private DcMotor Intake;
//    private CRServo SorterLeft;
//    private CRServo SorterRight;
//    private Rev2mDistanceSensor DL;
//    private Rev2mDistanceSensor DR;
//
//    private Servo RHS; //RightHoodServo
//
//    private Servo LHS; //LeftHoodServo
//    private DcMotor Indexer;
//    double throttle;
//    double fwpInc = 0.6;
//    double farHood =0.445;
//    double hoodPos = farHood;
//    double fwp = 0;
//
//    boolean ButtonNumber;
//
//    boolean fwOn = true;
//    boolean incupDeb = false;
//    boolean incdownDeb = false;
//    boolean hoodIncUp = false;
//    boolean hoodIncDown = false;
//    public double p = 100;
//    public double i = 0;
//    public double d = 0;
//    public double f = 13.5;
//
//    boolean loaded = false;
//
//    //------------SHOOTING---------
//    public double farVel = 1480;
//    public double closeVel = 1230;
//    public double targVel = farVel;
//    private static final double CLOSE_TA_THRESH = 0.50;
//
//
//    //------------AIM----------
//    private Limelight3A ll;
//    boolean llValid = false;
//
//    boolean close = false;
//    double tx;
//    double ta;
//
//    //-----Localized Driving-----
//
//    private MecanumDrive drive;
//
//    // TODO: put your real field coords (inches) for BLUE and RED goal centers
//    private static final double GOAL_X = 70.0;
//    double goalY = red ? GOAL_X : -GOAL_X;
//    private static final double goalX =  -70.0;
//
//
//    private double headingKp = 3.0;   // start 2.5–5
//    private double headingKd = 0.2;   // start 0–0.5
//    private double lastHeadingErr = 0;
//    private double lastHeadingT = 0;
//    private double maxOmega = 0.8;    // max rx power aim
//    private double omegaDeadBand = 1.5;
//    private double distGate = 18;
//    private double degGate = 30;
//
//    double snap = .8;
//    double snapOut = .8;
//
//
//    boolean posInitialized = false;
//
//    // --- Vision persistence filter ---
//    private int visionOutlierStreak = 0;
//    private Pose2d lastVisionPose = null;
//
//    // tune these
//    private static final int INIT_STREAK = 2;
//    private static final int OUTLIER_STREAK = 3;
//
//    private static final double CONSENSUS_DIST = 24;  // inches frames must agree
//    private static final double CONSENSUS_HEADING = Math.toRadians(35); // degrees frames must agree
//    private static final double MIN_TA = 0.08;
//    private int initCount = 0;
//    private Pose2d initLast = null;
//
//
//
//    public double getDistanceLeft() {
//        return DL.getDistance(DistanceUnit.CM);
//    }
//
//    public double getDistanceRight() {
//        return DR.getDistance(DistanceUnit.CM);
//    }
//
//    @Override
//    public void runOpMode() {
//
//        imu = hardwareMap.get(IMU.class, "imu");
//        FR = hardwareMap.get(DcMotor.class, "FR");
//        FL = hardwareMap.get(DcMotor.class, "FL");
//        BR = hardwareMap.get(DcMotor.class, "BR");
//        BL = hardwareMap.get(DcMotor.class, "BL");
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
//
//
//        //--------LOCALIZATION--------
//        drive = new MecanumDrive(hardwareMap, PoseStorage.currentPose);
//        drive.localizer.setPose(PoseStorage.currentPose);
//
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
//
//        FWR = hardwareMap.get(DcMotorEx.class, "FlyWheelRight");
//        FWL = hardwareMap.get(DcMotorEx.class, "FlyWheelLeft");
//        FWR.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
//        FWL.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
//        FWR.setDirection(DcMotorEx.Direction.REVERSE);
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
//        ButtonNumber = true;
//
//        telemetry.addData("Status", "Initialized");
//        telemetry.update();
//
//        waitForStart();
//
//
//
//        while (opModeIsActive()) {
//
//            drive.updatePoseEstimate();
//            Pose2d odoPose = drive.localizer.getPose();
//
//            double imuYaw = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
//            ll.updateRobotOrientation(Math.toDegrees(imuYaw));
//
//            LLResult llr = ll.getLatestResult();
//            if (llr != null && llr.isValid() && llr.getBotpose_MT2() != null) {
//                llValid = true;
//
//                tx = llr.getTx();
//                ta = llr.getTa();
//                close = ta > CLOSE_TA_THRESH;
//
//                //LIMELIGHT POSE CORRECTION
//
//                Pose3D p = llr.getBotpose();
//
//                double xIn = p.getPosition().x * 39.3701;
//                double yIn = p.getPosition().y * 39.3701;
//                double hRad = p.getOrientation().getYaw(AngleUnit.RADIANS);
//
//
//                Pose2d visionPose = new Pose2d(xIn, yIn, hRad);
//
//                boolean inBound = (Math.abs(xIn) < 216 && Math.abs(yIn) < 216);
//
//                double dx = visionPose.position.x - odoPose.position.x;
//                double dy = visionPose.position.y - odoPose.position.y;
//                double dist = Math.hypot(dx, dy);
//
//                double headingJump = visionPose.heading.toDouble() - odoPose.heading.toDouble();
//                headingJump = wrapAngle(headingJump);
//
//                boolean consistentOutlier = false;
//
//
//                //----INITIALIZE POSE-----
//                if (!posInitialized) {
//                    if (llValid && ta > MIN_TA) {
//                        if (initLast == null) {
//                            initLast = visionPose;
//                            initCount = 1;
//                        } else {
//                            double dd = Math.hypot(
//                                    visionPose.position.x - initLast.position.x,
//                                    visionPose.position.y - initLast.position.y
//                            );
//                            double dh = Math.abs(wrapAngle(visionPose.heading.toDouble() - initLast.heading.toDouble()));
//
//                            if (dd < CONSENSUS_DIST && dh < CONSENSUS_HEADING) {
//                                initCount++;
//                                initLast = visionPose;
//                            } else {
//                                initCount = 1; // restart if jumped
//                                initLast = visionPose;
//                            }
//                        }
//
//                        if (initCount >= INIT_STREAK) {
//                            if (inBound) {
//                                drive.localizer.setPose(visionPose);
//                                posInitialized = true;
//                                initCount = 0;
//                                initLast = null;
//                            }
//                        }
//                    } else {
//                        initCount = 0;
//                        initLast = null;
//                    }
//                } else {
//
//                    //----OUTLIER CHECK----
//                    if (lastVisionPose != null) {
//                        double vdx = visionPose.position.x - lastVisionPose.position.x;
//                        double vdy = visionPose.position.y - lastVisionPose.position.y;
//                        double vDist = Math.hypot(vdx, vdy);
//
//                        double vHead = Math.abs(wrapAngle(visionPose.heading.toDouble() - lastVisionPose.heading.toDouble()));
//
//                        consistentOutlier = (vDist < CONSENSUS_DIST) && (vHead < CONSENSUS_HEADING);
//                    }
//
//                    if ((dist < distGate) && (Math.abs(headingJump) < Math.toRadians(degGate)) && ta > MIN_TA) {
//                        visionOutlierStreak = 0; // reset outlier
//                        lastVisionPose = visionPose;
//
//                        double newX = odoPose.position.x + snap * dx;
//                        double newY = odoPose.position.y + snap * dy;
//
//                        double dH = wrapAngle(visionPose.heading.toDouble() - odoPose.heading.toDouble());
//                        double newH = odoPose.heading.toDouble() + snap * dH;
//
//                        if (inBound) drive.localizer.setPose(new Pose2d(newX, newY, newH));
//
//                    } else {
//                        // possible drift
//                        if (consistentOutlier && inBound && ta > MIN_TA) visionOutlierStreak++;
//                        else visionOutlierStreak = 0;
//
//                        lastVisionPose = visionPose;
//
//                        if (visionOutlierStreak >= OUTLIER_STREAK) { // Odom Wrong
//                            visionOutlierStreak = 0;
//
//                            double newX = odoPose.position.x + snapOut * dx;
//                            double newY = odoPose.position.y + snapOut * dy;
//
//                            double dH = wrapAngle(visionPose.heading.toDouble() - odoPose.heading.toDouble());
//                            double newH = odoPose.heading.toDouble() + snapOut * dH;
//
//                            if (inBound && ta > MIN_TA) drive.localizer.setPose(new Pose2d(newX, newY, newH));
//                        }
//                    }
//                }
//
//
//
//                odoPose = drive.localizer.getPose();
//
//                //---DEBUG TELEMETRY---
//                //telemetry.addLine("\n--- Vision vs Odom ---");
//                /*telemetry.addData("OdoPose", odoPose);
//                telemetry.addData("\nVisPose", visionPose);
//
//                telemetry.addData("dx", dx);
//                telemetry.addData("dy", dy);
//                telemetry.addData("dist (in)", dist);
//                telemetry.addData("headingJump (deg)", Math.toDegrees(headingJump));
//
//                telemetry.addData("streak", visionOutlierStreak);
//                telemetry.addData("consistentOutlier", consistentOutlier);
//
//                telemetry.addData("initialized", posInitialized);
//                telemetry.addData("init streak", initCount);
//
//                telemetry.addData("distGate", distGate);
//                telemetry.addData("degGate", degGate);
//                telemetry.addData("snap", snap);
//                telemetry.addData("snapOut", snapOut); */
//                //---END TELEMETRY---
//
//            } else llValid = false;
//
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
//
//            double rxManual = gamepad1.right_stick_x;
//            double rx = rxManual;
//
//            boolean aimMode = (gamepad1.a || gamepad2.a || gamepad2.right_trigger > 0);
//            if (aimMode && Math.abs(rxManual) < 0.2) rx = computeGoalLockRx(odoPose);
//
//
//            if (gamepad1.x) {
//                imu.resetYaw();
//                Pose2d p = drive.localizer.getPose();
//                drive.localizer.setPose(new Pose2d(p.position.x, p.position.y, 0));
//                odoPose = drive.localizer.getPose();
//                posInitialized = false;
//                visionOutlierStreak = 0;
//                lastVisionPose = null;
//                initCount = 0;
//                initLast = null;
//            }
//
//
//            double botHeading = odoPose.heading.toDouble();
//
//            // Rotate the movement direction counter to the bot's rotation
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
//            //FLYWHEEL ALTERNATE
//            if (gamepad2.x || gamepad1.y) {
//                fwp = 1;//far zone best
//                fwOn = true;
//            }
//            if (gamepad2.b) {  //used to be if (gamepad2.b || gamepad1.a) {
//                fwp = 0; //far zone best
//                fwOn = false;
//            }
//            if (gamepad1.b || gamepad2.y) {
//                fwp = fwpInc; //0.8
//            }
//
//
//            //Tuning
//            if (gamepad2.dpad_up) {
//                if (!incupDeb) {
//                    incupDeb = true;
//                    //Insert Tune Up
//
//                    headingKd += 0.01;
//                }
//            } else incupDeb = false;
//            if (gamepad2.dpad_down) {
//                if (!incdownDeb) {
//                    incdownDeb = true;
//                    //Insert Tune Down
//
//                    headingKd -= 0.01;
//
//                }
//            } else incdownDeb = false;
//
//            //Hood Adjust
//            if (gamepad1.dpad_up) {
//                if (!hoodIncUp) {
//                    hoodIncUp = true;
//                    //Insert Tune Up
//
//                    headingKp += 0.05;
//
//                }
//            } else hoodIncUp = false;
//            if (gamepad1.dpad_down) {
//                if (!hoodIncDown) {
//                    hoodIncDown = true;
//                    //Insert Tune Down
//
//                    headingKp -= 0.05;
//
//                }
//            } else hoodIncDown = false;
//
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
//            if (DR.getDistance(DistanceUnit.CM) < 8) loaded = true; //used to be < 12 --9 is pretty good
//
//
//
//            //INTAKE SHOOT
//            if (gamepad2.left_bumper) {
//                Intake.setPower(1); //intake forward
//                SorterLeft.setPower(1); //sorter forward
//                SorterRight.setPower(1);
//                if (!loaded) {
//                    Indexer.setPower(1);
//                } else Indexer.setPower(0);
//            } else {
//                Intake.setPower(0);
//                Indexer.setPower(0);
//            }
//
//            //ALL SHOOT
//            if (gamepad2.right_trigger > 0) {
//                loaded = false;
//                Intake.setPower(1);
//                SorterLeft.setPower(1);
//                SorterRight.setPower(1);
//                Indexer.setPower(1);
//            }
//
//            //SORT RETRIEVE
//            if (gamepad2.left_trigger > 0) {
//                Intake.setPower(-1); //intake forward
//                SorterLeft.setPower(-1); //sorter reverse
//                SorterRight.setPower(-1);
//            }
//
//            FWL.setVelocity(fwOn ? targVel : 0);
//            FWR.setVelocity(fwOn ? targVel : 0);
//            RHS.setPosition(hoodPos); //RHS REVERSED
//            LHS.setPosition(1-hoodPos);
//
//
//            double rrHeading = odoPose.heading.toDouble();
//            double headingDiff = wrapAngle(imuYaw - rrHeading);
//
//            //TUNING ONLY
//            //telemetry.addLine("Tuning:");
//            telemetry.addData("HeadingKp", headingKp);
//            telemetry.addData("HeadingKd", headingKd);
//
//            telemetry.addData("IMU yaw", Math.toDegrees(imuYaw));
//            telemetry.addData("RR heading", Math.toDegrees(rrHeading));
//            telemetry.addData("IMU-RR diff", Math.toDegrees(headingDiff));
//
//            telemetry.addData("Position", drive.localizer.getPose());
//            telemetry.addData("throttle", throttle);
//
//            telemetry.addData("DL", DL.getDistance(DistanceUnit.CM));
//            telemetry.addData("DR", DR.getDistance(DistanceUnit.CM));
//            telemetry.addData("LOADED", loaded);
//
//            telemetry.addData("Target Velocity", targVel);
//            telemetry.addData("FlyWheel RPM", FWL.getVelocity());
//            telemetry.addData("Hood Pos", hoodPos);
//
//            telemetry.update();
//        }
//    }
//
//    //AIM FUNCTIONS
//
//    private double computeGoalLockRx(Pose2d pose) {
//
//        double dx = goalX - pose.position.x;
//        double dy = goalY - pose.position.y;
//
//        double targetHeading = Math.atan2(dy, dx);       // radians
//        double currentHeading = pose.heading.toDouble(); // radians
//
//        // angle error wrap to (-pi, pi]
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
//        double omega = headingKp * err + headingKd * derr; //Calculate Omega
//
//        // convert to your rx power range
//        omega = Range.clip(omega, -maxOmega, maxOmega);
//        omega *= (0.4 + 0.6 * throttle);
//
//        // optional: deadband to avoid jitter
//        if (Math.abs(err) < Math.toRadians(omegaDeadBand)) omega = 0;
//
//        return omega;
//    }
//
//    private double wrapAngle(double angle) {
//        while (angle > Math.PI) angle -= 2 * Math.PI;
//        while (angle < -Math.PI) angle += 2 * Math.PI;
//        return angle;
//    }
//
//    public void Stop(boolean end) {
//        FL.setPower(0); BL.setPower(0);
//        FR.setPower(0); BR.setPower(0);
//    }
//    private void setTurn(double pwr) {
//        FL.setPower(pwr);
//        BL.setPower(pwr);
//        FR.setPower(-pwr);
//        BR.setPower(-pwr);
//    }
//}
