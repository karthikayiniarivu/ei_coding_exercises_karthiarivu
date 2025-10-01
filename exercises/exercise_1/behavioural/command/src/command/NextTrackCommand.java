package command;

import core.MusicPlayer;
import util.LoggerUtil;

public class NextTrackCommand implements Command {
    private final MusicPlayer player;

    public NextTrackCommand(MusicPlayer player) {
        this.player = player;
    }

    @Override
    public void execute() {
        LoggerUtil.log("Executing NextTrackCommand");
        player.nextTrack();
    }
}
