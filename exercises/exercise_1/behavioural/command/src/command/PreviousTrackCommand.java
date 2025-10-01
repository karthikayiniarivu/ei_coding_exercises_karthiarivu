package command;

import core.MusicPlayer;
import util.LoggerUtil;

public class PreviousTrackCommand implements Command {
    private final MusicPlayer player;

    public PreviousTrackCommand(MusicPlayer player) {
        this.player = player;
    }

    @Override
    public void execute() {
        LoggerUtil.log("Executing PreviousTrackCommand");
        player.previousTrack();
    }
}
