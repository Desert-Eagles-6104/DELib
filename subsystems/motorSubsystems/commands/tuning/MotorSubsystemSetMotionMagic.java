package frc.DELib26.subsystems.motorSubsystems.commands.tuning;

import com.ctre.phoenix6.configs.MotionMagicConfigs;
import frc.DELib26.subsystems.motorSubsystems.motorBase.MotorSubsystemTalon;
import org.wpilib.command2.InstantCommand;

import java.util.function.Supplier;

public class MotorSubsystemSetMotionMagic extends InstantCommand{
	public MotorSubsystemSetMotionMagic(MotorSubsystemTalon motorSubsystem, Supplier<MotionMagicConfigs> config) {
		super(
			() -> motorSubsystem.setConfig(
				motorSubsystem.configuration.master
					.getTalonFXConfig()
						.withMotionMagic(
							config.get()
						)
			)
		);
	}
}
