package Teleop;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;


import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;

@TeleOp
public class ShootTest extends LinearOpMode {

        private IMU imu;
        private DcMotor FR;
        private DcMotor FL;
        private DcMotor BR;
        private DcMotor BL;
        private DcMotor FlyWheel;
        private Servo Servo1;

        double throttle;
        Orientation angles;

        @Override
        public void runOpMode() {

            boolean Last_Value_of_1Y;
            boolean Last_Value_of_2Y;

            double tolerance = 1e-6;

            imu = hardwareMap.get(IMU.class, "imu");
            FR = hardwareMap.get(DcMotor.class, "FR");
            FL = hardwareMap.get(DcMotor.class, "FL");
            BR = hardwareMap.get(DcMotor.class, "BR");
            BL = hardwareMap.get(DcMotor.class, "BL");
            FlyWheel = hardwareMap.get(DcMotor.class, "FlyWheel");
//            Servo1 = hardwareMap.get(Servo.class, "Servo1");

            //motor initialization
            //Drivetrain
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
                    RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                    RevHubOrientationOnRobot.UsbFacingDirection.UP));
            imu.initialize(parameters);

            FlyWheel.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            FlyWheel.setDirection(DcMotor.Direction.REVERSE);

//            Servo1.setPosition(0);

            telemetry.addData("Status", "Initialized");
            telemetry.update();

            // Wait for the game to start (driver presses PLAY)
            waitForStart();
            // run until the end of the match (driver presses STOP)

            while (opModeIsActive()) {

                telemetry.addData("Status", "Running");

                throttle = 0.35;

                if (gamepad1.left_bumper) {
                    throttle = 0.35;
                }
                if (gamepad1.right_bumper) {
                    throttle = 1;
                }

                double y = -gamepad1.left_stick_y;
                double x = gamepad1.left_stick_x * 1.1;
                double rx = gamepad1.right_stick_x;

                if (gamepad1.x) {
                    imu.resetYaw();
                }

                double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);

                // Rotate the movement direction counter to the bot's rotation
                double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
                double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

                double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
                double powerFL = ((rotY + rotX + rx) / denominator) * throttle;
                double powerBL = ((rotY - rotX + rx) / denominator) * throttle;
                double powerFR = ((rotY - rotX - rx) / denominator) * throttle;
                double powerBR = ((rotY + rotX - rx) / denominator) * throttle;

                FL.setPower(powerFL);
                BL.setPower(powerBL);
                FR.setPower(powerFR);
                BR.setPower(powerBR);

                if (gamepad1.b) {
                    FlyWheel.setPower(1); // far zone best
                }
                else if (gamepad1.a) {
                    FlyWheel.setPower(0.57); // close zone corner best
                } else if (gamepad1.x) {
                        FlyWheel.setPower(0.45); // doesn't work
                } else {
                    FlyWheel.setPower(0);
                }
//
//                if (gamepad1.dpad_left) {
//                    Servo1.setPosition(1);
//                } else if (gamepad1.dpad_right) {
//                    Servo1.setPosition(0);
//                }

                telemetry.addData("botHeading", botHeading);
                telemetry.addData("throttle", throttle);
                telemetry.addData("Left Encoder", FL.getCurrentPosition());
                telemetry.addData("Right Encoder", FR.getCurrentPosition());
                telemetry.addData("BR FAKE Middle Encoder", BR.getCurrentPosition());
                telemetry.addData("BL REAL Middle Encoder", BL.getCurrentPosition());
                telemetry.update();
            }
        }
    }
