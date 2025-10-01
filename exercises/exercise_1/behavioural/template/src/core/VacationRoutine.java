package core;

import util.LoggerUtil;

public class VacationRoutine extends DailyRoutine {

    @Override
    protected void wakeUpAlarm() {
        LoggerUtil.log("No alarm today 🌴");
    }

    @Override
    protected void controlAC() {
        LoggerUtil.log("AC turned off (eco mode 18°C) 🌱");
    }

    @Override
    protected void controlLights() {
        LoggerUtil.log("All lights OFF 💡");
    }

    @Override
    protected void controlBlinds() {
        LoggerUtil.log("Blinds closed for security 🏠");
    }

    @Override
    protected void playMusicOrNews() {
        LoggerUtil.log("No music played. Home in vacation mode 🎧❌");
    }

    @Override
    protected void controlSecuritySystem() {
        LoggerUtil.log("Security system armed for vacation mode 🛡️");
    }
}
