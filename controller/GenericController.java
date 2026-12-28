package frc.DELib26.controller;

import org.wpilib.command2.CommandScheduler;
import org.wpilib.command2.button.CommandGenericHID;
import org.wpilib.command2.button.Trigger;
import org.wpilib.driverstation.Gamepad;
import org.wpilib.driverstation.GenericHID;
import org.wpilib.driverstation.GenericHID.HIDType;
import org.wpilib.driverstation.POVDirection;
import org.wpilib.event.EventLoop;

import java.util.Map;

/**
 * An interface that defines a generic controller with methods to create button
 * and axis triggers,
 * get axis values, and set rumble. This interface can be implemented by
 * specific controller types
 * (e.g., Xbox, PS5) to provide a consistent way to interact with different
 * controllers.
 * Any methods that aren't universal for both controllers were removed.
 */
public class GenericController {
	private final CommandGenericHID delegate;
	private Map<ControllerInput, Integer> inputIDMap;
	private ControllerType controllerType;

	/**
	 * Enum representing various controller inputs.
	 */
	public static enum ControllerInput {
		WEST,
		NORTH,
		EAST,
		SOUTH,

		LEFT_BUMPER,
		RIGHT_BUMPER,

		LEFT_STICK_BUTTON,
		RIGHT_STICK_BUTTON,

		OPTIONS_BUTTON,
		VIEW_BUTTON,

		LEFT_TRIGGER,
		RIGHT_TRIGGER,

		LEFT_X_AXIS,
		LEFT_Y_AXIS,
		RIGHT_X_AXIS,
		RIGHT_Y_AXIS,
	}

	public GenericController(int port, ControllerType controllerType) {
		this.delegate = new CommandGenericHID(port);
		this.setControllerType(controllerType);
	}

	public void setControllerType(ControllerType controllerType) {
		this.controllerType = controllerType;
		this.inputIDMap = controllerType.inputIDMap;
	}

	public void assignControllerType() {
		if (!this.isConnected()) {
			return;
		}

		HIDType type = getHID().getGamepadType();

		switch (type) {
			case XBOX_360, XBOX_ONE ->
				this.setControllerType(ControllerType.XBOX);

			case PS5 ->
				this.setControllerType(ControllerType.PS5);

			default ->
				org.wpilib.driverstation.DriverStationErrors.reportWarning(
					"Unknown controller type: " + type,
					false
				);
		}
	}

	public ControllerType getControllerType() {
		return this.controllerType;
	}

	/**
	 * Checks if any of the stick axes are active (beyond the deadband).
	 *
	 * @param deadband the deadband to apply to all stick axes
	 * @return true if any stick axis is active
	 */
	public boolean areStickAxesActive(double deadband) {
		return this.areStickAxesActive(deadband, deadband);
	}

	/**
	 * Checks if any of the stick axes are active (beyond the deadband).
	 *
	 * @param leftStickDeadband the deadband to apply to the left stick axes
	 * @param rightStickDeadband the deadband to apply to the right stick axes
	 * @return true if any stick axis is active
	 */
	public boolean areStickAxesActive(double leftStickDeadband, double rightStickDeadband) {
		return anyActive(leftStickDeadband, getLeftX(), getLeftY())
				|| anyActive(rightStickDeadband, getRightX(), getRightY());
	}

	/**
	 * Checks if any of the left stick axes are active (beyond the deadband).
	 *
	 * @param leftStickDeadband the deadband to apply to the left stick axes
	 * @return true if any left stick axis is active
	 */
	public boolean isLeftStickActive(double leftStickDeadband) {
		return anyActive(leftStickDeadband, getLeftX(), getLeftY());
	}

	/**
	 * Checks if any of the right stick axes are active (beyond the deadband).
	 *
	 * @param rightStickDeadband the deadband to apply to the right stick axes
	 * @return true if any right stick axis is active
	 */
	public boolean isRightStickActive(double rightStickDeadband) {
		return anyActive(rightStickDeadband, getRightX(), getRightY());
	}

