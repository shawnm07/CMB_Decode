package Teleop;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;


import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@TeleOp
public class Blue_TournV2 extends LinearOpMode {

    boolean red = false;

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
    double turnThrottle;
    double fwpInc = 0.6;
    double farHood =0.445;
    double hoodPos = farHood;
    double fwp = 0;

    boolean ButtonNumber;

    boolean fwOn = true;
    boolean incupDeb = false;
    boolean incdownDeb = false;
    boolean hoodIncUp = false;
    boolean hoodIncDown = false;
    public double p = 100;
    public double i = 0;
    public double d = 0;
    public double f = 13.5;

    boolean loaded = false;

    //------------SHOOTING---------
    public double farVel = 1480;
    public double closeVel = 1230;
    public double targVel = farVel;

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
    double txOffset = 0;
    double lastAimTime = 0;
    double movePower;
    double minAim = 0.08;
//    double compensation = 0;
//    double compM = 0.050;
//    double compB = 0.1;
//    double dtx = 0;
    double tx;
    double lastTx;
    double txCurrent;
    double ta;
    boolean close = false;

    LLResult LLR;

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

        ll = hardwareMap.get(Limelight3A.class, "limelight");
        ll.pipelineSwitch(red ? 1 : 0);
        ll.start();

        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.UP));
        imu.initialize(parameters);

        FWR = hardwareMap.get(DcMotorEx.class, "FlyWheelRight");
        FWL = hardwareMap.get(DcMotorEx.class, "FlyWheelLeft");
        FWR.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        FWL.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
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

        ButtonNumber = true;

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        // Wait for the game to start (driver presses PLAY)
        waitForStart();
        // run until the end of the match (driver presses STOP)

        while (opModeIsActive()) {

            telemetry.addData("Status", "Running");

            try {
                LLR = ll.getLatestResult();
                if (LLR != null && LLR.isValid()) {
                    tx = LLR.getTx();
                    ta = LLR.getTa();
                    close = ta > 0.5;
                }

                if (close) {
                    txOffset = 0;
                    targVel = -99.17*ta + 1334;
                    hoodPos = -0.033*ta + 0.25;
                } else {
                    txOffset = -((11.666*ta) - 5.833);
                    targVel = -833.33*ta + 1803;
                    hoodPos = farHood;
                }
            } catch (Exception e) {
                telemetry.addData("Error", e.getMessage());
                telemetry.update();
            }


            throttle = 0.35;

            if (gamepad1.left_bumper) {
                throttle = 0.35;
            }
            if (gamepad1.right_bumper) {
                throttle = 0.9; //used to be 1
            }

            if (gamepad1.x) {
                imu.resetYaw();
            }


            boolean aimMode = (gamepad1.a || gamepad2.a || gamepad2.right_trigger > 0);

            double y = -gamepad1.left_stick_y;
            double x =  gamepad1.left_stick_x * 1.1;

            double rxManual = gamepad1.right_stick_x;
            double rx = aimMode ? Aim() : rxManual;


            double transScale = throttle;                 //scale translation
            double turnScale  = aimMode ? 1.0 : throttle; //dont scale rx

            double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
            double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
            double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

            double rotX_s = rotX * transScale;
            double rotY_s = rotY * transScale;
            double rx_s   = rx   * turnScale;

            double denominator = Math.max(Math.abs(rotY_s) + Math.abs(rotX_s) + Math.abs(rx_s), 1.0);

            double powerFL = (rotY_s + rotX_s + rx_s) / denominator;
            double powerBL = (rotY_s - rotX_s + rx_s) / denominator;
            double powerFR = (rotY_s - rotX_s - rx_s) / denominator;
            double powerBR = (rotY_s + rotX_s - rx_s) / denominator;

            FL.setPower(powerFL);
            BL.setPower(powerBL);
            FR.setPower(powerFR);
            BR.setPower(powerBR);


            double speedRPM = FWL.getVelocity() / FWL.getMotorType().getTicksPerRev() * 60;

            FL.setPower(powerFL);
            BL.setPower(powerBL);
            FR.setPower(powerFR);
            BR.setPower(powerBR);

            //FLYWHEEL ALTERNATE
            if (gamepad2.x || gamepad1.y) {
                fwp = 1;//far zone best
                fwOn = true;
            }
            if (gamepad2.b) {  //used to be if (gamepad2.b || gamepad1.a) {
                fwp = 0; //far zone best
                fwOn = false;
            }
            if (gamepad1.b || gamepad2.y) {
                fwp = fwpInc; //0.8
            }



//            idk what this was but I dont think it should be there -Shawn
//            if (gamepad1.dpad_up) {
//                RHS.setPosition(90);
//            } else {
//                RHS.setPosition(90);
//            }

            //FW Adjust
            if (gamepad2.dpad_up) {
                if (!incupDeb) {
                    incupDeb = true;
                    fwpInc += 0.05;
                    if (fwpInc > 1) fwpInc = 1;
                }
            } else incupDeb = false;
            if (gamepad2.dpad_down) {
                if (!incdownDeb) {
                    incdownDeb = true;
                    fwpInc -= 0.05;
                    if (fwpInc < 0) fwpInc = 0;
                }
            } else incdownDeb = false;

//                //FLYWHEEL
//                if (gamepad2.x) {
//                    FlyWheel.setPower(1); //far zone best
//                }
//                else if (gamepad2.a) {
//                    FlyWheel.setPower(0.9); //close zone corner best used to be
//                }
//                else if (gamepad2.b) {
//                        FlyWheel.setPower(0.45); //close zone closer doesn't work
//                } else {
//                    FlyWheel.setPower(0);
//                }

//            //INTAKE
//            if (gamepad2.dpad_up) {
//                Intake.setPower(1); //intake in //used to be .9
//            } else if (gamepad2.dpad_down) {
//                Intake.setPower(-1); //intake out
//            } else {
//                Intake.setPower(0);
//            }

            //SORTER
            if (gamepad2.start) {
                SorterLeft.setPower(1); //sorter in
                SorterRight.setPower(1);
            } else if (gamepad2.right_bumper) {
                SorterLeft.setPower(-1); //sorter reverse
                SorterRight.setPower(-1);
            } else {
                SorterLeft.setPower(0);
                SorterRight.setPower(0);
            }

            //INDEXER
//            if (gamepad2.right_trigger > 0) {
//                Indexer.setPower(1); //indexer on
//            } else if (gamepad2.dpad_left) {
//                Indexer.setPower(1); //indexer on
//                sleep(250);
//                Indexer.setPower(0);
//            } else if (gamepad2.dpad_right) {
//                Indexer.setPower(-1); //indexer on
//                sleep(250);
//                Indexer.setPower(0);
//            } else {
//                Indexer.setPower(0); //indexer off
//            }

            if (DR.getDistance(DistanceUnit.CM) < 8) { //used to be < 12 --9 is pretty good
                loaded = true;
            }

//            //INTAKE SORT
//            if (gamepad2.back) {
//                Intake.setPower(1); //intake forward
//                SorterLeft.setPower(-1); //sorter reverse
//                SorterRight.setPower(-1);
//            }

            //INTAKE SHOOT
            if (gamepad2.left_bumper) {
                Intake.setPower(1); //intake forward
                SorterLeft.setPower(1); //sorter forward
                SorterRight.setPower(1);
                if (!loaded) {
                    Indexer.setPower(1);
                } else Indexer.setPower(0);
            } else {
                Intake.setPower(0);
                Indexer.setPower(0);
            }

            //ALL SHOOT
            if (gamepad2.right_trigger > 0) {
                loaded = false;
                Intake.setPower(1);
                SorterLeft.setPower(1);
                SorterRight.setPower(1);
                Indexer.setPower(1);
            }

            //SORT RETRIEVE
            if (gamepad2.left_trigger > 0) {
                Intake.setPower(-1); //intake forward
                SorterLeft.setPower(-1); //sorter reverse
                SorterRight.setPower(-1);
            }

//                if (gamepad2.b && gamepad2.bWasPressed() && ButtonNumber) {
//                    FlyWheel.setPower(1);
//                    ButtonNumber = false;
//                }
//
//                if (gamepad2.b && gamepad2.bWasPressed() && !ButtonNumber) {
//                    FlyWheel.setPower(0);
//                    ButtonNumber = false;
//                }

            FWL.setVelocity(fwOn ? targVel : 0);
            FWR.setVelocity(fwOn ? targVel : 0);
            RHS.setPosition(hoodPos); //RHS REVERSED
            LHS.setPosition(1-hoodPos);

            //Tuning
            if (gamepad1.dpadUpWasPressed()) PowerMult += 0.02;
            if (gamepad1.dpadDownWasPressed()) PowerMult -= 0.02;
            if (gamepad1.dpadLeftWasPressed()) root -= 0.03;
            if (gamepad1.dpadRightWasPressed()) root += 0.03;
            if (gamepad2.dpadUpWasPressed()) offset += 0.01;
            if (gamepad2.dpadDownWasPressed()) offset -= 0.01;
            if (gamepad2.dpadLeftWasPressed()) MoveMult -= 0.03;
            if (gamepad2.dpadRightWasPressed()) MoveMult += 0.03;


            telemetry.addData("PowerMult", PowerMult);
            telemetry.addData("root", root);
            telemetry.addData("offset", offset);
            telemetry.addData("moveMult", MoveMult);
            telemetry.addData("movePower", movePower);


            telemetry.addData("botHeading", botHeading);
            telemetry.addData("ButtonNumber = ", ButtonNumber);
            telemetry.addData("throttle", throttle);
            telemetry.addData("speedRPM", FWL.getVelocity());
            telemetry.addData("FL pose", FL.getCurrentPosition());
            telemetry.addData("FR pose", FR.getCurrentPosition());
            telemetry.addData("BR pose", BR.getCurrentPosition());
            telemetry.addData("BL pose", BL.getCurrentPosition());
            telemetry.addData("Hood Pos", hoodPos);
            telemetry.addData("FWP INC!!!", fwpInc);
            telemetry.addData("FWP", fwp);
            telemetry.addData("DL", DL.getDistance(DistanceUnit.CM));
            telemetry.addData("DR", DR.getDistance(DistanceUnit.CM));
            telemetry.addData("LOADED", loaded);

            telemetry.addData("\nFWL", FWL.getVelocity());
            telemetry.update();
        }
    }

    //AIM FUNCTIONS

    public double Aim() {
        //LLR = ll.getLatestResult();
        double now = getRuntime();
        double dt = now - lastAimTime;
        lastAimTime = now;
        double maxDelta = maxAimDelta * dt;
        double power = 0;

        movePower = Math.sqrt(Math.abs(Math.pow(gamepad1.left_stick_x,2) +Math.pow(gamepad1.left_stick_y,2)));
        boolean moving = (movePower > 0.15);
        double mRoot = root;
        double mPowerMult = moving ? PowerMult * MoveMult : PowerMult;
        double mOffset = offset;


        if(LLR!=null&&LLR.isValid()) {
            double tx = LLR.getTx() + (txOffset * (red?-1:1));
            txCurrent  = tx;
            double txSign = Math.signum(txCurrent);
//            dtx = Math.abs(lastTx - txCurrent);
//            compensation = -compM*dtx + compB;
//            double signedComp = txSign * compensation;

            double shapedTx = Math.signum(txCurrent) * Math.pow(Math.abs(txCurrent), 1.0 / mRoot);

            if (Math.abs(txCurrent) > aimthresh) {


                desiredAimPower = ((mPowerMult * shapedTx)-(txSign*mOffset)); // + signedComp;
                desiredAimPower = Range.clip(desiredAimPower, -maxPower, maxPower);
                if (Math.abs(desiredAimPower)<minAim) desiredAimPower = minAim*txSign;

                aimPower += Range.clip(desiredAimPower - aimPower, -maxDelta, maxDelta);
                power = desiredAimPower;

            } else {
                aimPower = 0;
                power = 0;
            }
            lastTx = txCurrent;
        } else power = 0;



        telemetry.addData("LL valid", LLR != null && LLR.isValid());
        telemetry.addData("tx", LLR != null ? LLR.getTx()+txOffset : 0);
        telemetry.addData("ta", LLR != null ? LLR.getTa() : 0);
        telemetry.addData("aimPower", aimPower);
        telemetry.addLine("\n");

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
}
