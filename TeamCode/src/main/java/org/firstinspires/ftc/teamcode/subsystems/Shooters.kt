package org.firstinspires.ftc.teamcode.subsystems

import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.PIDCoefficients
import com.qualcomm.robotcore.hardware.PIDFCoefficients
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import org.firstinspires.ftc.teamcode.config.Config


class Shooters(hmap: HardwareMap, private val telemetry: Telemetry) {
    private var smallShooter: DcMotorEx = hmap.get(DcMotorEx::class.java, Config.SMALL_SHOOTER)
    private var largeShooter: DcMotorEx = hmap.get(DcMotorEx::class.java, Config.LARGE_SHOOTER)

    var smallPIDFOriginal: PIDFCoefficients
    var smallPIDFNew: PIDFCoefficients

    // TODO: Tune values
    var smallP: Double = 49.75
        set(value) {
            field = value
            updateSmallPIDF()
        }
    var smallI: Double = 0.75
        set(value) {
            field = value
            updateSmallPIDF()
        }
    var smallD: Double = 10.0
        set(value) {
            field = value
            updateSmallPIDF()
        }
    var smallF: Double = 9.5
        set(value) {
            field = value
            updateSmallPIDF()
        }

    init {
        smallShooter.direction = Config.SMALL_SHOOTER_DIRECTION
        smallShooter.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.FLOAT
        smallShooter.mode = DcMotor.RunMode.STOP_AND_RESET_ENCODER
        smallShooter.mode = DcMotor.RunMode.RUN_USING_ENCODER

        smallPIDFOriginal = smallShooter.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER)
        smallPIDFNew = PIDFCoefficients(smallP, smallI, smallD, smallF)
        smallShooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, smallPIDFNew)
    }

    companion object {
        const val ENCODER_TPR: Double = 28.0 // Ticks Per Revolution (6000 RPM 1:1 motor)

        fun rpmToTicks(rpm: Double): Double {
            return (rpm * ENCODER_TPR) / 60.0
        }

        fun ticksToRPM(ticks: Double): Double {
            return (ticks * 60.0) / ENCODER_TPR
        }
    }

    @JvmOverloads
    fun shootSmall(targetRPM: Double = Config.SMALL_SHOOTER_RPM) {
        smallShooter.velocity = rpmToTicks(targetRPM)
        telem(telemetry, "smallShooter", smallShooter)
    }

    fun getSmallRPM(): Double {
        return ticksToRPM(smallShooter.velocity)
    }
    fun getLargeRPM(): Double {
        return ticksToRPM(largeShooter.velocity)
    }

    fun stopSmall() {
        smallShooter.velocity = 0.0
    }

    private fun updateSmallPIDF() {
        smallPIDFNew = PIDFCoefficients(smallP, smallI, smallD, smallF)
        smallShooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, smallPIDFNew)
    }

    private fun telem(telemetry: Telemetry, label: String, shooter: DcMotorEx) {
        val ticks = shooter.velocity
        val rpm = (ticks * 60.0) / ENCODER_TPR

        telemetry.addLine("--- $label ---")
        telemetry.addData("$label Ticks/sec", "%.2f", ticks)
        telemetry.addData("$label RPM", "%.2f", rpm)
        telemetry.addData("$label Deg/sec", "%.2f", shooter.getVelocity(AngleUnit.DEGREES))
    }
}