	/**
	 * Checks if any of the provided axes are active (beyond the deadband).
	 *
	 * @param deadband the deadband to apply to all axes
	 * @param axes the axes to check
	 * @return true if any axis is active
	 */
	private static boolean anyActive(double deadband, double... axes) {
		double db = Math.max(0.0, deadband);
		for (double a : axes) {
			if (Math.abs(a) > db) return true;
		}
		return false;
	}

	/**
	 * Gets the unique ID associated with a specific controller input.
	 *
	 * @param input The controller input to retrieve the ID for.
	 * @return The ID of the specified controller input.
	 */
	public int getInputID(ControllerInput input) {
		if (inputIDMap.containsKey(input)) {
			return inputIDMap.get(input);
		} else {
			throw new IllegalArgumentException("Input " + input + " not found in inputIDMap");
		}
	}

	/**
	 * Constructs a Trigger instance around the west button's digital signal.
	 *
	 * @return a Trigger instance representing the west button's digital signal
	 *         attached
	 *         to the {@link CommandScheduler#getDefaultButtonLoop() default
	 *         scheduler button loop}.
	 * @see #westButton(EventLoop)
	 */
	public Trigger westButton() {
		return delegate.button(this.getInputID(ControllerInput.WEST));
	}

	/**
	 * Constructs a Trigger instance around the west button's digital signal.
	 *
	 * @param loop the event loop instance to attach the event to.
	 * @return a Trigger instance representing the west button's digital signal
	 *         attached
	 *         to the given loop.
	 */
	public Trigger westButton(EventLoop loop) {
		return delegate.button(this.getInputID(ControllerInput.WEST), loop);
	}

	/**
	 * Constructs a Trigger instance around the south button's digital signal.
	 *
	 * @return a Trigger instance representing the south button's digital signal
	 *         attached
	 *         to the {@link CommandScheduler#getDefaultButtonLoop() default
	 *         scheduler button loop}.
	 * @see #southButton(EventLoop)
	 */
	public Trigger southButton() {
		return delegate.button(this.getInputID(ControllerInput.SOUTH));
	}

	/**
	 * Constructs a Trigger instance around the south button's digital signal.
	 *
	 * @param loop the event loop instance to attach the event to.
	 * @return a Trigger instance representing the south button's digital signal
	 *         attached
	 *         to the given loop.
	 */
	public Trigger southButton(EventLoop loop) {
		return delegate.button(this.getInputID(ControllerInput.SOUTH), loop);
	}

	/**
	 * Constructs a Trigger instance around the east button's digital signal.
	 *
	 * @return a Trigger instance representing the east button's digital signal
	 *         attached
	 *         to the {@link CommandScheduler#getDefaultButtonLoop() default
	 *         scheduler button loop}.
	 * @see #eastButton(EventLoop)
	 */
	public Trigger eastButton() {
		return delegate.button(this.getInputID(ControllerInput.EAST));
	}

	/**
	 * Constructs a Trigger instance around the east button's digital signal.
	 *
	 * @param loop the event loop instance to attach the event to.
	 * @return a Trigger instance representing the east button's digital signal
	 *         attached
	 *         to the given loop.
	 */
	public Trigger eastButton(EventLoop loop) {
		return delegate.button(this.getInputID(ControllerInput.EAST), loop);
	}

	/**
	 * Constructs a Trigger instance around the north button's digital signal.
	 *
	 * @return a Trigger instance representing the north button's digital signal
	 *         attached
	 *         to the {@link CommandScheduler#getDefaultButtonLoop() default
	 *         scheduler button loop}.
	 * @see #northButton(EventLoop)
	 */
	public Trigger northButton() {
		return delegate.button(this.getInputID(ControllerInput.NORTH));
	}

	/**
	 * Constructs a Trigger instance around the north button's digital signal.
	 *
	 * @param loop the event loop instance to attach the event to.
	 * @return a Trigger instance representing the north button's digital signal
	 *         attached
	 *         to the given loop.
	 */
	public Trigger northButton(EventLoop loop) {
		return delegate.button(this.getInputID(ControllerInput.NORTH), loop);
	}

