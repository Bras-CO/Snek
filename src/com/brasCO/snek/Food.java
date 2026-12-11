package com.brasCO.snek;

import com.codeforall.simplegraphics.pictures.Picture;

public class Food {

    private Position position;
    private Picture picture;
    private Grid grid;
    private Snake snake;
    private String path = "images/snake_food.png";

    public Food(Grid grid) {
        this.grid = grid;
        getRandomMovement();
        picture = new Picture(grid.colToX(position.getCol()), grid.rowToY(position.getRow()), path);
        picture.draw();
    }

    private void getRandomMovement() {
        int randomCol = (int) (Math.random() * grid.getCols());
        int randomRow = (int) (Math.random() * grid.getRows());
        position = new Position(randomCol, randomRow);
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
