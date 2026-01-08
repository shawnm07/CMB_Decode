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
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@Config
@Autonomous(name = "AutoBlueFar2026", group = "Autonomous")
public class AutoBlueFar2026 extends LinearOpMode {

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
    private Rev2mDistanceSensor DL;
    private Rev2mDistanceSensor DR;

    private Servo RHS; //RightHoodServo

    private Servo LHS; //LeftHoodServo
    private DcMotor Indexer;

    double throttle;
    double fwpInc = 0.6;
    double hoodPos = 0.4;
    double fwp = 0;
    boolean FlyWheelOn = true;
    boolean fwOn = true;
    boolean incupDeb = false;
    boolean incdownDeb = false;
    boolean hoodIncUp = false;
    boolean hoodIncDown = false;
    boolean indexerDeb = false;

    boolean loaded = true; //used to be false

    long lastPressTime = 0;
    long debounceDelay = 200; // milliseconds, adjust as needed

    public double getDistanceLeft() {
        return DL.getDistance(DistanceUnit.CM);
    }

    public double getDistanceRight() {
        return DR.getDistance(DistanceUnit.CM);
    }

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
        DL = hardwareMap.get(Rev2mDistanceSensor.class, "DL");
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

        FWL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FWL.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        FWL.setDirection(DcMotorEx.Direction.REVERSE);

        FWR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FWR.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        FWR.setDirection(DcMotorEx.Direction.REVERSE);

        Intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Intake.setDirection(DcMotor.Direction.REVERSE);

        SorterLeft.setDirection(CRServo.Direction.REVERSE);

        Indexer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        Indexer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        Indexer.setDirection(DcMotor.Direction.REVERSE);

        Pose2d initialPose = new Pose2d(62, -16, Math.toRadians(180)); //y used to be 64 new Pose2d(10, -53, Math.toRadians(90)
        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);

        TrajectoryActionBuilder MovetoShoot = drive.actionBuilder(initialPose)
                .turnTo(Math.toRadians(215));

        TrajectoryActionBuilder PickUpPos1 = drive.actionBuilder(initialPose)
                .splineToLinearHeading(new Pose2d(32, -55, Math.toRadians(270)), Math.toRadians(270));
//                .strafeToLinearHeading(new Vector2d(42, -22), Math.toRadians(90)) // X for both used to be 32
//                .strafeToConstantHeading(new Vector2d(42, -65)); // Y used to be -55

        TrajectoryActionBuilder ShootPos1 = drive.actionBuilder(initialPose)
                .strafeToLinearHeading(new Vector2d(62, -16), Math.toRadians(200));

//                .strafeToLinearHeading(new Vector2d(62, -16), Math.toRadians(215)); // used to be 215

        TrajectoryActionBuilder PickUpPos2 = drive.actionBuilder(initialPose)
                .turnTo(Math.toRadians(200))
                .splineToLinearHeading(new Pose2d(7,-55, Math.toRadians(270)), Math.toRadians(270));

        TrajectoryActionBuilder ShootPos2 = drive.actionBuilder(initialPose)
                .strafeToLinearHeading(new Vector2d(62, -16), Math.toRadians(200));

        TrajectoryActionBuilder PickUpPos3 = drive.actionBuilder(initialPose)
                .turnTo(Math.toRadians(199))
                .splineToLinearHeading(new Pose2d(-15,-55, Math.toRadians(270)), Math.toRadians(270));

        TrajectoryActionBuilder ShootPos3 = drive.actionBuilder(initialPose)
                .strafeToLinearHeading(new Vector2d(62, -16), Math.toRadians(200));

        waitForStart();

        if (isStopRequested()) return;
//        while (opModeIsActive()) {
        Actions.runBlocking(new SequentialAction(
                            MovetoShoot.build(),
                            PickUpPos1.build(),
                            ShootPos1.build()
//                            PickUpPos2.build(),
//                            ShootPos2.build(),
//                            PickUpPos3.build(),
//                            ShootPos3.build()

//                            new ParallelAction(
//                                    MovetoShoot.build(),
//                                    flyWheelFar()
//                            ),
//                        new SleepAction(2.0),
//                        shootAll2026(),
//                        new SleepAction(3.0)

//                            indexer(),
//                            intaketoShoot(),
//                            indexer(),
//                            wait2k(), //add wait here?
//                            indexer(),
//                            intaketoShoot(),
//                            indexer(),
//                            wait2k(),
//                            indexer(),
//                            intaketoShoot(),
//                            new ParallelAction(
//                            flyWheelOff(),
//                            PickUpPos.build(),
//                                intakeThreetoShoot(),
//                                indexer()
//                            )
                    )
            );
            return;
        }

    public Action flyWheelFar() {
        return new FlyWheelFar();
    }

    public Action flyWheelOff() {
        return new FlyWheelOff();
    }

    public Action intaketoShoot2026() {
        return new IntaketoShoot2026();
    }
    public Action shootAll2026() {
        return new ShootAll2026();
    }

    class FlyWheelFar implements Action {
        // checks if the lift motor has been powered on
        private boolean initialized = false;

        // actions are formatted via telemetry packets as below
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                FWL.setPower(0.7); //used to be 0.8 //should this be set to FWP?
                FWR.setPower(0.7);
                initialized = true;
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
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                    SorterLeft.setPower(1); //sorter forward
                    SorterRight.setPower(1);
                    Intake.setPower(1); //intake forward
                    if (!loaded) {
                        Indexer.setPower(1);
                    } else Indexer.setPower(0);
                initialized = true;
            }
            return false;
        }
    }

    class ShootAll2026 implements Action {
        private boolean initialized = false;
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                    loaded = false;
                    //Intake.setPower(1);
                    SorterLeft.setPower(1);
                    SorterRight.setPower(1);
                    Indexer.setPower(1);
                initialized = true;
            }
            return false;
        }
    }


}