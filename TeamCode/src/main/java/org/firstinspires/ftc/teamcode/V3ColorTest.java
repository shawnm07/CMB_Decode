package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

public class V3ColorTest extends OpMode {

    V3Color bench = new V3Color();
    V3Color.DetectedColor detectedColor;

    @Override
    public void init() {
        bench.init(hardwareMap);
    }

    @Override
    public void loop() {
       detectedColor = bench.getDetectedColor(telemetry);
       telemetry.addData("Color Detected", detectedColor);
    }
}
