package com.brasCO.snek;

import com.codeforall.simplegraphics.pictures.Picture;

public class Food {

    private Position position;
    private Picture picture;
    private Grid grid;
    private Snake snake;

    public Food(Grid grid) {
        this.grid = grid;
    }

    public Position getPosition() {
        return position;
    }

    public void spawn() {
        int randomCol = (int) (Math.random() * grid.getCols());
        int randomRow = (int) (Math.random() * grid.getRows());
        position = new Position(randomCol, randomRow);
        picture = new Picture(grid.colToX(randomCol), grid.rowToY(randomRow), "images/snake_food.png");
        picture.draw();


    }

    public void respawn() {
        picture.delete();
        spawn();
        System.out.println("Yum!");
    }

    public void delete() {
        picture.delete();
    }
}
