package org.firstinspires.ftc.teamcode;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.Vector2d;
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

    boolean loaded = false;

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
        Indexer.setDirection(DcMotor.Direction.REVERSE);

        Pose2d initialPose = new Pose2d(62, -16, Math.toRadians(180)); //y used to be 64 new Pose2d(10, -53, Math.toRadians(90)
        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);

        TrajectoryActionBuilder MovetoShoot = drive.actionBuilder(initialPose)
                .turnTo(Math.toRadians(215));

        TrajectoryActionBuilder PickUpPos = drive.actionBuilder(initialPose)
                .strafeToLinearHeading(new Vector2d(42, -22), Math.toRadians(90)) // X for both used to be 32
                .strafeToConstantHeading(new Vector2d(42, -65)); // Y used to be -55

        TrajectoryActionBuilder ShootPos = drive.actionBuilder(initialPose)
                .strafeToLinearHeading(new Vector2d(62, -16), Math.toRadians(215)); // used to be 215

        waitForStart();

        if (isStopRequested()) return;
//        while (opModeIsActive()) {
        Actions.runBlocking(new SequentialAction(
                            new ParallelAction(
                                    MovetoShoot.build(),
                                    shootFar()
                            ),
                            wait2k(),
                            indexer(),
                            intaketoShoot(),
                            indexer(),
                            wait2k(), //add wait here?
                            indexer(),
                            intaketoShoot(),
                            indexer(),
                            wait2k(),
                            indexer(),
                            intaketoShoot(),
                            new ParallelAction(
                            flyWheelOff(),
                            PickUpPos.build(),
//                                new SequentialAction(
                                intakeThreetoShoot(),
                                indexer()
//                                )
                            )
//                            ShootPos.build()
//                        wait2k()
                    )
            );
//            return;
        }
//    }

    public Action shootFar() {
        return new ShootFar();
    }

    public Action flyWheelOff() {
        return new FlyWheelOff();
    }

    public Action indexer() {
        return new Indexer();
    }

    public Action wait2k() {
        return new Wait2k();
    }
    public Action wait3k() {
        return new Wait3k();
    }
    public Action intaketoShoot() {
        return new IntaketoShoot();
    }
    public Action intakeThreetoShoot() {
        return new IntakeThreetoShoot();
    }
    public Action intakeThreetoShootOff() {
        return new IntakeThreetoShootOff();
    }

    class ShootFar implements Action {
        // checks if the lift motor has been powered on
        private boolean initialized = false;

        // actions are formatted via telemetry packets as below
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                FWL.setPower(0.7); //used to be 0.8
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
    class Indexer implements Action {
        // checks if the lift motor has been powered on
        private boolean initialized = false;

        // actions are formatted via telemetry packets as below
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                Indexer.setPower(1);
                sleep(250);
                Indexer.setPower(0);
                initialized = true;
            }
            return false;

        }
    }
    class Wait2k implements Action {
        // checks if the lift motor has been powered on
        private boolean initialized = false;

        // actions are formatted via telemetry packets as below
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                sleep(2000);
                initialized = true;
            }
            return false;
        }
    }

    class Wait3k implements Action {
        // checks if the lift motor has been powered on
        private boolean initialized = false;

        // actions are formatted via telemetry packets as below
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                sleep(3000);
                initialized = true;
            }
            return false;
        }
    }

    class IntaketoShoot implements Action {
        private boolean initialized = false;
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                Intake.setPower(1); //intake forward
                SorterLeft.setPower(1); //sorter forward
                SorterRight.setPower(1);
                sleep(250); //250
                Intake.setPower(0);
                SorterLeft.setPower(0);
                SorterRight.setPower(0);
                initialized = true;
            }
            return false;
        }
    }

    class IntakeThreetoShoot implements Action {
        private boolean initialized = false;
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                Intake.setPower(1); //intake forward
                SorterLeft.setPower(1); //sorter forward
                SorterRight.setPower(1);
                initialized = true;
            }
            return false;
        }
    }

    class IntakeThreetoShootOff implements Action {
        private boolean initialized = false;
        @Override
        public boolean run(@NonNull TelemetryPacket packet) {
            // powers on motor, if it is not on
            if (!initialized) {
                Intake.setPower(0); //intake forward
                SorterLeft.setPower(0); //sorter forward
                SorterRight.setPower(0);
                initialized = true;
            }
            return false;
        }
    }

}