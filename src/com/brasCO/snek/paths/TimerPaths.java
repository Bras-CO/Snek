package com.brasCO.snek.paths;

public enum TimerPaths {
    MAIZE_TIMER_0("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_00.png"),
    MAIZE_TIMER_1("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_01.png"),
    MAIZE_TIMER_2("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_02.png"),
    MAIZE_TIMER_3("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_03.png"),
    MAIZE_TIMER_4("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_04.png"),
    MAIZE_TIMER_5("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_05.png"),
    MAIZE_TIMER_6("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_06.png"),
    MAIZE_TIMER_7("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_07.png"),
    MAIZE_TIMER_8("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_08.png"),
    MAIZE_TIMER_9("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_09.png"),
    MAIZE_TIMER_FULL("images/hud/snake_hud_assets/timer/overlay_80px/maize_timer_10.png");

    private final String path;

    TimerPaths(String path) {
        this.path = path;
    }

    public String getImagePath() {
        return path;
    }
}
