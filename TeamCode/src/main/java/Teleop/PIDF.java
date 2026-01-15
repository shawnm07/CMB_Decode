//package Teleop;
//
//import com.qualcomm.hardware.limelightvision.LLResult;
//import com.qualcomm.hardware.limelightvision.Limelight3A;
//import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
//import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.CRServo;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.IMU;
//import com.qualcomm.robotcore.hardware.PIDFCoefficients;
//import com.qualcomm.robotcore.hardware.Servo;
//import com.qualcomm.robotcore.util.Range;
//
//@TeleOp
//public class PIDF extends OpMode {
//
//    public DcMotorEx fwr;
//    public DcMotorEx fwl;
//    private Limelight3A ll;
//
//    public double farVel = 1540;
//    public double closeVel = 1230;
//    public double targVel = farVel;
//    public double p = 100;
//    public double i = 0;
//    public double d = 0;
//    public double f = 13.5;
//
//    double[] steps = {0.0001, 0.001, 0.01, .1, 1.0, 10.0};
//
//    int index = 2;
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
//    double hoodPos = 0.4;
//    double fwp = 0;
//
//    boolean ButtonNumber;
//
//    boolean FlyWheelOn = true;
//
//    boolean fwOn = false;
//    boolean incupDeb = false;
//    boolean incdownDeb = false;
//    boolean hoodIncUp = false;
//    boolean hoodIncDown = false;
//    boolean indexerDeb = false;
//
//    boolean loaded = false;
//
//    //------------AIM----------
//    double aimthresh = 1;
//    double maxPower = 1;
//    double offset = 0.14;
//    double PowerMult = 0.04;
//    public double aimPower = 0;
//    public double maxAimDelta = 0.05;
//    public double desiredAimPower = 0;
//    public boolean threshOffsetToggle = false;
//    public int var = 0;
//    public double varVal = 0;
//    double txOffset = 0;
//    double lastAimTime = 0;
//
//    boolean close = false;
//    double tx;
//    double ta;
//
//    @Override
//    public void init() {
//
//        lastAimTime = getRuntime();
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
//        //ll
//        ll = hardwareMap.get(Limelight3A.class, "limelight");
//        ll.pipelineSwitch(0);
//        ll.start();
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
//        Intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        Intake.setDirection(DcMotor.Direction.REVERSE);
//
//        SorterLeft.setDirection(CRServo.Direction.REVERSE);
//
//        Indexer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        Indexer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//        telemetry.addData("Status", "Initialized");
//        telemetry.update();
//        fwr = hardwareMap.get(DcMotorEx.class, "FlyWheelRight");
//        fwl = hardwareMap.get(DcMotorEx.class, "FlyWheelLeft");
//        fwr.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
//        fwl.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
//        fwr.setDirection(DcMotorEx.Direction.REVERSE);
//        PIDFCoefficients pidfCof = new PIDFCoefficients(p, 0, 0, f);
//        fwr.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCof);
//        fwl.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCof);
//
//
//
//    }
//
//    @Override
//    public void loop() {
//        LLResult llr = ll.getLatestResult();
//        if (llr != null && llr.isValid()) {
//            tx = llr.getTx();
//            ta = llr.getTa();
//            close = ta > 0.8;
//        }
//
////        if (close) {
////            targVel = closeVel- (ta/0.95);
////            hoodPos = 0.22;
////        } else {
////            targVel = farVel;
////        }
//
//        if (gamepad1.xWasPressed()){
//            fwOn = !fwOn;
//        }
//        if (gamepad1.yWasPressed()){
//            var = (var +1)%7;
//        }
//        if (gamepad1.rightBumperWasPressed()) {
//            targVel += steps[index];
//        }
//        if (gamepad1.leftBumperWasPressed()) {
//            targVel -= steps[index];
//        }
//        if (gamepad1.bWasPressed()){
//            index = (index + 1) % steps.length;
//        }
//        if (gamepad1.dpadLeftWasPressed()) {
//            switch (var) {
//                case 0: PowerMult -= steps[index]; break;
//                case 1: offset -= steps[index]; break;
//                case 2: aimthresh -= steps[index]; break;
//                case 3: maxAimDelta -= steps[index]; break;
//                case 4: txOffset -= steps[index]; break;
//                case 5: p -= steps[index]; break;
//                case 6: f -= steps[index]; break;
//            }
//        }
//        if (gamepad1.dpadRightWasPressed()) {
//            switch (var) {
//                case 0: PowerMult += steps[index]; break;
//                case 1: offset += steps[index]; break;
//                case 2: aimthresh += steps[index]; break;
//                case 3: maxAimDelta += steps[index]; break;
//                case 4: txOffset += steps[index]; break;
//                case 5: p += steps[index]; break;
//                case 6: f += steps[index]; break;
//            }
//        }
//        if (gamepad1.dpadUpWasPressed()) {
//            hoodPos += steps[index];
//            if (hoodPos > .8) hoodPos = .8;
//        }
//        if (gamepad1.dpadDownWasPressed()) {
//            hoodPos -= steps[index];
//            if (hoodPos < 0) hoodPos = 0;
//        }
//
//        if (var == 5 || var == 6) {
//            PIDFCoefficients pidfCof = new PIDFCoefficients(p, 0, 0, f);
//            fwr.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCof);
//            fwl.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCof);
//        }
//
//        fwl.setVelocity(fwOn ? targVel : 0);
//        fwr.setVelocity(fwOn ? targVel : 0);
//
//        double curVelL = fwl.getVelocity();
//        double curVelR = fwr.getVelocity();
//        double error = ((curVelL + curVelR) / 2) - targVel;
//
//        //------------AIM----------
//        if (gamepad1.a) {
//            Aim();
//        } else { //REMOVE WHEN IMPLEMENTED!!!
//            Stop(true);
//        }
//
//        //ALL SHOOT
//        if (gamepad1.right_trigger > 0) {
//            //loaded = false;
//            Intake.setPower(1);
//            SorterLeft.setPower(1);
//            SorterRight.setPower(1);
//            Indexer.setPower(1);
//        } else {
//            Intake.setPower(0);
//            SorterLeft.setPower(0);
//            SorterRight.setPower(0);
//            Indexer.setPower(0);
//        }
//
//        RHS.setPosition(hoodPos); //RHS REVERSED
//        LHS.setPosition(1-hoodPos);
//
//        telemetry.addData("targVel", targVel);
//        telemetry.addData("Hood Pos", hoodPos);
//        telemetry.addData("fwr Current", "%.2f", fwr.getVelocity());
//        telemetry.addData("fwl Current", "%.2f", fwl.getVelocity());
//        telemetry.addData("error", "%.2f", error);
//
//        telemetry.addData("\np","%.4f", p);
//        telemetry.addData("f","%.4f", f);
//        telemetry.addData("PowerMult 0", PowerMult);
//        telemetry.addData("offset 1", offset);
//        telemetry.addData("aimthresh 2", aimthresh);
//        telemetry.addData("maxAimDelta 3", maxAimDelta);
//        telemetry.addData("variable", var);
//        telemetry.addData("Step Size", steps[index]);
//
//
//        telemetry.update();
//
//    }
//
//    public void Aim() {
//        LLResult llr = ll.getLatestResult();
//        double now = getRuntime();
//        double dt = now - lastAimTime;
//        lastAimTime = now;
//        double maxDelta = maxAimDelta * dt;
//
//        if(llr!=null&&llr.isValid()) {
//            double tx = llr.getTx() + txOffset;
//            if (Math.abs(tx) > aimthresh) {
//
//                double txSign = Math.signum(tx);
//                desiredAimPower = maxPower * (tx*PowerMult)-(txSign*offset);
//                desiredAimPower = Range.clip(desiredAimPower, -maxPower, maxPower);
//
//                aimPower += Range.clip(desiredAimPower - aimPower, -maxDelta, maxDelta);
//                setTurn(desiredAimPower);
//
//            } else Stop(true);
//
//
//
//        } else Stop(false);
//
//        telemetry.addData("LL valid", llr != null && llr.isValid());
//        telemetry.addData("tx", llr != null ? llr.getTx()+txOffset : 0);
//        telemetry.addData("ta", llr != null ? llr.getTa() : 0);
//        telemetry.addData("aimPower", aimPower);
//        telemetry.addLine("\n");
//    }
//
//    public void Stop(boolean end) {
//        if (end) aimPower = 0;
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
//
