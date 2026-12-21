package frc.DELib26.controller;

import org.wpilib.driverstation.Gamepad;
import frc.DELib26.controller.GenericController.ControllerInput;

import java.util.HashMap;
import java.util.Map;

public class ControllerMappings {
    public static final Map<ControllerInput, Integer> XBOX_MAPPING;
    public static final Map<ControllerInput, Integer> PS5_MAPPING;

    static {
        Map<ControllerInput, Integer> mapping = new HashMap<>();

        mapping.put(ControllerInput.WEST, Gamepad.Button.FACE_LEFT.value);
        mapping.put(ControllerInput.NORTH, Gamepad.Button.FACE_UP.value);
        mapping.put(ControllerInput.EAST, Gamepad.Button.FACE_RIGHT.value);
        mapping.put(ControllerInput.SOUTH, Gamepad.Button.FACE_DOWN.value);

        mapping.put(ControllerInput.LEFT_BUMPER, Gamepad.Button.LEFT_BUMPER.value);
        mapping.put(ControllerInput.RIGHT_BUMPER, Gamepad.Button.RIGHT_BUMPER.value);

        mapping.put(ControllerInput.LEFT_STICK_BUTTON, Gamepad.Button.LEFT_STICK.value);
        mapping.put(ControllerInput.RIGHT_STICK_BUTTON, Gamepad.Button.RIGHT_STICK.value);

        mapping.put(ControllerInput.OPTIONS_BUTTON, Gamepad.Button.START.value);
        mapping.put(ControllerInput.VIEW_BUTTON, Gamepad.Button.BACK.value);

        mapping.put(ControllerInput.LEFT_TRIGGER, Gamepad.Axis.LEFT_TRIGGER.value);
        mapping.put(ControllerInput.RIGHT_TRIGGER, Gamepad.Axis.RIGHT_TRIGGER.value);

        mapping.put(ControllerInput.LEFT_X_AXIS, Gamepad.Axis.LEFT_X.value);
        mapping.put(ControllerInput.LEFT_Y_AXIS, Gamepad.Axis.LEFT_Y.value);
        mapping.put(ControllerInput.RIGHT_X_AXIS, Gamepad.Axis.RIGHT_X.value);
        mapping.put(ControllerInput.RIGHT_Y_AXIS, Gamepad.Axis.RIGHT_Y.value);

        XBOX_MAPPING = new HashMap<>(mapping);
        PS5_MAPPING = new HashMap<>(mapping);
    }
}