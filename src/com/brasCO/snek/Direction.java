package com.brasCO.snek;

import com.codeforall.simplegraphics.keyboard.KeyboardEvent;

public enum Direction {
    UP(0, -1, KeyboardEvent.KEY_UP, "images/snake/head_up.png"),
    DOWN(0, +1, KeyboardEvent.KEY_DOWN, "images/snake/head_down.png"),
    LEFT(-1, 0, KeyboardEvent.KEY_LEFT, "images/snake/head_left.png"),
    RIGHT(+1, 0, KeyboardEvent.KEY_RIGHT, "images/snake/head_right.png");


    private final int col;
    private final int row;
    private final int key;
    private final String picPath;

    Direction (int col, int row, int key, String picPath) {
        this.col = col;
        this.row = row;
        this.key = key;
        this.picPath = picPath;
    }

    public String getPicPath() {
        return picPath;
    }

    public int getKey() {
        return key;
    }

    public int getCol() {
        return col;
    }

    public int getRow() {
        return row;
    }
}
