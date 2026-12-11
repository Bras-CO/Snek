package com.brasCO.snek;

public class Position {

    private final int col;
    private final int row;

    public Position(int col, int row) {
        this.col = col;
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public int getRow() {
        return row;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Position)) {
            return false;
        }
        return getCol() == ((Position) obj).getCol() &&
                getRow() == ((Position) obj).getRow();
    }
}
