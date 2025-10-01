package command;

import core.MusicPlayer;
import util.LoggerUtil;

public class PauseCommand implements Command {
    private final MusicPlayer player;

    public PauseCommand(MusicPlayer player) {
        this.player = player;
    }

    @Override
    public void execute() {
        LoggerUtil.log("Executing PauseCommand");
        player.pause();
    }
}
