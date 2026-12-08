# "Where is it?" -- Find answer here :)

## Auton

### Pedro Pathing
- Use visualizer: https://visualizer.pedropathing.com/
- \+ Ivy and Export it
- TeamCode/src/main/java/org/firstinspires/ftc/teamcode/auton/pedro

*NEW: Create Bezier Curve with "Control Point" button in Pedro Visualizer!!!!!!

### Tuning for PedroPathing

TeamCode/src/main/java/org/firstinspires/ftc/teamcode/pedro/Tuning.java

- https://pedropathing.com/docs/pathing/tuning/localization/two-wheel
- **Auto Tune:** http://192.168.43.1:10158/
- **Good Video:** https://youtu.be/YSukggRAsm4

### Time Based _For first comp_
TeamCode/src/main/java/org/firstinspires/ftc/teamcode/auton/timebased

### Time Based _For simple actions_
**- KEY DIRECTORY:** TeamCode/src/main/java/org/firstinspires/ftc/teamcode/auton/timebased
- [Move](./auton/timebased/move.java)


### Key Methods
TeamCode/src/main/java/org/firstinspires/ftc/teamcode/auton/AutonMethods.kt

- [Auton Methods](./auton/AutonMethods.kt)

## Definitions - CONFIG**
TeamCode/src/main/java/org/firstinspires/ftc/teamcode/utilities/CONFIG.java

## Sorting balls using cam + detector
[BallDeterminer.java](subsystems/BallDeterminer.java)
- **_In HSV:_** [HSV Converter](https://colordesigner.io/convert/hsvtorgb
- **HSV** - a color format (like RGB)
  - Hue/Saturation/Value
- Line 50 is where the program determines color out of blue, red, yellow

## Controlling the bot

### Controling bot: teleop.java

- Type `gamepad1.` >> **controls will popup**

### Connecting to Robot

1. Gradle Sync
2. Gradle Build
---
3. Connect to WIFI
- 15887-RC
- FTCTitaniumA15887!

4. Connect to host IP
- `adb connect 192.168.43.1`
- Should appear in devices list in Android Studio

### Disconnecting from Robot

`adb disconnect`

**_OTHER_**
- Dot method
