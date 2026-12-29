package com.brasCO.snek.movement;

import com.codeforall.simplegraphics.keyboard.KeyboardEvent;

public enum Direction {
    UP(0, -1, KeyboardEvent.KEY_UP),
    DOWN(0, +1, KeyboardEvent.KEY_DOWN),
    LEFT(-1, 0, KeyboardEvent.KEY_LEFT),
    RIGHT(+1, 0, KeyboardEvent.KEY_RIGHT);


    private final int col;
    private final int row;
    private final int key;

    Direction (int col, int row, int key) {
        this.col = col;
        this.row = row;
        this.key = key;
    }

    public Direction opposite() {
        switch (this) {
            case UP -> {
                return DOWN;
            }
            case DOWN -> {
                return UP;
            }
            case LEFT -> {
                return RIGHT;
            }
            default -> {
                return LEFT;
            }
        }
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
