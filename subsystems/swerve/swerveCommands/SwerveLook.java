package frc.DELib26.subsystems.swerve.swerveCommands;

import frc.DELib26.subsystems.swerve.SwerveSubsystem;
import org.wpilib.command2.Command;
public class SwerveLook extends Command {

	private final SwerveSubsystem swerve;

	public SwerveLook(SwerveSubsystem swerve) {
		this.swerve = swerve;
		this.addRequirements(swerve);
	}

	@Override
	public void execute() {
		this.swerve.xLock();
	}

}
