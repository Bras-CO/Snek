package com.brasCO.snek.ui;

import com.brasCO.snek.paths.ImagePaths;
import com.codeforall.simplegraphics.graphics.Color;
import com.codeforall.simplegraphics.graphics.Text;
import com.codeforall.simplegraphics.pictures.Picture;

public class ScoreHUD {

    private Picture picture;
    private Text text;

    private static final int PLAQUE_X = 1440;
    private static final int PLAQUE_Y = 8;
    private static final int TEXT_X = 1663;
    private static final int TEXT_Y = 44;
    private static final int[] GROW_SIZE = {40, 14};
    private static final int[] TEXT_COLOR = {255, 225, 138};

    public void draw() {
        picture = new Picture(PLAQUE_X, PLAQUE_Y, ImagePaths.SCORE_HUD.getImagePath());
        picture.draw();
        text = new Text(TEXT_X, TEXT_Y, "00000000");
        text.draw();
        text.grow(GROW_SIZE[0], GROW_SIZE[1]);
        text.setColor(new Color(TEXT_COLOR[0], TEXT_COLOR[1], TEXT_COLOR[2]));
    }

    public void update(int points) {
        text.setText(String.format("%08d", points));
    }

    public void delete() {
        picture.delete();
        text.delete();
    }
}
