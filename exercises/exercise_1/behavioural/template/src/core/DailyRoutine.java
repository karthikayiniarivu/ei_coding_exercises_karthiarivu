package core;

import util.LoggerUtil;

public abstract class DailyRoutine {

    public final void executeRoutine() {
        wakeUpAlarm();
        controlAC();
        controlLights();
        controlBlinds();
        startCoffeeMachine();
        playMusicOrNews();
        controlSecuritySystem();
        sendNotifications();
    }

    protected abstract void wakeUpAlarm();
    protected abstract void controlAC();
    protected abstract void controlLights();
    protected abstract void controlBlinds();
    protected abstract void playMusicOrNews();
    protected abstract void controlSecuritySystem();

    protected void startCoffeeMachine() {
        LoggerUtil.log("Coffee machine started ☕");
    }

    protected void sendNotifications() {
        LoggerUtil.log("Notifications sent to devices 📱");
    }
}
