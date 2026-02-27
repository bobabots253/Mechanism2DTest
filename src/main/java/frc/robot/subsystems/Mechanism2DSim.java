package frc.robot.subsystems;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import edu.wpi.first.wpilibj.smartdashboard.Mechanism2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismLigament2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismRoot2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj.util.Color8Bit;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Mechanism2DSim extends SubsystemBase{
  private double EndEffectorAppliedVolts = 0.0;
  private final MechanismLigament2d m_roller;
  private final MechanismLigament2d m_flywheel;

  public Mechanism2DSim() {
    
    Mechanism2d eEmech = new Mechanism2d(10, 10, new Color8Bit(Color.kAntiqueWhite));
    MechanismRoot2d root = eEmech.getRoot("endEffector", 5, 5);
    m_roller =
        root.append(new MechanismLigament2d("roller", 1, 90, 20, new Color8Bit(Color.kOrange)));
    m_flywheel =
        m_roller.append(
            new MechanismLigament2d("roller", 0.5, 180, 10, new Color8Bit(Color.kGreen)));

    SmartDashboard.putData("EndEffectorMech2D", eEmech);
  }

  
 
  public void setEndEffectorOpenLoop() {
    for (int i = 0; i < 1000000; i++) {
      m_flywheel.setAngle(i / 1000);
    }
    System.out.println("Gorbox");
  }

  public Command setOpenLoop() {
    return runOnce(()-> setEndEffectorOpenLoop());
  }
}