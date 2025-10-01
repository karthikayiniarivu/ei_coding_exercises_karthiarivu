import core.*;
import util.LoggerUtil;

public class Main {
    public static void main(String[] args) {
        try {
            DailyRoutine routine;

            LoggerUtil.log("=== Workday Routine ===");
            routine = new WorkdayRoutine();
            routine.executeRoutine();

            LoggerUtil.log("=== Weekend Routine ===");
            routine = new WeekendRoutine();
            routine.executeRoutine();

            LoggerUtil.log("=== Vacation Routine ===");
            routine = new VacationRoutine();
            routine.executeRoutine();

        } catch (Exception e) {
            LoggerUtil.error("Routine execution failed", e);
        }
    }
}
