package org.firstinspires.ftc.teamcode.auton

import com.pedropathing.ivy.Command
import com.pedropathing.ivy.behaviors.EndCondition
import com.pedropathing.ivy.commands.Commands.*
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import org.firstinspires.ftc.teamcode.config.Config
import org.firstinspires.ftc.teamcode.utilities.SubsystemManager
import java.util.function.BooleanSupplier
import java.util.function.Consumer

open class PedroAuton : LinearOpMode() {
    public lateinit var subsystemManager: SubsystemManager

    @JvmField
    public var runShooter: Command = instant(Runnable { subsystemManager.shooters.shootSmall() })

    @JvmField
    public var runShooterSlower: Command = instant(Runnable { subsystemManager.shooters.shootSmall(
        Config.SMALL_SHOOTER_RPM - 20) })

    @JvmField
    var runIntake: Command = instant(Runnable { subsystemManager.intake.intakeRun() })

    @JvmField
    public var openPollen: Command = instant(Runnable { subsystemManager.ballSorter.openGate() })

    @JvmField
    var pushPollen: Command = instant(Runnable { subsystemManager.ballSorter.pushPollen() })

    @JvmField
    var stopPollen: Command = instant(Runnable { subsystemManager.ballSorter.closeGate() })

    @JvmField
    var stopShooter: Command = instant(Runnable { subsystemManager.shooters.stopSmall() })

    @JvmField
    var stopIntake: Command = instant(Runnable { subsystemManager.intake.intakeStop() })

    @JvmField
    var routePollen: Command = instant(Runnable { subsystemManager.ballSorter.routePollenButKeepGateClosed() })

    @JvmField
    var flowerBarDown: Command = instant(Runnable { subsystemManager.flowerPlunger.lower() })

    @JvmField
    var flowerBarUp: Command = instant(Runnable { subsystemManager.flowerPlunger.raise() })

    @JvmField
    var revIntake: Command = instant(Runnable { subsystemManager.intake.intakeReversed() })


    override fun runOpMode() {
        subsystemManager = SubsystemManager(hardwareMap, telemetry)

        subsystemManager.ballSorter.stepAside()
        subsystemManager.ballSorter.closeGate()
    }

    companion object {
//        var raiseArm: Command? = Command.build()
//            .setStart(Runnable { pidController.setTarget(RAISED_ARM_POSITION) })
//            .setExecute(Runnable {
//                armMotor.setPower(pidController.calculate(armMotor.getCurrentPosition()))
//            })
//            .setDone(BooleanSupplier { Math.abs(pidController.getTarget() - armMotor.getCurrentPosition()) < 10 })
//            .setEnd(Consumer { endCondition: EndCondition? -> armMotor.setPower(0) })
//            .requiring(armMotor)
    }

}