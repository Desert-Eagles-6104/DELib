package frc.DELib26.subsystems.swerve.swerveIO;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.swerve.SwerveRequest;
import frc.DELib26.subsystems.vision.visionUtil.VisionFieldPoseEstimate;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.math.linalg.Matrix;
import org.wpilib.math.numbers.N1;
import org.wpilib.math.numbers.N3;

import java.util.function.Consumer;

public class SwerveIONoop implements SwerveIO {

	@Override
	public void updateModuleInputs(ModuleIOInputs... inputs) {}

	@Override
	public void updatePigeon2Inputs(Pigeon2IOInputs inputs) {}

	@Override
	public void registerTelemetryFunction(SwerveIOInputs inputs) {}

	@Override
	public void refreshData() {}

	@Override
	public void setSwerveState(SwerveRequest request) {}

	@Override
	public void resetRobotPose(Pose2d pose) {}

	@Override
	public void resetToParamaterizedRotation(Rotation2d rotation2d) {}

	@Override
	public void updateSimState() {}

	@Override
	public void resetRobotTranslation(Translation2d translation2d) {}

	@Override
	public void disableMotors() {}

	@Override
	public void setStandardDeviationsForState(Matrix<N3, N1> stateStdDevs) {}

	@Override
	public void addVisionMeasurement(VisionFieldPoseEstimate visionFieldPoseEstimate) {}

	@Override
	public void forEachDriveMotor(Consumer<TalonFX> consumer) {}

	@Override
	public void forEachSteerMotor(Consumer<TalonFX> consumer) {}

}
