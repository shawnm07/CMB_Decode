package Teleop;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.CRServo;


import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;

@TeleOp
public class DecodeTeleop extends LinearOpMode {

        private IMU imu;
        private DcMotor FR;
        private DcMotor FL;
        private DcMotor BR;
        private DcMotor BL;
        private DcMotorEx FlyWheel;
        private DcMotor Intake;
        private CRServo SorterLeft;
        private CRServo SorterRight;
        private Limelight3A ll;

        double throttle;
        double aimthresh = 0.5;
        Orientation angles;

        @Override
        public void runOpMode() {

            ll.start();

            imu = hardwareMap.get(IMU.class, "imu");
            FR = hardwareMap.get(DcMotor.class, "FR");
            FL = hardwareMap.get(DcMotor.class, "FL");
            BR = hardwareMap.get(DcMotor.class, "BR");
            BL = hardwareMap.get(DcMotor.class, "BL");
            FlyWheel = hardwareMap.get(DcMotorEx.class, "FlyWheel");
            Intake = hardwareMap.get(DcMotor.class, "Intake");
            SorterLeft = hardwareMap.get(CRServo.class, "SorterLeft");
            SorterRight = hardwareMap.get(CRServo.class, "SorterRight");

            //ll
            ll = hardwareMap.get(Limelight3A.class, "limelight");
            ll.pipelineSwitch(0);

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
            FlyWheel.setDirection(DcMotorEx.Direction.REVERSE);

            Intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            Intake.setDirection(DcMotor.Direction.REVERSE);

            //SorterLeft.setDirection(CRServo.Direction.REVERSE);
            SorterRight.setDirection(CRServo.Direction.REVERSE);

            telemetry.addData("Status", "Initialized");
            telemetry.update();

            // Wait for the game to start (driver presses PLAY)
            waitForStart();
            // run until the end of the match (driver presses STOP)

            while (opModeIsActive()) {


                telemetry.addData("Status", "Running");

                LLResult llr = ll.getLatestResult();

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

                double speedRPM = FlyWheel.getVelocity() / FlyWheel.getMotorType().getTicksPerRev() * 60;

                FL.setPower(powerFL);
                BL.setPower(powerBL);
                FR.setPower(powerFR);
                BR.setPower(powerBR);

                //FLYWHEEL
                if (gamepad2.x) {
                    FlyWheel.setPower(1); // far zone best
                }
                else if (gamepad2.a) {
                    FlyWheel.setPower(0.57); // close zone corner best
                } else if (gamepad2.b) {
                        FlyWheel.setPower(0.45); // doesn't work
                } else {
                    FlyWheel.setPower(0);
                }

                //INTAKE
                if (gamepad2.dpad_up) {
                    Intake.setPower(0.8); //intake on
                } else if (gamepad2.dpad_left) {
                    Intake.setPower(0.5);
                } else if (gamepad2.dpad_down) {
                        Intake.setPower(0.3); //intake on
                } else {
                    Intake.setPower(0); //intake off
                }

                //SORTER
                if (gamepad2.left_bumper) {
                    SorterLeft.setPower(1); //sorter in
                    SorterRight.setPower(1);
                } else if (gamepad2.right_bumper) {
                    SorterLeft.setPower(-1); //sorter reverse
                    SorterRight.setPower(-1);
                } else {
                    SorterLeft.setPower(0); //sorter 0ff
                    SorterRight.setPower(0);
                }

                if (gamepad1.b) {
                    if(llr!=null&&llr.isValid()){
                        if (Math.abs(llr.getTx())==llr.getTx()){
                            while (llr.getTx() > aimthresh) {
                                FL.setPower(-0.3); //used to be -0.5, 0.3, 1
                                BL.setPower(-0.3);
                                FR.setPower(0.3);
                                BR.setPower(0.3);
                            }
                        } else {
                            while (llr.getTx() < aimthresh) {
                                FL.setPower(0.3); //used to be -0.5, 0.3, 1
                                BL.setPower(0.3);
                                FR.setPower(-0.3);
                                BR.setPower(-0.3);
                            }
                        }
                        FL.setPower(0); //used to be -0.5, 0.3, 1
                        BL.setPower(0);
                        FR.setPower(0);
                        BR.setPower(0);
                    }
                }

//                if (gamepad1.dpad_left) {
//                    Servo1.setPosition(1);
//                } else if (gamepad1.dpad_right) {
//                    Servo1.setPosition(0);
//                }

                telemetry.addData("botHeading", botHeading);
                telemetry.addData("throttle", throttle);
                telemetry.addData("speedRPM", speedRPM);
                telemetry.addData("FL pose", FL.getCurrentPosition());
                telemetry.addData("FR pose", FR.getCurrentPosition());
                telemetry.addData("BR pose", BR.getCurrentPosition());
                telemetry.addData("BL pose", BL.getCurrentPosition());
                telemetry.update();
            }
        }
    }
