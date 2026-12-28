package com.brasCO.snek.paths;

public enum SnakeSprites {
    BODY_HORIZONTAL("images/snake/body_horizontal.png"),
    BODY_VERTICAL("images/snake/body_vertical.png"),
    CORNER_DOWN_LEFT("images/snake/corner_down_left.png"),
    CORNER_LEFT_UP("images/snake/corner_left_up.png"),
    CORNER_RIGHT_DOWN("images/snake/corner_right_down.png"),
    CORNER_UP_RIGHT("images/snake/corner_up_right.png"),
    HEAD_DOWN("images/snake/head_down.png"),
    HEAD_LEFT("images/snake/head_left.png"),
    HEAD_RIGHT("images/snake/head_right.png"),
    HEAD_UP("images/snake/head_up.png"),
    TAIL_DOWN("images/snake/tail_down.png"),
    TAIL_LEFT("images/snake/tail_left.png"),
    TAIL_RIGHT("images/snake/tail_right.png"),
    TAIL_UP("images/snake/tail_up.png");

    private String picPath;

    SnakeSprites(String picPath) {
        this.picPath = picPath;
    }

    public String getPicPath() {
        return picPath;
    }
}
