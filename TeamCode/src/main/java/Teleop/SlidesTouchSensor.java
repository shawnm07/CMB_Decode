// package org.firstinspires.ftc.teamcode;
// 
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.hardware.TouchSensor;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// 
// @TeleOp
// 
// public class SlidesTouchSensor extends LinearOpMode {
//   
//   private TouchSensor VTouch;
//   private TouchSensor HTouch;
//      
//   public void runOpMode() {
//     
//     VTouch = hardwareMap.get(TouchSensor.class, "VTouch");
//     HTouch = hardwareMap.get(TouchSensor.class, "HTouch");
//   
//   waitForStart();
//   
//   while (opModeIsActive()) {
//    if (VTouch.isPressed() == true) {
//             // button is pressed.
//             telemetry.addData("VTouch", "PRESSED");
//             } else {
//             // button is not pressed.
//             telemetry.addData("VTouch", "NOT PRESSED");
//             }
//             
//             //HSlide TouchSensor
//             // is it pressed?
//             if (HTouch.isPressed() == true) {
//             // button is pressed.
//             telemetry.addData("HTouch", "PRESSED");
//             } else {
//             // button is not pressed.
//             telemetry.addData("HTouch", "NOT PRESSED");
//             }
//             
//             telemetry.update();
//   } 
//  }   // todo: write your code here
// }
// 