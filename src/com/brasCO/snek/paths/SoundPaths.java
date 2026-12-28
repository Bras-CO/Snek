package com.brasCO.snek.paths;

public enum SoundPaths {
    BACK_SOUND("back_sound", "Effect"),
    MENU_CONFIRM("menu_confirm", "Effect"),
    MENU_SELECTING("menu_selecting", "Effect"),
    MENU_MUSIC("snek_menu", "Music"),
    GAME_SOUNDTRACK("snek_soundtrack", "Music");

    private final String soundPath;
    private final String soundType;

    SoundPaths(String soundPath, String soundType) {
        this.soundPath = soundPath;
        this.soundType = soundType;
    }

    public String getSoundPath() {
        return soundPath;
    }

    public String getSoundType() {
        return soundType;
    }
}
