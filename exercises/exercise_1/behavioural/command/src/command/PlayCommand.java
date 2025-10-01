package command;

import core.MusicPlayer;
import util.LoggerUtil;

public class PlayCommand implements Command {
    private final MusicPlayer player;

    public PlayCommand(MusicPlayer player) {
        this.player = player;
    }

    @Override
    public void execute() {
        LoggerUtil.log("Executing PlayCommand");
        player.play();
    }
}
