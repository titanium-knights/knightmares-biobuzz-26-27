package org.firstinspires.ftc.teamcode.macros

import com.qualcomm.robotcore.util.ElapsedTime
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.subsystems.BallSorter
import org.firstinspires.ftc.teamcode.subsystems.Intake
import org.firstinspires.ftc.teamcode.subsystems.Shooters

class ScoreMacro(
    private val telemetry: Telemetry,
    private val shooters: Shooters,
    private val intake: Intake,
    private val gates: BallSorter
) {
    private var state = State.IDLE
    private val timer = ElapsedTime()

    private enum class State {
        IDLE, SPINNING_UP, SHOOTING, PUSHING
    }

    companion object {
        private const val SPIN_UP_TIME_SEC = 2
        private const val PUSH_TIME_SEC = 0.3
    }
//
//    fun start() {
//
//    }

    fun update(pressed: Boolean) {
        if (pressed) {
            when (state) {
                State.IDLE, State.PUSHING -> {
                    shooters.shootSmall()
                    timer.reset()
                    state = State.SPINNING_UP
                }
                State.SPINNING_UP -> {
                    shooters.shootSmall()
                    if (timer.seconds() >= SPIN_UP_TIME_SEC) {
                        intake.intakeRun()
                        gates.routePollen()
                        state = State.SHOOTING
                    }
                }
                State.SHOOTING -> {
                    shooters.shootSmall()
                    intake.intakeRun()
                    gates.routePollen()
                }
            }
        } else {
            when (state) {
                State.SPINNING_UP, State.SHOOTING -> {
                    shooters.shootSmall()
                    intake.intakeRun()
                    gates.pushPollen()
                    timer.reset()
                    state = State.PUSHING
                }
                State.PUSHING -> {
                    shooters.shootSmall()
                    intake.intakeRun()
                    gates.pushPollen()
                    if (timer.seconds() >= PUSH_TIME_SEC) {
                        gates.stopPollen()
                        state = State.IDLE
                    }
                }
                State.IDLE -> {
                    shooters.stopSmall()
                    intake.intakeStop()
                    gates.stopPollen()
                }
            }
        }
    }
}

