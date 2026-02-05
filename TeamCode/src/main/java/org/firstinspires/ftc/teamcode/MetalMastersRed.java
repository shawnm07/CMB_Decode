package org.firstinspires.ftc.teamcode;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@Config
@Autonomous(name = "MetalMastersRed", group = "Autonomous")
public class MetalMastersRed extends LinearOpMode {

    boolean red = true;

    private IMU imu;
    private DcMotor FR;
    private DcMotor FL;
    private DcMotor BR;
    private DcMotor BL;
    private DcMotorEx FWL;
    private DcMotorEx FWR;
    private DcMotor Intake;
    private CRServo SorterLeft;
    private CRServo SorterRight;
    private Rev2mDistanceSensor DR;

    private Servo RHS; //RightHoodServo

    private Servo LHS; //LeftHoodServo
    private DcMotor Indexer;

    double throttle;
    double fwpInc = 0.6;
    double fwp = 0;
    boolean FlyWheelOn = true;
    boolean fwOn = true;
    boolean incupDeb = false;
    boolean incdownDeb = false;
    boolean hoodIncUp = false;
    boolean hoodIncDown = false;
    boolean indexerDeb = false;
    public double p = 100;
    public double i = 0;
    public double d = 0;
    public double f = 13.5;
    public long farVel = 1540; //used to be 1540
    public long closeVel = 1220;
    public long targVel;
    double farHood = 0.45; //used to be 0.4
    double closeHood = 0.36;



    boolean loaded = true; //used to be false
    boolean reverse = false;

    long lastPressTime = 0;
    long debounceDelay = 200; // milliseconds, adjust as needed


    public double getDistanceRight() {
        return DR.getDistance(DistanceUnit.CM);
    }

    //------------AIM----------
    private Limelight3A ll;
    boolean AimMode = false;
    double aimthresh = 1;
    double maxPower = 1;
    double offset = .34;
    double PowerMult = .34;
    double MoveMult = 0.7;
    double root = 5.37;
    public double aimPower = 0;
    public double maxAimDelta = 0.05;
    public double desiredAimPower = 0;
    double txOffset = -2.5;
    double lastAimTime = 0;
    double movePower;
    double minAim = 0.08;
    double tx;
    double lastTx;
    double txCurrent;
    double ta;


    @Override
    public void runOpMode() {

        imu = hardwareMap.get(IMU.class, "imu");
        FR = hardwareMap.get(DcMotor.class, "FR");
        FL = hardwareMap.get(DcMotor.class, "FL");
        BR = hardwareMap.get(DcMotor.class, "BR");
        BL = hardwareMap.get(DcMotor.class, "BL");
        FWL = hardwareMap.get(DcMotorEx.class, "FlyWheelLeft");
        FWR = hardwareMap.get(DcMotorEx.class, "FlyWheelRight");
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        SorterLeft = hardwareMap.get(CRServo.class, "SorterLeft");
        SorterRight = hardwareMap.get(CRServo.class, "SorterRight");
        RHS = hardwareMap.get(Servo.class, "RightHoodServo");
        LHS = hardwareMap.get(Servo.class, "LeftHoodServo");
        Indexer = hardwareMap.get(DcMotor.class, "Indexer");
        DR = hardwareMap.get(Rev2mDistanceSensor.class, "DR");

        FL.setDirection(DcMotor.Direction.REVERSE);
        BL.setDirection(DcMotor.Direction.REVERSE);

        FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.UP));
        imu.initialize(parameters);

        ll = hardwareMap.get(Limelight3A.class, "limelight");
        ll.pipelineSwitch(red ? 1 : 0);
        ll.start();

        FWL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FWL.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        FWR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FWR.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        FWR.setDirection(DcMotorEx.Direction.REVERSE);

        PIDFCoefficients pidfCof = new PIDFCoefficients(p, 0, 0, f);
        FWR.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCof);
        FWL.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCof);

        Intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Intake.setDirection(DcMotor.Direction.REVERSE);

        SorterLeft.setDirection(CRServo.Direction.REVERSE);

        Indexer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        Indexer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        Indexer.setDirection(DcMotor.Direction.REVERSE);

        Pose2d initialPose = new Pose2d(62, 16, Math.toRadians(180)); //y used to be 64 new Pose2d(10, -53, Math.toRadians(90)
        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);

        TrajectoryActionBuilder MovetoShoot = drive.actionBuilder(initialPose)
                .strafeToConstantHeading(new Vector2d(58, 16), new TranslationalVelConstraint(100))
                .turnTo(Math.toRadians(160)); //used to be 202, 201

