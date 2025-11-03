// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package frc.robot.subsystems;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig;

import edu.wpi.first.hal.FRCNetComm.tResourceType;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class DriveBaseSubsystemBase extends SubsystemBase {


SparkMax leftFront = new SparkMax(Constants.DriveConstants.leftFrontCAN, MotorType.kBrushed);
SparkMax leftBack = new SparkMax(Constants.DriveConstants.leftFrontCAN, MotorType.kBrushed);
SparkMax rightFront = new SparkMax(Constants.DriveConstants.leftFrontCAN, MotorType.kBrushed);
SparkMax rightBack = new SparkMax(Constants.DriveConstants.leftFrontCAN, MotorType.kBrushed);

SparkMaxConfig leftFrontConfig = new SparkMaxConfig();
SparkMaxConfig leftBackConfig = new SparkMaxConfig();
SparkMaxConfig rightFrontConfig = new SparkMaxConfig();
SparkMaxConfig rightBackConfig = new SparkMaxConfig();

DifferentialDrive differentialDrive = new DifferentialDrive(leftFront, rightFront);

/** Creates a new DriveBaseSubsystemBase. */
public DriveBaseSubsystemBase() {
  leftFrontConfig.idleMode(IdleMode.kBrake).smartCurrentLimit(40);
  leftBackConfig.idleMode(IdleMode.kBrake).follow(Constants.DriveConstants.leftFrontCAN);
  rightFrontConfig.idleMode(IdleMode.kBrake).inverted(true);
  rightBackConfig.idleMode(IdleMode.kBrake).follow(Constants.DriveConstants.rightFrontCAN);

  //gotta do differential drive soon 

  leftBack.configure(leftFrontConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  leftBack.configure(leftBackConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  rightFront.configure(rightFrontConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  rightBack.configure(rightBackConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

}

public void driveTank(double leftSpeed, double rightSpeed) {
  leftFront.set(leftSpeed);
  rightFront.set(rightSpeed);
}

public void driveArcade(double forwardSpeed, double turnSpeed) {
  leftFront.set(forwardSpeed + turnSpeed);
  rightFront.set(forwardSpeed - turnSpeed);
}

public void driveArcadeWithDD(double forwardSpeed, double turnSpeed) {
  differentialDrive.arcadeDrive(forwardSpeed, turnSpeed, true);
}

public double deadband(double value) {
if(Math.abs(value) <= .1){
  return 0;
}
return value;
}
@Override
public void periodic() {
  // This method will be called once per scheduler run
}
}