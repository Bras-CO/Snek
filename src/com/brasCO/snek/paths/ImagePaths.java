package com.brasCO.snek.paths;

public enum ImagePaths {
    MENU("images/menus/menu.png"),
    SOUNDS("images/menus/sounds.png"),
    HIGHSCORES("images/menus/highscores.png"),
    HOW_TO_PLAY("images/menus/howtoplay.png"),
    CREDITS("images/menus/credits.png"),
    PRESS_ESC("images/effects/overlays/press_esc.png"),
    GAME_OVER("images/effects/overlays/game_over_overlay.png"),
    ARROW("images/effects/overlays/arrow.png"),
    ARENA("images/menus/arena1.png"),
    CACAO("images/food/cacao_2.png"),
    CHILLI_PEPPER("images/food/chilli_pepper.png"),
    MAIZE("images/food/golden_maize.png"),
    SCORE_HUD("images/hud/snake_hud_assets/score/score_hud.png");

    private final String path;

    ImagePaths(String path) {
        this.path = path;
    }

    public String getImagePath() {
        return path;
    }
}
