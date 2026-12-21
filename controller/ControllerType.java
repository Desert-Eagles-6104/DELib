package frc.DELib26.controller;

import frc.DELib26.controller.GenericController.ControllerInput;
import org.wpilib.driverstation.Gamepad;

import java.util.Arrays;
import java.util.Map;

public enum ControllerType {
    XBOX(ControllerMappings.XBOX_MAPPING),
    PS5(ControllerMappings.PS5_MAPPING);

    public final Map<ControllerInput, Integer> inputIDMap;
    public final int buttonCount;
    public final int axisCount;
    public final int povCount;

    ControllerType(Map<ControllerInput, Integer> inputIDMap) {
        this.inputIDMap = inputIDMap;

        this.buttonCount = Arrays.stream(Gamepad.Button.values())
            .mapToInt(button -> button.value)
            .max()
            .orElse(-1) + 1;

        this.axisCount = Arrays.stream(Gamepad.Axis.values())
            .mapToInt(axis -> axis.value)
            .max()
            .orElse(-1) + 1;

        this.povCount = 1;
    }

    public GenericController buildController(int port) {
        return new GenericController(port, this);
    }
}