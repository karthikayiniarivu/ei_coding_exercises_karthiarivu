package core;

import util.LoggerUtil;

public class WeekendRoutine extends DailyRoutine {

    @Override
    protected void wakeUpAlarm() {
        LoggerUtil.log("Alarm set for 9:00 AM (sleep in 😴)");
    }

    @Override
    protected void controlAC() {
        LoggerUtil.log("AC turned on, set to 24°C");
    }

    @Override
    protected void controlLights() {
        LoggerUtil.log("Bedroom lights dimmed for relaxation 🛌");
    }

    @Override
    protected void controlBlinds() {
        LoggerUtil.log("Blinds partially opened for gentle sunlight 🌤️");
    }

    @Override
    protected void playMusicOrNews() {
        LoggerUtil.log("Playing relaxing jazz music 🎶");
    }

    @Override
    protected void controlSecuritySystem() {
        LoggerUtil.log("Security system set to normal mode 🔒");
    }
}