	/**
	 * Constructs a Trigger instance around the left bumper button's digital signal.
	 *
	 * @return a Trigger instance representing the left bumper button's digital
	 *         signal attached
	 *         to the {@link CommandScheduler#getDefaultButtonLoop() default
	 *         scheduler button loop}.
	 * @see #leftBumper(EventLoop)
	 */
	public Trigger leftBumper() {
		return delegate.button(this.getInputID(ControllerInput.LEFT_BUMPER));
	}

	/**
	 * Constructs a Trigger instance around the left bumper button's digital signal.
	 *
	 * @param loop the event loop instance to attach the event to.
	 * @return a Trigger instance representing the left bumper button's digital
	 *         signal attached
	 *         to the given loop.
	 */
	public Trigger leftBumper(EventLoop loop) {
		return delegate.button(this.getInputID(ControllerInput.LEFT_BUMPER), loop);
	}

	/**
	 * Constructs a Trigger instance around the right bumper button's digital
	 * signal.
	 *
	 * @return a Trigger instance representing the right bumper button's digital
	 *         signal attached
	 *         to the {@link CommandScheduler#getDefaultButtonLoop() default
	 *         scheduler button loop}.
	 * @see #rightBumper(EventLoop)
	 */
	public Trigger rightBumper() {
		return delegate.button(this.getInputID(ControllerInput.RIGHT_BUMPER));
	}

	/**
	 * Constructs a Trigger instance around the right bumper button's digital
	 * signal.
	 *
	 * @param loop the event loop instance to attach the event to.
	 * @return a Trigger instance representing the right bumper button's digital
	 *         signal attached
	 *         to the given loop.
	 */
	public Trigger rightBumper(EventLoop loop) {
		return delegate.button(this.getInputID(ControllerInput.RIGHT_BUMPER), loop);
	}

	/**
	 * Constructs a Trigger instance around the view button's digital signal.
	 *
	 * @return a Trigger instance representing the view button's digital signal
	 *         attached
	 *         to the {@link CommandScheduler#getDefaultButtonLoop() default
	 *         scheduler button loop}.
	 * @see #view(EventLoop)
	 */
	public Trigger view() {
		return delegate.button(this.getInputID(ControllerInput.VIEW_BUTTON));
	}

	/**
	 * Constructs a Trigger instance around the view button's digital signal.
	 *
	 * @param loop the event loop instance to attach the event to.
	 * @return a Trigger instance representing the view button's digital signal
	 *         attached
	 *         to the given loop.
	 */
	public Trigger view(EventLoop loop) {
		return delegate.button(this.getInputID(ControllerInput.VIEW_BUTTON), loop);
	}

	/**
	 * Constructs a Trigger instance around the options button's digital signal.
	 *
	 * @return a Trigger instance representing the options button's digital signal
	 *         attached
	 *         to the {@link CommandScheduler#getDefaultButtonLoop() default
	 *         scheduler button loop}.
	 * @see #options(EventLoop)
	 */
	public Trigger options() {
		return delegate.button(this.getInputID(ControllerInput.OPTIONS_BUTTON));
	}

	/**
	 * Constructs a Trigger instance around the options button's digital signal.
	 *
	 * @param loop the event loop instance to attach the event to.
	 * @return a Trigger instance representing the options button's digital signal
	 *         attached
	 *         to the given loop.
	 */
	public Trigger options(EventLoop loop) {
		return delegate.button(this.getInputID(ControllerInput.OPTIONS_BUTTON), loop);
	}

	/**
	 * Constructs a Trigger instance around the left stick button's digital signal.
	 *
	 * @return a Trigger instance representing the left stick button's digital
	 *         signal attached
	 *         to the {@link CommandScheduler#getDefaultButtonLoop() default
	 *         scheduler button loop}.
	 * @see #leftStick(EventLoop)
	 */
	public Trigger leftStick() {
		return delegate.button(this.getInputID(ControllerInput.LEFT_STICK_BUTTON));
	}

	/**
	 * Constructs a Trigger instance around the left stick button's digital signal.
	 *
	 * @param loop the event loop instance to attach the event to.
	 * @return a Trigger instance representing the left stick button's digital
	 *         signal attached
	 *         to the given loop.
	 */
	public Trigger leftStick(EventLoop loop) {
		return delegate.button(this.getInputID(ControllerInput.LEFT_STICK_BUTTON), loop);
	}

