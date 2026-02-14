//package org.firstinspires.ftc.teamcode;
//
//import androidx.annotation.NonNull;
//
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
//import com.acmerobotics.roadrunner.Action;
//import com.acmerobotics.roadrunner.ParallelAction;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.acmerobotics.roadrunner.SequentialAction;
//import com.acmerobotics.roadrunner.SleepAction;
//import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
//import com.acmerobotics.roadrunner.TranslationalVelConstraint;
//import com.acmerobotics.roadrunner.Vector2d;
//import com.acmerobotics.roadrunner.ftc.Actions;
//import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
//import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.hardware.CRServo;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.IMU;
//import com.qualcomm.robotcore.hardware.PIDFCoefficients;
//import com.qualcomm.robotcore.hardware.Servo;
//
//import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
//
//@Config
//@Autonomous(name = "AutoRedFar9", group = "Autonomous")
//public class AutoRedFar9 extends LinearOpMode {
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
//
//    double throttle;
//    double fwpInc = 0.6;
//    double hoodPos = 0.36; // used to be 0.4
//    double fwp = 0;
//    boolean FlyWheelOn = true;
//    boolean fwOn = true;
//    boolean incupDeb = false;
//    boolean incdownDeb = false;
//    boolean hoodIncUp = false;
//    boolean hoodIncDown = false;
//    boolean indexerDeb = false;
//    public double p = 100;
//    public double i = 0;
//    public double d = 0;
//    public double f = 13.5;
//    public double farVel = 1480; //used to be 1540
//
//    boolean loaded = true; //used to be false
//
//    long lastPressTime = 0;
//    long debounceDelay = 200; // milliseconds, adjust as needed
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
//        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
//                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
//                RevHubOrientationOnRobot.UsbFacingDirection.UP));
//        imu.initialize(parameters);
//
//        FWL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        FWL.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//
//        FWR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        FWR.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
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
////        Indexer.setDirection(DcMotor.Direction.REVERSE);
//
//        Pose2d initialPose = new Pose2d(62, 16, Math.toRadians(180));
//        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);
//
//        TrajectoryActionBuilder MovetoShoot = drive.actionBuilder(initialPose)
////                .strafeToConstantHeading(new Vector2d(58, -16))
////                .turnTo(Math.toRadians(202));
//                .strafeToConstantHeading(new Vector2d(58, 16))
//                .turnTo(Math.toRadians(161));
//
//        TrajectoryActionBuilder PickUpPos1 = MovetoShoot.endTrajectory().fresh()
////                .splineToLinearHeading(new Pose2d(29.5, -38, Math.toRadians(270)), Math.toRadians(270))
////                .lineToY(-55, new TranslationalVelConstraint(85.0));
//                .splineToLinearHeading(new Pose2d(38, 27, Math.toRadians(90)), Math.toRadians(90)) //x used to be 32, y used to be 38
//                .strafeToConstantHeading(new Vector2d(38, 47), new TranslationalVelConstraint(85.0)); // y used to be 55
//
//        TrajectoryActionBuilder ShootPos1 = PickUpPos1.endTrajectory().fresh()
////                .strafeToLinearHeading(new Vector2d(58, -16), Math.toRadians(202), new TranslationalVelConstraint(85.0));
//                .strafeToLinearHeading(new Vector2d(62, 16), Math.toRadians(160));
//
//        TrajectoryActionBuilder PickUpPos2 = ShootPos1.endTrajectory().fresh()
////                .turnTo(Math.toRadians(201))
////                .splineToLinearHeading(new Pose2d(3,-38, Math.toRadians(270)), Math.toRadians(270))
////                .lineToY(-55, new TranslationalVelConstraint(85.0));
//                .turnTo(Math.toRadians(161))
//                .splineToLinearHeading(new Pose2d(15,27, Math.toRadians(90)), Math.toRadians(90)) // x used to be 7
//                .lineToY(47, new TranslationalVelConstraint(85.0));
//
//        TrajectoryActionBuilder ShootPos2 = PickUpPos2.endTrajectory().fresh()
////                .strafeToLinearHeading(new Vector2d(58, -16), Math.toRadians(202), new TranslationalVelConstraint(85.0));;
//                .strafeToLinearHeading(new Vector2d(58, 16), Math.toRadians(160), new TranslationalVelConstraint(85.0)); //used to be 62
//
//        TrajectoryActionBuilder PickUpPos3 = ShootPos2.endTrajectory().fresh()
////                .turnTo(Math.toRadians(201))
////                .splineToLinearHeading(new Pose2d(-21,-59, Math.toRadians(270)), Math.toRadians(270));
//                .turnTo(Math.toRadians(161))
//                .splineToLinearHeading(new Pose2d(-13,48, Math.toRadians(90)), Math.toRadians(90));
//
//        TrajectoryActionBuilder ShootPos3 = PickUpPos3.endTrajectory().fresh()
////                .strafeToLinearHeading(new Vector2d(58, -16), Math.toRadians(192), new TranslationalVelConstraint(75.0)); //used to be 202
//                .strafeToConstantHeading(new Vector2d(58, 16), new TranslationalVelConstraint(75.0)) //y used to be -16
//                .turnTo(Math.toRadians(160) //used to be 202
//                );
//
////                .strafeToLinearHeading(new Vector2d(58, 16), Math.toRadians(160), new TranslationalVelConstraint(75.0));
//
//        TrajectoryActionBuilder End = ShootPos3.endTrajectory().fresh()
//                .strafeToLinearHeading(new Vector2d(40, 16), Math.toRadians(160), new TranslationalVelConstraint(100.0));;
//
//
//        waitForStart();
//
//        if (isStopRequested()) return;
////        while (opModeIsActive()) {
//        Actions.runBlocking(new SequentialAction(
//                        new ParallelAction(
//                                flyWheelFar(),
//                                MovetoShoot.build()
//                        ),
//                        //new SleepAction(1.0), //used to be 2.0
//                        shootAll2026(),
//                        new SleepAction(1.0),
//                        shootAll2026Off(),
//
//                        new ParallelAction(
//                                intaketoShoot2026(2000),
//                                PickUpPos1.build()
//                        ),
//
//                        ShootPos1.build(),
//
//                        intaketoShoot2026Off(),
//                        shootAll2026(),
//                        new SleepAction(1.0),
//
//                        new ParallelAction(
//                                intaketoShoot2026(2000),
//                                PickUpPos2.build()
//                        ),
//                        ShootPos2.build(),
//
//                        intaketoShoot2026Off(),
//                        shootAll2026(),
////                        new SleepAction(1.0),
////
////                        new ParallelAction(
////                                intaketoShoot2026(2000),
////                                PickUpPos3.build()
////                        ),
////
////                        ShootPos3.build(),
////
////                        intaketoShoot2026Off(),
////                        shootAll2026(),
//                        new SleepAction(1.0),
//                        End.build()
//
//
////
////
////
////
////
////
////
//
////                            indexer(),
////                            intaketoShoot(),
////                            indexer(),
////                            wait2k(), //add wait here?
////                            indexer(),
////                            intaketoShoot(),
////                            indexer(),
////                            wait2k(),
////                            indexer(),
////                            intaketoShoot(),
////                            new ParallelAction(
////                            flyWheelOff(),
////                            PickUpPos.build(),
////                                intakeThreetoShoot(),
////                                indexer()
////                            )
//                )
//        );
//        return;
//    }
//
//    public Action flyWheelFar() {
//        return new FlyWheelFar();
//    }
//
//    public Action flyWheelOff() {
//        return new FlyWheelOff();
//    }
//
//    public Action intaketoShoot2026(long timeoutMs) {
//        return new IntaketoShoot2026(timeoutMs);
//    }
//
//    public Action shootAll2026() {
//        return new ShootAll2026();
//    }
//
//    public Action shootAll2026Off() {
//        return new ShootAll2026Off();
//    }
//
//    public Action intaketoShoot2026Off() {
//        return new IntaketoShoot2026Off();
//    }
//
//    class FlyWheelFar implements Action {
//        // checks if the lift motor has been powered on
//        private boolean initialized = false;
//
//        // actions are formatted via telemetry packets as below
//        @Override
//        public boolean run(@NonNull TelemetryPacket packet) {
//            // powers on motor, if it is not on
//            if (!initialized) {
//                FWL.setVelocity(farVel);
//                FWR.setVelocity(farVel);
//                RHS.setPosition(hoodPos); //RHS REVERSED
//                LHS.setPosition(1-hoodPos);
//                initialized = true;
//
//            }
//            return false;
//        }
//
//    }
//
//    class FlyWheelOff implements Action {
//        // checks if the lift motor has been powered on
//        private boolean initialized = false;
//
//        // actions are formatted via telemetry packets as below
//        @Override
//        public boolean run(@NonNull TelemetryPacket packet) {
//            // powers on motor, if it is not on
//            if (!initialized) {
//                FWL.setPower(0);
//                FWR.setPower(0);
//                initialized = true;
//            }
//            return false;
//        }
//
//    }
//
//    class IntaketoShoot2026 implements Action {
//        private boolean initialized = false;
//        private long startTimeMs = 0;
//
//        private final long timeoutMs;
//        private static final double STOP_DIST_CM = 12.0;
//
//        public IntaketoShoot2026(long timeoutMs) {
//            this.timeoutMs = timeoutMs;
//        }
//
//        @Override
//        public boolean run(@NonNull TelemetryPacket packet) {
//            if (!initialized) {
//                startTimeMs = System.currentTimeMillis();
//                SorterLeft.setPower(1);
//                SorterRight.setPower(1);
//                Intake.setPower(1);
//                Indexer.setPower(1);
//                initialized = true;
//            }
//
//            long elapsed = System.currentTimeMillis() - startTimeMs;
//
//            packet.put("elapsed_ms", elapsed);
//            packet.put("timeout_ms", timeoutMs);
//            packet.put("distance_cm", DR.getDistance(DistanceUnit.CM));
//
//            if (DR.getDistance(DistanceUnit.CM) < STOP_DIST_CM || elapsed >= timeoutMs) {
//                Indexer.setPower(0);
//                return false;
//            }
//            return true;
//        }
//    }
//
//
//
//    class IntaketoShoot2026Off implements Action {
//        private boolean initialized = false;
//        @Override
//        public boolean run(@NonNull TelemetryPacket packet) {
//            // powers on motor, if it is not on
//            if (!initialized) {
//
//                if (DR.getDistance(DistanceUnit.CM) < 12) {
//                    loaded = true;
//                }
//
//                SorterLeft.setPower(0); //sorter forward
//                SorterRight.setPower(0);
//                Intake.setPower(0); //intake forward
//                Indexer.setPower(0);
//                initialized = true;
//            }
//            return false;
//        }
//    }
//
//    class ShootAll2026 implements Action {
//        private boolean initialized = false;
//        @Override
//        public boolean run(@NonNull TelemetryPacket packet) {
//            if (FWL.getVelocity() < (farVel-100)) {
//
//                return true;
//            }
//            // powers on motor, if it is not on
//            if (!initialized) {
//                loaded = false;
//                Intake.setPower(1);
//                SorterLeft.setPower(1);
//                SorterRight.setPower(1);
//                Indexer.setPower(1);
//                initialized = true;
//            }
//            return false;
//        }
//    }
//
//    class ShootAll2026Off implements Action {
//        private boolean initialized = false;
//        @Override
//        public boolean run(@NonNull TelemetryPacket packet) {
//            // powers on motor, if it is not on
//            if (!initialized) {
////                loaded = false;
//                Intake.setPower(10);
//                SorterLeft.setPower(0);
//                SorterRight.setPower(0);
//                Indexer.setPower(0);
//                initialized = true;
//            }
//            return false;
//        }
//    }
//
//
//}