package frc.DELib26.subsystems.motorSubsystems.commands;

import org.wpilib.command2.InstantCommand;
import frc.DELib26.subsystems.motorSubsystems.motorBase.MotorSubsystemTalon;

public class MotorSubsystemDisableMotors<T extends MotorSubsystemTalon> extends InstantCommand {
	private T motorSubsystem;

	public MotorSubsystemDisableMotors(T motorSubsystem) {
		this.motorSubsystem = motorSubsystem;
		addRequirements(motorSubsystem);
	}

	@Override
	public void initialize() {
		this.motorSubsystem.disableMotors();
	}
}
