package com.brasCO.snek;

import com.codeforall.simplegraphics.pictures.Picture;

public class Food {

    private Position position;
    private Picture picture;
    private Grid grid;
    private String path = "images//food/red_pill.png";

    public Food(Grid grid) {
        this.grid = grid;
        getRandomMovement();
        picture = new Picture(grid.colToX(position.getCol()), grid.rowToY(position.getRow()), path);
        picture.draw();
    }

    private void getRandomMovement() {
        do {int randomCol = (int) (Math.random() * grid.getCols());
            int randomRow = (int) (Math.random() * grid.getRows());
            position = new Position(randomCol, randomRow);

        } while (isBad());
    }

    public boolean isBad() {
        return (position.getCol() == 0 || position.getCol() == grid.getCols() - 1) && (position.getRow() == 0 || position.getRow() == grid.getRows() - 1);

    }

    public Position getPosition() {
        return position;
    }

    public void respawn() {
        getRandomMovement();
        picture.translate(grid.colToX(position.getCol()) - picture.getX(), grid.rowToY(position.getRow()) - picture.getY());
    }

    public void delete() {
        picture.delete();
    }
}
