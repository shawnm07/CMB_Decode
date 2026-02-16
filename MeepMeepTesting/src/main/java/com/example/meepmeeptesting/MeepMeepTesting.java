package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class MeepMeepTesting {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(700);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .setDimensions(14, 17.25)
                 .build();

        // 12 Gate Far Red
        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-64.5, -46, Math.toRadians(-126)))
                .strafeToLinearHeading(new Vector2d(-21, -16), Math.toRadians(-132))
                .splineToLinearHeading(new Pose2d(5,-32, Math.toRadians(270)), Math.toRadians(270)) //x used to be 4
                .lineToY(-60, new TranslationalVelConstraint(85.0))
                .strafeToConstantHeading(new Vector2d(5, -40))
                .strafeToLinearHeading(new Vector2d(-22, -14), Math.toRadians(-132), new TranslationalVelConstraint(75.0))//used to be 202 //used to be 215 now its 2
                .splineToLinearHeading(new Pose2d(10, -58, Math.toRadians(-147.8)), Math.toRadians(89), new TranslationalVelConstraint(100))




//                .strafeToConstantHeading(new Vector2d(58, 16))
//                .turnTo(Math.toRadians(160)) //used to be 202
//                .splineToLinearHeading(new Pose2d(15,38, Math.toRadians(90)), Math.toRadians(90)) //x used to be 4
//                .lineToY(60, new TranslationalVelConstraint(85.0)) //38
//                .strafeToConstantHeading(new Vector2d(15,50))
//                .strafeToConstantHeading(new Vector2d(5, 61))
//                .strafeToConstantHeading(new Vector2d(5, 35))
//                .strafeToLinearHeading(new Vector2d(50, 16), Math.toRadians(160), new TranslationalVelConstraint(85.0)) //used to be 202
//                .turnTo(Math.toRadians(161))
//                .splineToLinearHeading(new Pose2d(-21,59, Math.toRadians(90)), Math.toRadians(90))
////                .lineToY(58, new TranslationalVelConstraint(85.0))
//                .strafeToLinearHeading(new Vector2d(50, 18), Math.toRadians(160), new TranslationalVelConstraint(75.0)) //y used to be -16
//                .turnTo(Math.toRadians(161)) //used to be 202
//                .splineToLinearHeading(new Pose2d(29, 61, Math.toRadians(90)), Math.toRadians(90)) //x used to be 29.5
//                .strafeToLinearHeading(new Vector2d(58, 16), Math.toRadians(160), new TranslationalVelConstraint(85.0))
//                .strafeToLinearHeading(new Vector2d(40, 16), Math.toRadians(90), new TranslationalVelConstraint(100.0))
//        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-64.5, -46, Math.toRadians(-126)))
//                .strafeToLinearHeading(new Vector2d(-21, -16), Math.toRadians(-132))
//                .splineToLinearHeading(new Pose2d(5,-38, Math.toRadians(270)), Math.toRadians(270)) //x used to be 4
//                .lineToY(-55, new TranslationalVelConstraint(85.0))
//                .strafeToConstantHeading(new Vector2d(-2, -61))
//                .strafeToLinearHeading(new Vector2d(-21, -16), Math.toRadians(-132))
//                .strafeToLinearHeading(new Vector2d(-19, -60), Math.toRadians(-89))
//                .strafeToLinearHeading(new Vector2d(-21, -16), Math.toRadians(-132))
                .build());
//                .turnTo(Math.toRadians(161))
//                .splineToLinearHeading(new Pose2d(32, 55, Math.toRadians(90)), Math.toRadians(90))
//                .strafeToConstantHeading(new Vector2d(32, 55))
//                .strafeToLinearHeading(new Vector2d(62, 16), Math.toRadians(160))
//
//                .turnTo(Math.toRadians(161))
//                .splineToLinearHeading(new Pose2d(7,55, Math.toRadians(90)), Math.toRadians(90))
//
//                .strafeToLinearHeading(new Vector2d(62, 16), Math.toRadians(160))
//
//                .turnTo(Math.toRadians(161))
//                .splineToLinearHeading(new Pose2d(-15,55, Math.toRadians(90)), Math.toRadians(90))
//
//                .strafeToLinearHeading(new Vector2d(62, 16), Math.toRadians(160))

        //Red Side
//        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(62, 16, Math.toRadians(180)))
//                .turnTo(Math.toRadians(160))
//                .strafeToLinearHeading(new Vector2d(32, 22), Math.toRadians(-90))
//                .strafeToConstantHeading(new Vector2d(32, 55))
//                .strafeToLinearHeading(new Vector2d(62, 16), Math.toRadians(160))

//        //Blue Side Far
//                myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(62, -16, Math.toRadians(180)))
//                        .turnTo(Math.toRadians(200))
//                        .strafeToLinearHeading(new Vector2d(32, -22), Math.toRadians(90))
//                        .strafeToConstantHeading(new Vector2d(32, -55))

//       //Blue Side Close MOVE OUT
//        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-52, -50, Math.toRadians(55)))
//                .strafeToConstantHeading(new Vector2d(-32, -52))
//                .turnTo(Math.toRadians(-90))

        //Red Side Close MOVE OUT
//        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-52, 50, Math.toRadians(-55)))
//                .strafeToConstantHeading(new Vector2d(-32, 52))
//                .turnTo(Math.toRadians(90))









//                                .splineToConstantHeading(new Vector2d(27,45), Math.toRadians(-90))
//                .strafeToConstantHeading(new Vector2d(27, 45))
//                .splineToLinearHeading(new Pose2d(27, 45, Math.toRadians(0)), Math.toRadians(-90))
//                .build());

        //RedFar12ArtRun (16.39s)
//        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(62, 16, Math.toRadians(180)))
//                .strafeToLinearHeading(new Vector2d(30, 40), Math.toRadians(-90)) // 36, 30
//                .strafeTo(new Vector2d(36,55))
//                .strafeToLinearHeading(new Vector2d(60, 15), Math.toRadians(180))
//                .strafeToLinearHeading(new Vector2d(12, 30), Math.toRadians(-90))
//                .strafeTo(new Vector2d(12,55))
//                .strafeToLinearHeading(new Vector2d(-11, 12), Math.toRadians(135))
//                .strafeToLinearHeading(new Vector2d(-11, 30), Math.toRadians(-90))
//                .strafeTo(new Vector2d(-11,55))
//                .strafeToLinearHeading(new Vector2d(-11, 12), Math.toRadians(135))
//                .strafeToLinearHeading(new Vector2d(4, 52), Math.toRadians(180))
//                .build());

//                //RedClose12ArtRun (17.24s)
//        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-11, 12, Math.toRadians(135)))
//                .strafeToLinearHeading(new Vector2d(-11, 30), Math.toRadians(-90))
//                .strafeTo(new Vector2d(-11,55))
//                .strafeToLinearHeading(new Vector2d(-11, 12), Math.toRadians(135))
//                .strafeToLinearHeading(new Vector2d(12, 30), Math.toRadians(-90))
//                .strafeTo(new Vector2d(12,55))
//                .strafeToLinearHeading(new Vector2d(-11, 12), Math.toRadians(135))
//                .strafeToLinearHeading(new Vector2d(36, 30), Math.toRadians(-90))
//                .strafeTo(new Vector2d(36,55))
//                .strafeToLinearHeading(new Vector2d(60, 15), Math.toRadians(180))
//                .strafeToLinearHeading(new Vector2d(4, 52), Math.toRadians(180))
//                .build());


        meepMeep.setBackground(MeepMeep.Background.FIELD_DECODE_JUICE_DARK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}
