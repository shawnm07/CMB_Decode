//package Teleop;
//
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//
//@TeleOp(name="motorTest", group="Test")
//public class MotorTest extends LinearOpMode {
//
//    @Override
//    public void runOpMode() {
//
//        DcMotor motor = hardwareMap.get(DcMotor.class, "FR");
//
//        motor.setDirection(DcMotorSimple.Direction.FORWARD);
//        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//
//        telemetry.addLine("Initialized. Press Play.");
//        telemetry.update();
//
//        waitForStart();
//        if (isStopRequested()) return;
//
//        telemetry.addLine("Running: motor power = 1.0");
//        telemetry.update();
//
//        // Spin at full power until Stop is pressed
//        while (opModeIsActive()) {
//            motor.setPower(1.0);
//            idle(); // yields to SDK; keeps loop responsive
//        }
//
//        // Safety stop
//        motor.setPower(0.0);
//    }
//}
