package com.brasCO.snek.paths;

public enum ImagePaths {
    MENU("images/menus/menu.png"),
    SOUNDS("images/menus/sounds.png"),
    HIGHSCORES("images/menus/highscores.png"),
    HOW_TO_PLAY("images/menus/howtoplay.png"),
    CREDITS("images/menus/credits.png"),
    PRESS_ESC("images/menus/press_esc.png"),
    GAME_OVER("images/menus/game_over_overlay.png"),
    ARROW("images/menus/arrow.png"),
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
