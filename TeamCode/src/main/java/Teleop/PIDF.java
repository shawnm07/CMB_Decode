package Teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp
public class PIDF extends OpMode {

    public DcMotorEx fwr;
    public DcMotorEx fwl;

    public double hv = 1500;
    public double lv = 900;
    public double targVel = hv;
    public double p = 0;
    public double i = 0;
    public double d = 0;
    public double f = 0;

    double[] steps = {0.01, .1, 1, 10};

    @Override
    public void init() {
        telemetry.addData("Status", "Initialized");
        telemetry.update();

    }

    @Override
    public void loop() {
    }
}
