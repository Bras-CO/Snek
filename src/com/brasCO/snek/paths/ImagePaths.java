package com.brasCO.snek.paths;

public enum ImagePaths {
    MENU("images/menus/menu.png"),
    SOUNDS("images/menus/sounds.png"),
    HIGHSCORES("images/menus/highscores.png"),
    HOW_TO_PLAY("images/menus/howtoplay.png"),
    CREDITS("images/menus/credits.png"),
    PRESS_ESC("images/effects/snake_extra_effects/overlays/press_esc.png"),
    GAME_OVER("images/effects/snake_extra_effects/overlays/game_over_overlay.png"),
    ARROW("images/effects/snake_extra_effects/overlays/arrow.png"),
    ARENA("images/menus/arena1.png"),
    CACAO("images/food/cacao.png"),
    RED_PILL("images/food/red_pill.png");

    private final String path;

    ImagePaths(String path) {
        this.path = path;
    }

    public String getImagePath() {
        return path;
    }
}