//        TrajectoryActionBuilder PickUpPos2 = MovetoShoot.endTrajectory().fresh()
////                .splineToLinearHeading(new Pose2d(2,-55, Math.toRadians(270)), Math.toRadians(270)); //x used to be 4
//////                .lineToY(-55, new TranslationalVelConstraint(85.0)); //38
//                .splineToLinearHeading(new Pose2d(17,23, Math.toRadians(90)), Math.toRadians(90), new TranslationalVelConstraint(75)) //x used to be 4
//                .lineToY(56, new TranslationalVelConstraint(100)); // 25 35

//        TrajectoryActionBuilder MovetoOpenGate = PickUpPos2.endTrajectory().fresh()
//                .strafeToConstantHeading(new Vector2d(17,40), new TranslationalVelConstraint(85))
//                .strafeToConstantHeading(new Vector2d(12, 49), new TranslationalVelConstraint(85));
//        //5,61

//        TrajectoryActionBuilder ShootPos2 = PickUpPos2.endTrajectory().fresh()
//                .lineToY(30, new TranslationalVelConstraint(90))
////                .lineToY(-32, new TranslationalVelConstraint(85.0)) //38
////                .strafeToLinearHeading(new Vector2d(58, -16), Math.toRadians(202), new TranslationalVelConstraint(75.0)) ;//used to be 202 //used to be 215 now its 2
//                .strafeToLinearHeading(new Vector2d(-15, 15), Math.toRadians(137), new TranslationalVelConstraint(90.0)) ;//used to be 202 //used to be 215 now its 2
////        //-10,12,136
//        TrajectoryActionBuilder PickUpPos3 = ShootPos2.endTrajectory().fresh()
////                .splineToLinearHeading(new Pose2d(-23,-59.5, Math.toRadians(270)), Math.toRadians(270));
//                .strafeToLinearHeading(new Vector2d(-6,25), Math.toRadians(90), new TranslationalVelConstraint(85))
//                .strafeToLinearHeading(new Vector2d(-6,50), Math.toRadians(90), new TranslationalVelConstraint(85));
//        //-8,59.5
//        TrajectoryActionBuilder ShootPos3 = PickUpPos3.endTrajectory().fresh()
//                //far
////                .lineToY(-32, new TranslationalVelConstraint(85.0))
////                .strafeToLinearHeading(new Vector2d(58, -18), Math.toRadians(215), new TranslationalVelConstraint(75.0)) //y used to be -16
////                .turnTo(Math.toRadians(201)); //used to be 202
//                //close
//                //angle used to be 215
//                .strafeToLinearHeading(new Vector2d(-7, 12), Math.toRadians(137), new TranslationalVelConstraint(75.0)); //x other option to be -19

        TrajectoryActionBuilder PickUpPos1 = MovetoShoot.endTrajectory().fresh()

                //old shoot 3rd from far
//                .splineToLinearHeading(new Pose2d(25.5, -55, Math.toRadians(270)), Math.toRadians(270)); //x used to be 29.5
//                .splineToLinearHeading(new Pose2d(29, -38, Math.toRadians(270)), Math.toRadians(270)) //x used to be 29.5
//                .lineToY(-55, new TranslationalVelConstraint(85.0));
                //new shoot 3rd from close
                .strafeToLinearHeading(new Vector2d(41, 23), Math.toRadians(90), new TranslationalVelConstraint(85)) //x used to be 29.5 y usedx to be -38
                .strafeToLinearHeading(new Vector2d(41.5, 54.5), Math.toRadians(90), new TranslationalVelConstraint(85));
//                .lineToY(-55, new TranslationalVelConstraint(85.0));
        //43,20:43,60
        TrajectoryActionBuilder ShootPos1 = PickUpPos1.endTrajectory().fresh()
                .strafeToLinearHeading(new Vector2d(54, 13), Math.toRadians(160), new TranslationalVelConstraint(80.0)); //yused to be 200
//                .strafeToLinearHeading(new Vector2d(62, -16), Math.toRadians(215)); // used to be 215
        //58,16
        TrajectoryActionBuilder LoadingZone1 = ShootPos1.endTrajectory().fresh()
                .strafeToLinearHeading(new Vector2d(56, 48), Math.toRadians(50), new TranslationalVelConstraint(80.0)) //yused to be 200
                .strafeToLinearHeading(new Vector2d(68, 50), Math.toRadians(45), new TranslationalVelConstraint(40.0)); //yused to be 200


        TrajectoryActionBuilder ShootPos2 = LoadingZone1.endTrajectory().fresh()
                .strafeToLinearHeading(new Vector2d(54, 13), Math.toRadians(165), new TranslationalVelConstraint(80.0)); //yused to be 200
