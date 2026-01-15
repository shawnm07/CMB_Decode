//package org.firstinspires.ftc.teamcode;
//
//import android.graphics.Color;
//
//import com.qualcomm.robotcore.hardware.HardwareMap;
//import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
//import com.qualcomm.robotcore.hardware.NormalizedRGBA;
//
//import org.firstinspires.ftc.robotcore.external.Telemetry;
//
//public class V3Color {
//    NormalizedColorSensor colorSensor;
//
//    public enum DetectedColor {
//        RED,
//        BLUE,
//        YELLOW,
//        PURPLE,
//        GREEN,
//        UNKOWN
//    }
//
//    public void init(HardwareMap hardwareMap) {
//        colorSensor = hardwareMap.get(NormalizedColorSensor.class, "sensor_color");
//        colorSensor.setGain(4);
//    }
//
//    public DetectedColor getDetectedColor(Telemetry telemetry) {
//        NormalizedRGBA colors = colorSensor.getNormalizedColors(); //return our enum values
//        float[] hsvValues = {0, 0, 0};
//        Color.colorToHSV(colors.toColor(), hsvValues);
//
//        float hue = hsvValues[0];
//
//        float normRed, normGreen, normBlue;
//        normRed = colors.red / colors.alpha;
//        normGreen = colors.green / colors.alpha;
//        normBlue = colors.blue / colors.alpha;
//
//        telemetry.addData("red", normRed);
//        telemetry.addData("green", normGreen);
//        telemetry.addData("blue", normBlue);
//        telemetry.addData("hue", hsvValues[0]);
//        telemetry.addData("saturation", hsvValues[1]);
//        telemetry.addData("value", hsvValues[2]);
//
//
//        //TODO: add if statements for specific colors added
//        /*
//        red, green, blue
//        RED = > .35, < .3, < .3 (sample)
//        GREEN =
//        BLUE =
//         */
//
////        if (normRed > 0.35 && normGreen < 0.3 && normBlue < 0.3) {
////            return DetectedColor.RED;
////        }
////        else if (normRed > 0.5 && normGreen < 0.9 && normBlue < 0.6) {
////            return DetectedColor.YELLOW;
////        }
////        else if (normRed > 0.2 && normGreen < 0.5 && normBlue >0.5) {
////            return DetectedColor.BLUE;
////        }
////        else if (normRed > 0.02 && normGreen < 0.9 && normBlue < 0.6) {
////            return DetectedColor.PURPLE;
////        }
////        else if (normRed > 0.5 && normGreen < 0.9 && normBlue < 0.6) {
////            return DetectedColor.GREEN;
////        }
////        else {
////            return DetectedColor.UNKOWN;
////        }
//
//        //Just off of HUE
//
//        if (hue > 200) {
//            return DetectedColor.PURPLE;
//        } else if (hue < 200 && hue > 150) {
//            return DetectedColor.GREEN;
//        } else {
//            return DetectedColor.UNKOWN;
//        }
//
//    }
//}
//
