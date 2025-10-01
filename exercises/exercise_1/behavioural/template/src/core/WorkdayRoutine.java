package core;

import util.LoggerUtil;

public class WorkdayRoutine extends DailyRoutine {

    @Override
    protected void wakeUpAlarm() {
        LoggerUtil.log("Alarm set for 6:00 AM ⏰");
    }

    @Override
    protected void controlAC() {
        LoggerUtil.log("AC turned on, set to 22°C");
    }

    @Override
    protected void controlLights() {
        LoggerUtil.log("Living room and kitchen lights ON at full brightness 💡");
    }

    @Override
    protected void controlBlinds() {
        LoggerUtil.log("Blinds opened for morning sunlight 🌞");
    }

    @Override
    protected void playMusicOrNews() {
        LoggerUtil.log("Playing morning news 📰");
    }

    @Override
    protected void controlSecuritySystem() {
        LoggerUtil.log("Security system set to normal mode 🔒");
    }
}