//                .strafeToLinearHeading(new Vector2d(62, -16), Math.toRadians(215)); // used to be 215

        TrajectoryActionBuilder LoadingZone2 = ShootPos2.endTrajectory().fresh()
                .strafeToLinearHeading(new Vector2d(56, 50), Math.toRadians(50), new TranslationalVelConstraint(80.0)) //yused to be 200
                .strafeToLinearHeading(new Vector2d(68, 54.5), Math.toRadians(45), new TranslationalVelConstraint(40.0)); //yused to be 200

        TrajectoryActionBuilder ShootPos3 = LoadingZone2.endTrajectory().fresh()
                .strafeToLinearHeading(new Vector2d(54, 13), Math.toRadians(175), new TranslationalVelConstraint(80.0)); //yused to be 200
//                .strafeToLinearHeading(new Vector2d(62, -16), Math.toRadians(215)); // used to be 215

        TrajectoryActionBuilder LoadingZone3 = ShootPos3.endTrajectory().fresh()
                .strafeToLinearHeading(new Vector2d(56, 50), Math.toRadians(50), new TranslationalVelConstraint(80.0)) //yused to be 200
                .strafeToLinearHeading(new Vector2d(68, 54.5), Math.toRadians(45), new TranslationalVelConstraint(40.0)); //yused to be 200

        TrajectoryActionBuilder ShootPos4 = LoadingZone3.endTrajectory().fresh()
                .strafeToLinearHeading(new Vector2d(54, 13), Math.toRadians(160), new TranslationalVelConstraint(80.0)); //yused to be 200
//                .strafeToLinearHeading(new Vector2d(62, -16), Math.toRadians(215)); // used to be 215

        TrajectoryActionBuilder End = ShootPos1.endTrajectory().fresh()
                .strafeToLinearHeading(new Vector2d(45, 9), Math.toRadians(90), new TranslationalVelConstraint(100.0));;
        //30,20,90

        waitForStart();

        if (isStopRequested()) return;