	/**
	 * Constructs a Trigger instance around the right stick button's digital signal.
	 *
	 * @return a Trigger instance representing the right stick button's digital
	 *         signal attached
	 *         to the {@link CommandScheduler#getDefaultButtonLoop() default
	 *         scheduler button loop}.
	 * @see #rightStick(EventLoop)
	 */
	public Trigger rightStick() {
		return delegate.button(this.getInputID(ControllerInput.RIGHT_STICK_BUTTON));
	}

	/**
	 * Constructs a Trigger instance around the right stick button's digital signal.
	 *
	 * @param loop the event loop instance to attach the event to.
	 * @return a Trigger instance representing the right stick button's digital
	 *         signal attached
	 *         to the given loop.
	 */
	public Trigger rightStick(EventLoop loop) {
		return delegate.button(this.getInputID(ControllerInput.RIGHT_STICK_BUTTON), loop);
	}

	/**
	 * Constructs a Trigger instance around the axis value of the left trigger. The
	 * returned
	 * trigger will be true when the axis value is greater than {@code threshold}.
	 *
	 * @param threshold the minimum axis value for the returned {@link Trigger} to
	 *                  be true. This value
	 *                  should be in the range [0, 1] where 0 is the unpressed state
	 *                  of the axis.
	 * @return a Trigger instance that is true when the left trigger's axis exceeds
	 *         the provided
	 *         threshold, attached to the
	 *         {@link CommandScheduler#getDefaultButtonLoop() default scheduler
	 *         button loop}.
	 */
	public Trigger leftTrigger(double threshold) {
		return delegate.axisGreaterThan(this.getInputID(ControllerInput.LEFT_TRIGGER), threshold);
	}

	/**
	 * Constructs a Trigger instance around the axis value of the left trigger. The
	 * returned trigger
	 * will be true when the axis value is greater than 0.5.
	 *
	 * @return a Trigger instance that is true when the left trigger's axis exceeds
	 *         0.5, attached to
	 *         the {@link CommandScheduler#getDefaultButtonLoop() default scheduler
	 *         button loop}.
	 */
	public Trigger leftTrigger() {
		return delegate.axisGreaterThan(this.getInputID(ControllerInput.LEFT_TRIGGER), 0.5);
	}

	/**
	 * Constructs a Trigger instance around the axis value of the right trigger. The
	 * returned
	 * trigger will be true when the axis value is greater than {@code threshold}.
	 *
	 * @param threshold the minimum axis value for the returned {@link Trigger} to
	 *                  be true. This value
	 *                  should be in the range [0, 1] where 0 is the unpressed state
	 *                  of the axis.
	 * @return a Trigger instance that is true when the right trigger's axis exceeds
	 *         the provided
	 *         threshold, attached to the
	 *         {@link CommandScheduler#getDefaultButtonLoop() default scheduler
	 *         button loop}.
	 */
	public Trigger rightTrigger(double threshold) {
		return delegate.axisGreaterThan(this.getInputID(ControllerInput.RIGHT_TRIGGER), threshold);
	}

	/**
	 * Constructs a Trigger instance around the axis value of the right trigger. The
	 * returned trigger
	 * will be true when the axis value is greater than 0.5.
	 *
	 * @return a Trigger instance that is true when the right trigger's axis exceeds
	 *         0.5, attached to
	 *         the {@link CommandScheduler#getDefaultButtonLoop() default scheduler
	 *         button loop}.
	 */
	public Trigger rightTrigger() {
		return delegate.axisGreaterThan(this.getInputID(ControllerInput.RIGHT_TRIGGER), 0.5);
	}

	/**
	 * Get the X axis value of left side of the controller. Right is positive.
	 *
	 * @return The axis value.
	 */
	public double getLeftX() {
		return delegate.getRawAxis(this.getInputID(ControllerInput.LEFT_X_AXIS));
	}

