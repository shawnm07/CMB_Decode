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
public class BLUE_DecodeTournamentTeleop extends LinearOpMode {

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
    double fwpInc = 0.6;
    double farHood =0.445;
    double hoodPos = farHood;
    double fwp = 0;

    boolean ButtonNumber;

    boolean FlyWheelOn = true;

    boolean fwOn = true;
    boolean incupDeb = false;
    boolean incdownDeb = false;
    boolean hoodIncUp = false;
    boolean hoodIncDown = false;
    boolean indexerDeb = false;
    public double hv = 1500;
    public double lv = 800;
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
    double aimthresh = 1;
    double maxPower = 1;
    double offset = .08;
    double PowerMult = .1;
    double root = 1.6;
    public double aimPower = 0;
    public double maxAimDelta = 0.05;
    public double desiredAimPower = 0;
    public boolean threshOffsetToggle = false;
    public int var = 0;
    public double varVal = 0;
    double txOffset = -2.5;
    double lastAimTime = 0;

    boolean close = false;
    double tx;
    double ta;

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
                LLResult llr = ll.getLatestResult();
                if (llr != null && llr.isValid()) {
                    tx = llr.getTx();
                    ta = llr.getTa();
                    close = ta > 0.5;
                }

                if (close) {
                    targVel = -99.17*ta + 1324;
                    hoodPos = -0.033*ta + 0.25;
                } else {
                    targVel = -877.192982456*ta + 1834.21052632;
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

            if (gamepad1.a || gamepad2.a || gamepad2.right_trigger >  0) Aim();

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

            //Hood Adjust
            if (gamepad1.dpad_up) {
                if (!hoodIncUp) {
                    hoodIncUp = true;
                    hoodPos += 0.05;
                    if (hoodPos > .8) hoodPos = .8;
                }
            } else hoodIncUp = false;
            if (gamepad1.dpad_down) {
                if (!hoodIncDown) {
                    hoodIncDown = true;
                    hoodPos -= 0.05;
                    if (hoodPos < 0) hoodPos = 0;
                }
            } else hoodIncDown = false;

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

    public void Aim() {
        LLResult llr = ll.getLatestResult();
        double now = getRuntime();
        double dt = now - lastAimTime;
        lastAimTime = now;
        double maxDelta = maxAimDelta * dt;

        if(llr!=null&&llr.isValid()) {
            double tx = llr.getTx() + (txOffset * (red?-1:1));
            double shapedTx = Math.signum(tx) * Math.pow(Math.abs(tx), 1.0 / root);

            if (Math.abs(tx) > aimthresh) {

                double txSign = Math.signum(tx);
                desiredAimPower = (PowerMult * shapedTx)-(txSign*offset);
                desiredAimPower = Range.clip(desiredAimPower, -maxPower, maxPower);

                aimPower += Range.clip(desiredAimPower - aimPower, -maxDelta, maxDelta);
                setTurn(desiredAimPower);

            } else Stop(true);



        } else Stop(false);

        telemetry.addData("LL valid", llr != null && llr.isValid());
        telemetry.addData("tx", llr != null ? llr.getTx()+txOffset : 0);
        telemetry.addData("ta", llr != null ? llr.getTa() : 0);
        telemetry.addData("aimPower", aimPower);
        telemetry.addLine("\n");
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
