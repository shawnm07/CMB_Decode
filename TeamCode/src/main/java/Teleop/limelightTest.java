//package Teleop;
//
//import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
//
//import com.qualcomm.hardware.limelightvision.LLResult;
//import com.qualcomm.hardware.limelightvision.Limelight3A;
//import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//import com.qualcomm.robotcore.hardware.IMU;
//
//import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
//
//@TeleOp(name="motorTest", group="Test")
//public class limelightTest extends OpMode {
//
//    //private IMU imu;
//    private Limelight3A ll;
//
//    @Override
//    public void init() {
//        ll = hardwareMap.get(Limelight3A.class, "limelight");
//        ll.pipelineSwitch(0);
//        //imu = hardwareMap.get(IMU.class, "imu");
//
//        //IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
//        //        RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
//        //        RevHubOrientationOnRobot.UsbFacingDirection.UP));
//        //imu.initialize(parameters);
//
//    }
//
//    @Override
//    public void start() {
//        ll.start();
//    }
//
//    @Override
//    public void loop() {
//        //YawPitchRollAngles ort = imu.getRobotYawPitchRollAngles();
//        //ll.updateRobotOrientation(ort.getYaw());
//        LLResult llr = ll.getLatestResult();
//
//        if ((llr != null)&&( llr.isValid())){
//            telemetry.addData("tx", llr.getTx());
//            telemetry.addData("ty", llr.getTy());
//            telemetry.addData("ty", llr.getBotpose());
//        }
//
//    }
//}