	/**
	 * Get the Y axis value of left side of the controller. Back is positive.
	 *
	 * @return The axis value.
	 */
	public double getLeftY() {
		return delegate.getRawAxis(this.getInputID(ControllerInput.LEFT_Y_AXIS));
	}

	/**
	 * Get the X axis value of right side of the controller. Right is positive.
	 *
	 * @return The axis value.
	 */
	public double getRightX() {
		return delegate.getRawAxis(this.getInputID(ControllerInput.RIGHT_X_AXIS));
	}

	/**
	 * Get the Y axis value of right side of the controller. Back is positive.
	 *
	 * @return The axis value.
	 */
	public double getRightY() {
		return delegate.getRawAxis(this.getInputID(ControllerInput.RIGHT_Y_AXIS));
	}

	/**
	 * Get the left trigger axis value of the controller. Note that this axis is
	 * bound to the
	 * range of [0, 1] as opposed to the usual [-1, 1].
	 *
	 * @return The axis value.
	 */
	public double getLeftTriggerAxis() {
		return delegate.getRawAxis(this.getInputID(ControllerInput.LEFT_TRIGGER));
	}

	/**
	 * Get the right trigger axis value of the controller. Note that this axis is
	 * bound to the
	 * range of [0, 1] as opposed to the usual [-1, 1].
	 *
	 * @return The axis value.
	 */
	public double getRightTriggerAxis() {
		return delegate.getRawAxis(this.getInputID(ControllerInput.RIGHT_TRIGGER));
	}

	public GenericHID getHID() {
		return delegate.getHID();
	}

	public boolean isConnected() {
		return getHID().isConnected();
	}

	public void setRumble(GenericHID.RumbleType type, double value) {
		delegate.setRumble(type, value);
	}

	public Trigger button(int button) {
		return delegate.button(button);
	}

	public Trigger button(int button, EventLoop loop) {
		return delegate.button(button, loop);
	}

	public double getRawAxis(int axis) {
		return delegate.getRawAxis(axis);
	}

	private POVDirection readPovDirection() {
		if ((getHID().getPOVsAvailable() & 1) != 0) {
			return getHID().getPOV();
		}

		Gamepad gamepad = new Gamepad(getHID());

		boolean up = gamepad.getDpadUpButton();
		boolean down = gamepad.getDpadDownButton();
		boolean left = gamepad.getDpadLeftButton();
		boolean right = gamepad.getDpadRightButton();

		int x = (right ? 1 : 0) - (left ? 1 : 0);
		int y = (up ? 1 : 0) - (down ? 1 : 0);

		if (y > 0) {
			if (x > 0) return POVDirection.UP_RIGHT;
			if (x < 0) return POVDirection.UP_LEFT;
			return POVDirection.UP;
		}

		if (y < 0) {
			if (x > 0) return POVDirection.DOWN_RIGHT;
			if (x < 0) return POVDirection.DOWN_LEFT;
			return POVDirection.DOWN;
		}

		if (x > 0) return POVDirection.RIGHT;
		if (x < 0) return POVDirection.LEFT;

		return POVDirection.CENTER;
	}

	public Trigger povUp() {
		return new Trigger(() -> readPovDirection() == POVDirection.UP);
	}

	public Trigger povUpRight() {
		return new Trigger(() -> readPovDirection() == POVDirection.UP_RIGHT);
	}

	public Trigger povRight() {
		return new Trigger(() -> readPovDirection() == POVDirection.RIGHT);
	}

	public Trigger povDownRight() {
		return new Trigger(() -> readPovDirection() == POVDirection.DOWN_RIGHT);
	}

	public Trigger povDown() {
		return new Trigger(() -> readPovDirection() == POVDirection.DOWN);
	}

	public Trigger povDownLeft() {
		return new Trigger(() -> readPovDirection() == POVDirection.DOWN_LEFT);
	}

	public Trigger povLeft() {
		return new Trigger(() -> readPovDirection() == POVDirection.LEFT);
	}

	public Trigger povUpLeft() {
		return new Trigger(() -> readPovDirection() == POVDirection.UP_LEFT);
	}

	public Trigger povCenter() {
		return new Trigger(() -> readPovDirection() == POVDirection.CENTER);
	}
}
