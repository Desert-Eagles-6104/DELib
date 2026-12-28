package frc.DELib26.bindings;

import org.wpilib.command2.PrintCommand;
import org.wpilib.command2.button.CommandGamepad;
import org.wpilib.command2.button.Trigger;

/**
 * Prints a line to the console whenever any controller input is pressed.
 * Neutral names are used so it works for Xbox and PlayStation.
 */
public final class ControllerDiagnosticsBindings extends Bindings {
	private final CommandGamepad c;

	public ControllerDiagnosticsBindings(CommandGamepad controller) {
		this.c = controller;
	}

	private static void on(Trigger t, String name) {
		t.onTrue(new PrintCommand("[ControllerTest] " + name));
	}

	@Override
	protected void binding() {
		// Face buttons (position-based)
		on(c.faceLeft(), "FACE LEFT (Xbox=X,  PS=Square)");
		on(c.faceRight(), "FACE RIGHT (Xbox=B,  PS=Circle)");
		on(c.faceUp(), "FACE TOP (Xbox=Y,  PS=Triangle)");
		on(c.faceDown(), "FACE BOTTOM (Xbox=A,  PS=Cross)");

		// D-Pad
		Trigger up = c.dpadUp();
		Trigger down = c.dpadDown();
		Trigger left = c.dpadLeft();
		Trigger right = c.dpadRight();

		// Cardinal directions
		on(up.and(left.negate()).and(right.negate()), "DPAD UP");
		on(right.and(up.negate()).and(down.negate()), "DPAD RIGHT");
		on(down.and(left.negate()).and(right.negate()), "DPAD DOWN");
		on(left.and(up.negate()).and(down.negate()), "DPAD LEFT");

		// Diagonal directions
		on(up.and(right), "DPAD UP-RIGHT");
		on(down.and(right), "DPAD DOWN-RIGHT");
		on(down.and(left), "DPAD DOWN-LEFT");
		on(up.and(left), "DPAD UP-LEFT");

		// Center
		on(up.or(down).or(left).or(right).negate(), "DPAD CENTER");

		// Bumpers
		on(c.leftBumper(), "LEFT BUMPER  (LB / L1)");
		on(c.rightBumper(), "RIGHT BUMPER (RB / R1)");

		// Stick presses
		on(c.leftStick(), "LEFT STICK PRESS (L3)");
		on(c.rightStick(), "RIGHT STICK PRESS (R3)");

		// System / menu buttons
		on(c.back(), "VIEW (Xbox View / PS Create)");
		on(c.start(), "MENU (Xbox Menu / PS Options)");

		// Triggers as digital (axis-threshold helpers; default 0.5)
		on(c.leftTrigger(), "LEFT TRIGGER (>0.5) (LT / L2)");
		on(c.rightTrigger(), "RIGHT TRIGGER (>0.5) (RT / R2)");
	}
}
