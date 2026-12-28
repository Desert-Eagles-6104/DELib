package frc.DELib26.subsystems.motorSubsystems.commands;

import frc.DELib26.subsystems.motorSubsystems.motorBase.MotorSubsystemTalon;
import org.wpilib.command2.InstantCommand;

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
