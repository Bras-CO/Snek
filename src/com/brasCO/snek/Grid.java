package com.brasCO.snek;

import com.codeforall.simplegraphics.graphics.Color;
import com.codeforall.simplegraphics.graphics.Rectangle;

public class Grid {

    private static final int PADDING = 15;
    private static final int WIDTH = 1920;
    private static final int HEIGHT = 1080;

    private static final int CELLSIZE = 60;
    private int col;
    private int row;

    public Grid() {
        this.col = (WIDTH - PADDING * 2) / CELLSIZE;
        this.row = (HEIGHT - PADDING * 2) / CELLSIZE;
    }

    public int getCellSize() {
        return CELLSIZE;
    }

    public int getCols() {
        return col;
    }

    public int getRows() {
        return row;
    }

    public static int getPadding() {
        return PADDING;
    }

    public int colToX(int col) {
        return PADDING + CELLSIZE * col;
    }

    public int rowToY(int row) {
        return PADDING + CELLSIZE * row;
    }

    public void drawBoard() {
        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                Rectangle board = new Rectangle(PADDING + (i * getCellSize()), PADDING + (j * getCellSize()), CELLSIZE, CELLSIZE);
                Color retroColour1 = new Color(238, 228, 190);
                Color retroColour2 = new Color(228, 216, 190);
                if ((i + j) % 2 == 0) {
                    board.setColor(retroColour1);
                    board.fill();
                }   else {
                    board.setColor(retroColour2);
                    board.fill();
                }



            }

        }
    }

//    public void startGrid() {
//        Rectangle fullGrid = new Rectangle(PADDING, PADDING, cols * CELLSIZE, rows * CELLSIZE);
//        fullGrid.draw();
//    }
}
