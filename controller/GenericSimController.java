package frc.DELib26.controller;

import frc.DELib26.controller.GenericController.ControllerInput;
import org.wpilib.driverstation.Gamepad;
import org.wpilib.driverstation.GenericHID;
import org.wpilib.driverstation.POVDirection;
import org.wpilib.simulation.DriverStationSim;

import java.util.function.Function;

/** Class to control a simulated generic joystick. */
public class GenericSimController {
	/** GenericHID port. */
	protected final int m_port;

	protected final Function<ControllerInput, Integer> m_inputMapper;

	/**
	 * Constructs from a GenericController object.
	 *
	 * @param joystick controller to simulate
	 */
	public GenericSimController(GenericController joystick) {
		m_port = joystick.getHID().getPort();
		m_inputMapper = joystick::getInputID;
		ControllerType type = joystick.getControllerType();
		DriverStationSim.setJoystickIsGamepad(m_port, true);
		setType(type == ControllerType.XBOX
			? GenericHID.HIDType.XBOX_ONE
			: GenericHID.HIDType.PS5);
		setAxisCount(type.axisCount);
		setButtonCount(type.buttonCount);
		setPOVCount(type.povCount);
	}

	/** Updates joystick data so that new values are visible to the user program. */
	public void notifyNewData() {
		DriverStationSim.notifyNewData();
	}

	/**
	 * Set the value of a given button.
	 *
	 * @param button the button to set
	 * @param value  the new value
	 */
	public void setRawButton(int button, boolean value) {
		DriverStationSim.setJoystickButton(m_port, button, value);
	}

	/**
	 * Set the value of a given axis.
	 *
	 * @param axis  the axis to set
	 * @param value the new value
	 */
	public void setRawAxis(int axis, double value) {
		DriverStationSim.setJoystickAxis(m_port, axis, value);
	}

	/**
	 * Set the value of a given POV.
	 *
	 * @param pov   the POV to set
	 * @param value the new value
	 */
	public void setPOV(int pov, int value) {
		POVDirection direction = switch (value) {
			case -1 -> POVDirection.CENTER;
			case 0 -> POVDirection.UP;
			case 45 -> POVDirection.UP_RIGHT;
			case 90 -> POVDirection.RIGHT;
			case 135 -> POVDirection.DOWN_RIGHT;
			case 180 -> POVDirection.DOWN;
			case 225 -> POVDirection.DOWN_LEFT;
			case 270 -> POVDirection.LEFT;
			case 315 -> POVDirection.UP_LEFT;
			default -> throw new IllegalArgumentException(
				"Invalid POV angle: " + value
			);
		};

		DriverStationSim.setJoystickPOV(m_port, pov, direction);

		if (pov == 0) {
			setRawButton(Gamepad.Button.DPAD_UP.value,
				value == 0 || value == 45 || value == 315);

			setRawButton(Gamepad.Button.DPAD_RIGHT.value,
				value == 45 || value == 90 || value == 135);

			setRawButton(Gamepad.Button.DPAD_DOWN.value,
				value == 135 || value == 180 || value == 225);

			setRawButton(Gamepad.Button.DPAD_LEFT.value,
				value == 225 || value == 270 || value == 315);
		}
	}

	/**
	 * Set the value of the default POV (port 0).
	 *
	 * @param value the new value
	 */
	public void setPOV(int value) {
		setPOV(0, value);
	}

	/**
	 * Set the axis count of this device.
	 *
	 * @param count the new axis count
	 */
	public void setAxisCount(int count) {
		DriverStationSim.setJoystickAxesMaximumIndex(m_port, count - 1);
	}

	/**
	 * Set the POV count of this device.
	 *
	 * @param count the new POV count
	 */
	public void setPOVCount(int count) {
		DriverStationSim.setJoystickPOVsMaximumIndex(m_port, count - 1);
	}

	/**
	 * Set the button count of this device.
	 *
	 * @param count the new button count
	 */
	public void setButtonCount(int count) {
		DriverStationSim.setJoystickButtonsMaximumIndex(m_port, count - 1);
	}

	/**
	 * Set the type of this device.
	 *
	 * @param type the new device type
	 */
	public void setType(GenericHID.HIDType type) {
		DriverStationSim.setJoystickIsGamepad(m_port, true);
		DriverStationSim.setJoystickGamepadType(m_port, type.value);
	}

	/**
	 * Set the name of this device.
	 *
	 * @param name the new device name
	 */
	public void setName(String name) {
		DriverStationSim.setJoystickName(m_port, name);
	}

