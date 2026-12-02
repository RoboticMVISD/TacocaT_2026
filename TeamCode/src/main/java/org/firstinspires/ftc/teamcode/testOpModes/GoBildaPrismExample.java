
package org.firstinspires.ftc.teamcode.testOpModes;


import static org.firstinspires.ftc.teamcode.Prism.GoBildaPrismDriver.LayerHeight;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Prism.Color;
import org.firstinspires.ftc.teamcode.Prism.GoBildaPrismDriver;
import org.firstinspires.ftc.teamcode.Prism.PrismAnimations;

import java.util.concurrent.TimeUnit;

@TeleOp
//@Disabled
public class GoBildaPrismExample extends OpMode {

    GoBildaPrismDriver prism;

    PrismAnimations.Solid solid = new PrismAnimations.Solid(Color.BLUE);
    PrismAnimations.RainbowSnakes rainbowSnakes = new PrismAnimations.RainbowSnakes();

    @Override
    public void init() {
        // Initialize the hardware variables.
        prism = hardwareMap.get(GoBildaPrismDriver.class, "prism");

        // Initialize specifics of different animations.
        solid.setBrightness(50);
        solid.setStartIndex(0);
        solid.setStopIndex(12);

        rainbowSnakes.setNumberOfSnakes(2);
        rainbowSnakes.setSnakeLength(3);
        rainbowSnakes.setSpacingBetween(6);
        rainbowSnakes.setSpeed(0.5f);

        telemetry.addData("Device ID: ", prism.getDeviceID());
        telemetry.addData("Firmware Version: ", prism.getFirmwareVersionString());
        telemetry.addData("Hardware Version: ", prism.getHardwareVersionString());
        telemetry.addData("Power Cycle Count: ", prism.getPowerCycleCount());
        telemetry.update();
    }

    @Override
    public void loop() {

        if(gamepad1.aWasPressed()){
            /*
             * Here we insert and update the animation to the Prism, this by default does not
             * save it to an Artboard, it just starts the Animation playing. If you have
             * already inserted an animation at a layer height, you can instead call
             * .updateAnimationFromIndex(LayerHeight.LAYER_0) to update an animation at a
             * specific layer height without overwriting it completely.
             */
            prism.insertAndUpdateAnimation(LayerHeight.LAYER_0, solid);
            prism.insertAndUpdateAnimation(LayerHeight.LAYER_1,rainbowSnakes);
        }

        if(gamepad1.xWasPressed()){
            /*
             * Clearing the animation doesn't erase any saved Artboards, but it removes all the
             * currently displayed animations.
             */
            prism.clearAllAnimations();
        }

        if(gamepad1.dpadDownWasPressed()){
            /*
             * Here we save the animation we are currently displaying to Artboard 0.
             */
            prism.saveCurrentAnimationsToArtboard(GoBildaPrismDriver.Artboard.ARTBOARD_0);
        }

        telemetry.addLine("Press A to insert and update the created animations.");
        telemetry.addLine("Press X to clear current animations.");
        telemetry.addLine("Press D-Pad Down to save current animations to Artboard #0");
        telemetry.addLine();
        telemetry.addData("Run Time (Hours): ",prism.getRunTime(TimeUnit.HOURS));
        telemetry.addData("Run Time (Minutes): ",prism.getRunTime(TimeUnit.MINUTES));
        telemetry.addData("Number of LEDS: ", prism.getNumberOfLEDs());
        telemetry.addData("Current FPS: ", prism.getCurrentFPS());
        telemetry.update();
    }
}
