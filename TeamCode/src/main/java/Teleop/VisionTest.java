//package Teleop;
//
//import android.util.Size;
//
//import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.IMU;
//
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
//import org.firstinspires.ftc.vision.VisionPortal;
//import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
//import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
//import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
////comment
//
//@TeleOp(name = "VisionTest")
//public class VisionTest extends LinearOpMode {
//
//    private IMU imu;
//    private DcMotor FR;
//    private DcMotor FL;
//    private DcMotor BR;
//    private DcMotor BL;
//    double throttle;
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//
//        imu = hardwareMap.get(IMU.class, "imu");
//        FR = hardwareMap.get(DcMotor.class, "FR");
//        FL = hardwareMap.get(DcMotor.class, "FL");
//        BR = hardwareMap.get(DcMotor.class, "BR");
//        BL = hardwareMap.get(DcMotor.class, "BL");
//
//        //motor initialization
//        FL.setDirection(DcMotor.Direction.REVERSE);
//        BL.setDirection(DcMotor.Direction.REVERSE);
//
//        FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//
//        FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER); //change to run with encoder!!!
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
//        AprilTagProcessor tagProcessor = new AprilTagProcessor.Builder()
//                .setDrawAxes(true)
//                .setDrawTagID(true)
//                .setDrawCubeProjection(true)
//                .setDrawTagOutline(true)
//                .setOutputUnits(DistanceUnit.CM, AngleUnit.DEGREES)
//                .build();
//
//        VisionPortal visionPortal = new VisionPortal.Builder()
//                .addProcessor(tagProcessor)
//                .setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"))
//                .setCameraResolution(new Size(640, 480))
//                .build();
//
//        waitForStart();
//
//        while (!isStopRequested() && opModeIsActive()) {
//
//        if (tagProcessor.getDetections().size() > 0) {
//                AprilTagDetection tag = tagProcessor.getDetections().get(0);
//
//                if (tag.id == 21) {
//                    telemetry.addData ("Pattern", "GPP");
//                } else if (tag.id == 22) {
//                    telemetry.addData ("Pattern", "PGP");
//                } else if (tag.id == 23) {
//                    telemetry.addData ("Pattern", "PPG");
//                } else {
//                    telemetry.addData ("Pattern", "none");
//                }
//
//            if (tag.id == 24 && tag.ftcPose.yaw > -6.5 && gamepad1.b) {
//            //move to face it
//                FL.setPower(-0.3); //used to be -0.5, 0.3, 1
//                BL.setPower(-0.3);
//                FR.setPower(0.3);
//                BR.setPower(0.3);
//            } else if (tag.id == 24 && tag.ftcPose.yaw < -7.5 && gamepad1.b) {
//                FL.setPower(0.3);
//                BL.setPower(0.3);
//                FR.setPower(-0.3);
//                BR.setPower(-0.3);
//            } else if (tag.id == 24 && tag.ftcPose.yaw < -6.5 && tag.ftcPose.yaw > -7.5 && gamepad1.b){
//                return;
//            }
//
//            double kp_turn = 0.03;
//            double Desired_TX = 0;
//            double TX_Tolerrance = 1;
//
//            while (opModeIsActive() && (tag.id == 24 || Math.abs(tag.ftcPose.bearing) > TX_Tolerrance)) {
//
//            }
//
//                telemetry.addData("x", tag.ftcPose.x);
//                telemetry.addData("y", tag.ftcPose.y);
//                telemetry.addData("z", tag.ftcPose.z);
//                telemetry.addData("roll", tag.ftcPose.roll);
//                telemetry.addData("pitch", tag.ftcPose.pitch);
//                telemetry.addData("yaw", tag.ftcPose.yaw);
//                telemetry.addData("ID", tag.id);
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
//            FL.setPower(powerFL);
//            BL.setPower(powerBL);
//            FR.setPower(powerFR);
//            BR.setPower(powerBR);
//
//            telemetry.addData("botHeading", botHeading);
//            telemetry.update();
//        }
//    }
//}
//