	/**
	 * Get the joystick rumble.
	 *
	 * @param type the rumble to read
	 * @return the rumble value
	 */
	public double getRumble(GenericHID.RumbleType type) {
		int value = DriverStationSim.getJoystickRumble(m_port, type == GenericHID.RumbleType.LEFT_RUMBLE ? 0 : 1);
		return value / 65535.0;
	}

	/**
	 * Change the left X value of the controller's joystick.
	 *
	 * @param value the new value
	 */
	public void setLeftX(double value) {
		setRawAxis(m_inputMapper.apply(ControllerInput.LEFT_X_AXIS), value);
	}

	/**
	 * Change the right X value of the controller's joystick.
	 *
	 * @param value the new value
	 */
	public void setRightX(double value) {
		setRawAxis(m_inputMapper.apply(ControllerInput.RIGHT_X_AXIS), value);
	}

	/**
	 * Change the left Y value of the controller's joystick.
	 *
	 * @param value the new value
	 */
	public void setLeftY(double value) {
		setRawAxis(m_inputMapper.apply(ControllerInput.LEFT_Y_AXIS), value);
	}

	/**
	 * Change the right Y value of the controller's joystick.
	 *
	 * @param value the new value
	 */
	public void setRightY(double value) {
		setRawAxis(m_inputMapper.apply(ControllerInput.RIGHT_Y_AXIS), value);
	}

	/**
	 * Change the value of the left trigger axis on the controller.
	 *
	 * @param value the new value
	 */
	public void setLeftTriggerAxis(double value) {
		setRawAxis(m_inputMapper.apply(ControllerInput.LEFT_TRIGGER), value);
	}

	/**
	 * Change the value of the right trigger axis on the controller.
	 *
	 * @param value the new value
	 */
	public void setRightTriggerAxis(double value) {
		setRawAxis(m_inputMapper.apply(ControllerInput.RIGHT_TRIGGER), value);
	}

	/**
	 * Change the value of the down button on the controller.
	 *
	 * @param value the new value
	 */
	public void setDownButton(boolean value) {
		setRawButton(m_inputMapper.apply(ControllerInput.SOUTH), value);
	}

	/**
	 * Change the value of the right button on the controller.
	 *
	 * @param value the new value
	 */
	public void setRightButton(boolean value) {
		setRawButton(m_inputMapper.apply(ControllerInput.EAST), value);
	}

	/**
	 * Change the value of the left button on the controller.
	 *
	 * @param value the new value
	 */
	public void setLeftButton(boolean value) {
		setRawButton(m_inputMapper.apply(ControllerInput.WEST), value);
	}

	/**
	 * Change the value of the up button on the controller.
	 *
	 * @param value the new value
	 */
	public void setUpButton(boolean value) {
		setRawButton(m_inputMapper.apply(ControllerInput.NORTH), value);
	}

	/**
	 * Change the value of the left bumper button on the controller.
	 *
	 * @param value the new value
	 */
	public void setLeftBumperButton(boolean value) {
		setRawButton(m_inputMapper.apply(ControllerInput.LEFT_BUMPER), value);
	}

	/**
	 * Change the value of the right bumper button on the controller.
	 *
	 * @param value the new value
	 */
	public void setRightBumperButton(boolean value) {
		setRawButton(m_inputMapper.apply(ControllerInput.RIGHT_BUMPER), value);
	}

	/**
	 * Change the value of the view button on the controller.
	 *
	 * @param value the new value
	 */
	public void setViewButton(boolean value) {
		setRawButton(m_inputMapper.apply(ControllerInput.VIEW_BUTTON), value);
	}

	/**
	 * Change the value of the options button on the controller.
	 *
	 * @param value the new value
	 */
	public void setOptionsButton(boolean value) {
		setRawButton(m_inputMapper.apply(ControllerInput.OPTIONS_BUTTON), value);
	}

	/**
	 * Change the value of the left stick button on the controller.
	 *
	 * @param value the new value
	 */
	public void setLeftStickButton(boolean value) {
		setRawButton(m_inputMapper.apply(ControllerInput.LEFT_STICK_BUTTON), value);
	}

	/**
	 * Change the value of the right stick button on the controller.
	 *
	 * @param value the new value
	 */
	public void setRightStickButton(boolean value) {
		setRawButton(m_inputMapper.apply(ControllerInput.RIGHT_STICK_BUTTON), value);
	}

	public int getLeds() {
		return DriverStationSim.getJoystickLeds(m_port);
	}
}
