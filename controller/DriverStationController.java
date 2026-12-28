package frc.DELib26.controller;

import org.wpilib.command2.CommandScheduler;
import org.wpilib.command2.button.Trigger;
import org.wpilib.driverstation.DriverStation;
import org.wpilib.driverstation.GenericHID;
import org.wpilib.event.EventLoop;

public class DriverStationController {
	private final GenericHID delegate;
	final int port;

	public DriverStationController(int port) {
		this.delegate = DriverStation.getGenericHID(port);
		this.port = port;
	}

	/**
	 * Constructs an event instance around this button's digital signal.
	 *
	 * @param button the button index
	 * @return an event instance representing the button's digital signal attached to the {@link
	 *     CommandScheduler#getDefaultButtonLoop() default scheduler button loop}.
	 * @see #button(int, EventLoop)
	 */
	public Trigger button(int button) {
		return new Trigger(
				CommandScheduler.getInstance().getDefaultButtonLoop(),
				() -> delegate.getRawButton(button - 1)
		);
	}

	/**
	 * Constructs an event instance around the options button's digital signal.
	 *
	 * @return an event instance representing the options button's digital signal attached to the given loop.
	 */
	public Trigger LeftBlue() {
		return button(Button.LeftBlue.value);
	}

	/**
	 * Constructs an event instance around the options button's digital signal.
	 *
	 * @return an event instance representing the options button's digital signal attached to the given loop.
	 */
	public Trigger RightYellow() {
		return button(Button.RightYellow.value);
	}

	/**
	 * Constructs an event instance around the options button's digital signal.
	 *
	 * @return an event instance representing the options button's digital signal attached to the
	 *     given loop.
	 */
	public Trigger DownYellow() {
		return button(Button.DownYellow.value);
	}

	/**
	 * Constructs an event instance around the options button's digital signal.
	 *
	 * @return an event instance representing the options button's digital signal attached to the given loop.
	 */
	public Trigger UpBlue() {
		return button(Button.UpBlue.value);
	}

	/**
	 * Constructs an event instance around the options button's digital signal.
	 *
	 * @return an event instance representing the options button's digital signal attached to the
	 *     given loop.
	 */
	public Trigger LeftSwitch() {
		return button(Button.LeftSwitch.value);
	}

	/**
	 * Constructs an event instance around the options button's digital signal.
	 *
	 * @return an event instance representing the options button's digital signal attached to the
	 *     given loop.
	 */
	public Trigger LeftMidSwitch() {
		return button(Button.LeftMidSwitch.value);
	}

	/**
	 * Constructs an event instance around the options button's digital signal.
	 *
	 * @return an event instance representing the options button's digital signal attached to the
	 *     given loop.
	 */
	public Trigger RightMidSwitch() {
		return button(Button.RightMidSwitch.value);
	}

	/**
	 * Constructs an event instance around the options button's digital signal.
	 *
	 * @return an event instance representing the options button's digital signal attached to the
	 *     given loop.
	 */
	public Trigger RightSwitch() {
		return button(Button.RightSwitch.value);
	}

	/** Represents a digital button on a PS5Controller. */
	public enum Button {
		LeftBlue(1),
		RightYellow(2),
		DownYellow(3),
		UpBlue(4),
		LeftSwitch(9),
		LeftMidSwitch(10),
		RightMidSwitch(11),
		RightSwitch(12);

		/** Button value. */
		public final int value;

		Button(int index) {
			this.value = index;
		}
	}
}