//        while (opModeIsActive()) {
        Actions.runBlocking(new SequentialAction(
                        new ParallelAction(
                                flyWheelFar(),
                                MovetoShoot.build()
                        ),
                        aimAction(250),
                        new SleepAction(0.35), //used to be 2.0
                        new ParallelAction(
                                aimAction(1000),
                                shootAll2026()
                        ),
                        new SleepAction(.5),

                        SetFW(farVel),
                        SetHood(farHood),

                        shootAll2026Off(),
                        //new SleepAction(1.0),

                        new ParallelAction(
                                intaketoShoot2026(10000),
                                PickUpPos1.build() //CHANGED
                        ),

                        ShootPos1.build(), //CHANGED

                        intaketoShoot2026Off(),
                        aimAction(500),
                        new ParallelAction(
                                aimAction(1000),
                                shootAll2026()
                        ),
                        new SleepAction(.75),

                        SetFW(farVel),
                        SetHood(farHood),

                        new ParallelAction(
                                intaketoShoot2026(10000),
                                new TimeoutAction(
                                        LoadingZone1.build(),
                                        2.5,                // <-- timeout seconds (tune this)
                                        () -> Stop(true)    // <-- stop drivetrain if we bail early
                                )
                        ),

                        Wiggle(),
                        pushForward(),
                        ShootPos2.build(),

                        intaketoShoot2026Off(),
                        aimAction(500),
                        new ParallelAction(
                                aimAction(1000),
                                new SleepAction(0.25),
                                shootAll2026()
                        ),
                        new SleepAction(.75),

                        SetFW(farVel),
                        SetHood(farHood),

                        new ParallelAction(
                                intaketoShoot2026(10000),
                                new TimeoutAction(
                                        LoadingZone2.build(),
                                        2.5,                // <-- timeout seconds (tune this)
                                        () -> Stop(true)    // <-- stop drivetrain if we bail early
                                )
                        ),

                        Wiggle(),
                        pushForward(),
                        ShootPos3.build(),

                        intaketoShoot2026Off(),
                        aimAction(500),
                        new ParallelAction(
                                aimAction(1000),
                                new SleepAction(0.25),
                                shootAll2026()
                        ),
                        new SleepAction(0.75),
//
//                        SetFW(farVel),
//                        SetHood(farHood),
//
//                        new ParallelAction(
//                                intaketoShoot2026(10000),
//                                LoadingZone3.build()
//                        ),
//                        Wiggle(),
//                        pushForward(),
//                        ShootPos4.build(),
//
//                        intaketoShoot2026Off(),
//                        new ParallelAction(
//                                aimAction(1000),
//                                shootAll2026()
//                        ),
//                        new SleepAction(1.0),

                        End.build()
                )
        );
        PoseStorage.currentPose = drive.localizer.getPose();
    }


    public Action flyWheelFar() {
        return new FlyWheelFar();
    }

    public Action flyWheelOff() {
        return new FlyWheelOff();
    }

    public Action intaketoShoot2026(long timeoutMs) {
        return new IntaketoShoot2026(timeoutMs);
    }

    public Action shootAll2026() {
        return new ShootAll2026();
    }

    public Action shootAll2026Off() {
        return new ShootAll2026Off();
    }

    public Action intaketoShoot2026Off() {
        return new IntaketoShoot2026Off();
    }

    public Action aimAction(long timeoutMs) {return new aimAction(timeoutMs);}

    public Action SetFW(long speed) {
        return new SetFW(speed);
    }
    public Action SetHood(double pos) {
        return new SetHood(pos);
    }

    public Action Wiggle(){ return new Wiggle();}
    public Action pushForward() {return new pushForward();}

    class FlyWheelFar implements Action {
        // checks if the lift motor has been powered on
        private boolean initialized = false;

        // actions are formatted via telemetry packets as below
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                FWL.setVelocity(farVel);
                FWR.setVelocity(farVel);
                RHS.setPosition(farHood); //RHS REVERSED
                LHS.setPosition(1-farHood);
                initialized = true;
                targVel = farVel;
            }
            return false;
        }

    }

    class FlyWheelOff implements Action {
        // checks if the lift motor has been powered on
        private boolean initialized = false;

        // actions are formatted via telemetry packets as below
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                FWL.setPower(0);
                FWR.setPower(0);
                initialized = true;
            }
            return false;
        }

    }

    class IntaketoShoot2026 implements Action {
        private boolean initialized = false;
        private long startTimeMs = 0;

        private final long timeoutMs;
        private static final double STOP_DIST_CM = 12.0;

        public IntaketoShoot2026(long timeoutMs) {
            this.timeoutMs = timeoutMs;
        }

        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            if (!initialized) {
                startTimeMs = System.currentTimeMillis();
                SorterLeft.setPower(1);
                SorterRight.setPower(1);
                Intake.setPower(1);
                Indexer.setPower(1);
                initialized = true;
            }

            long elapsed = System.currentTimeMillis() - startTimeMs;

            packet.put("elapsed_ms", elapsed);
            packet.put("timeout_ms", timeoutMs);
            packet.put("distance_cm", DR.getDistance(DistanceUnit.CM));

            if (DR.getDistance(DistanceUnit.CM) < STOP_DIST_CM || elapsed >= timeoutMs) {
                Indexer.setPower(0);
                loaded = true;
                return false;
            }
            return true;
        }
    }



    class IntaketoShoot2026Off implements Action {
        private boolean initialized = false;
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {

                if (DR.getDistance(DistanceUnit.CM) < 12) { //DO WE WANT TO CHANGE TO MATCH TELEOP???
                    loaded = true;
                }

                SorterLeft.setPower(0); //sorter forward
                SorterRight.setPower(0);
                Intake.setPower(0); //intake forward
                Indexer.setPower(0);
                initialized = true;
            }
            return false;
        }
    }

    class ShootAll2026 implements Action {
        private boolean initialized = false;
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            if (FWL.getVelocity() < Math.abs(targVel-50)) { //used to be 100
                loaded = false;
                return true;
            }
            // powers on motor, if it is not on
            if (!initialized) {
                loaded = false;
                Intake.setPower(1);
                SorterLeft.setPower(1);
                SorterRight.setPower(1);
                Indexer.setPower(1);
                initialized = true;
            }
            return false;
        }
    }

    class ShootAll2026Off implements Action {
        private boolean initialized = false;
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
//                loaded = false;
                Intake.setPower(10);
                SorterLeft.setPower(0);
                SorterRight.setPower(0);
                Indexer.setPower(0);
                initialized = true;
            }
            return false;
        }
    }
    class SetFW implements Action {
        private boolean initialized = false;
        private final long speed;

        public SetFW(long speed) {
            this.speed = speed;
        }

        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            if (!initialized) {
                FWL.setVelocity(speed);
                FWR.setVelocity(speed);
                targVel = speed;
            }
            return false;
        }
    }

    class SetHood implements Action {
        private boolean initialized = false;
        private final double pos;

        public SetHood(double pos) {this.pos = pos; }

        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            if (!initialized) {
                RHS.setPosition(pos); //RHS REVERSED
                LHS.setPosition(1-pos);
            }
            return false;
        }
    }

    class aimAction implements Action {
        // checks if the lift motor has been powered on
        private boolean initialized = false;
        private long startTimeMs = 0;
        private long timeoutMs;

        public aimAction(long timeoutMs) {
            this.timeoutMs = timeoutMs;
        }

        // actions are formatted via telemetry packets as below
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                initialized = true;
                startTimeMs = System.currentTimeMillis();
            }
            setTurn(Aim());
            long elapsed = System.currentTimeMillis() - startTimeMs;
            return (elapsed <= timeoutMs) && Math.abs(tx) > 1;
        }

    }

    class Wiggle implements Action {
        // checks if the lift motor has been powered on
        private boolean initialized = false;

        double turnSpeed = 0.3;

        // actions are formatted via telemetry packets as below
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                setTurn(reverse ? -turnSpeed:turnSpeed);
                reverse = !reverse;
                sleep(300);
            }
            if (loaded) setTurn(0);
            return !loaded;
        }

    }

    class pushForward implements Action {
        private boolean initialized = false;
        double fPwr = 0.6;
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                FL.setPower(fPwr);
                BL.setPower(fPwr);
                FR.setPower(fPwr);
                BR.setPower(fPwr);
                sleep(250);
            }
            return false;
        }
    }

    public double Aim() {
        LLResult llr = ll.getLatestResult();
        double now = getRuntime();
        double dt = now - lastAimTime;
        lastAimTime = now;
        double maxDelta = maxAimDelta * dt;
        double power = 0;

        if(llr!=null&&llr.isValid()) {
            double txOf = llr.getTx() + (txOffset * (red?-1:1));
            double shapedTx = Math.signum(txOf) * Math.pow(Math.abs(txOf), 1.0 / root);

            if (Math.abs(txOf) > aimthresh) {

                double txSign = Math.signum(txOf);
                desiredAimPower = (PowerMult * shapedTx)-(txSign*offset);
                desiredAimPower = Range.clip(desiredAimPower, -maxPower, maxPower);
                if (Math.abs(desiredAimPower)<minAim) desiredAimPower = minAim*txSign;

                aimPower += Range.clip(desiredAimPower - aimPower, -maxDelta, maxDelta);
                power = desiredAimPower;

            } else {
                aimPower = 0;
                power = 0;
            }


            tx = txOf;
        } else power = 0;

        telemetry.addData("LL valid", llr != null && llr.isValid());
        telemetry.addData("tx", llr != null ? llr.getTx()+txOffset : 0);
        telemetry.addData("ta", llr != null ? llr.getTa() : 0);
        telemetry.addData("aimPower", aimPower);
        telemetry.addLine("\n");
        telemetry.addData("LOADED", loaded);


        return power;
    }

    public void Stop(boolean end) {
        if (end) aimPower = 0;
        FL.setPower(0); BL.setPower(0);
        FR.setPower(0); BR.setPower(0);
    }
    private void setTurn(double pwr) {
        FL.setPower(pwr);
        BL.setPower(pwr);
        FR.setPower(-pwr);
        BR.setPower(-pwr);
    }


    // Runs `inner` until it finishes OR time runs out.
// If it times out, it runs `onTimeout` (optional) and ends (returns false).
    class TimeoutAction implements Action {
        private final Action inner;
        private final double timeoutSec;
        private final Runnable onTimeout;

        private boolean initialized = false;
        private double startSec = 0;

        TimeoutAction(Action inner, double timeoutSec, Runnable onTimeout) {
            this.inner = inner;
            this.timeoutSec = timeoutSec;
            this.onTimeout = onTimeout;
        }

        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            if (!initialized) {
                startSec = System.nanoTime() * 1e-9;
                initialized = true;
            }

            double elapsed = (System.nanoTime() * 1e-9) - startSec;
            packet.put("timeout_elapsed_s", elapsed);
            packet.put("timeout_limit_s", timeoutSec);

            if (elapsed >= timeoutSec) {
                if (onTimeout != null) onTimeout.run();
                return false; // end the action => SequentialAction moves on
            }

            return inner.run(packet); // keep running trajectory until it finishes
        }
    }


}