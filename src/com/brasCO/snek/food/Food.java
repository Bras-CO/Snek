package com.brasCO.snek.food;

import com.brasCO.snek.movement.Position;
import com.brasCO.snek.ui.Grid;
import com.codeforall.simplegraphics.pictures.Picture;

import java.util.LinkedList;

public abstract class Food {

    private Position position;
    private final Picture picture;
    private final Grid grid;
    private final FoodType foodType;

    private final long timeBorn;
    private final int durationMS;

    public Food(Grid grid, LinkedList<Position> occupiedPositions, FoodType foodType, int durationMS) {
        this.grid = grid;
        this.foodType = foodType;
        getRandomMovement(occupiedPositions);
        picture = new Picture(grid.colToX(position.getCol()), grid.rowToY(position.getRow()), foodType.getImagepath());
        picture.draw();
        timeBorn = System.currentTimeMillis();
        this.durationMS = durationMS;
    }

    public int getPoints() {
        return foodType.getPoints();
    }

    private void getRandomMovement(LinkedList<Position> occupiedPositions) {
        do {int randomCol = (int) (Math.random() * grid.getCols());
            int randomRow = (int) (Math.random() * grid.getRows());
            position = new Position(randomCol, randomRow);

        } while (isBad(occupiedPositions));
    }

    public boolean isBad(LinkedList<Position> occupiedPositions) {
        return (position.getCol() == 0 || position.getCol() == grid.getCols() - 1) && (position.getRow() == 0 || position.getRow() == grid.getRows() - 1) || (occupiedPositions.contains(position));

    }

    public Position getPosition() {
        return position;
    }

    public void respawn(LinkedList<Position> occupiedPositions) {
        getRandomMovement(occupiedPositions);
        picture.translate(grid.colToX(position.getCol()) - picture.getX(), grid.rowToY(position.getRow()) - picture.getY());

    }

    public long getTimeLeft() {
        return durationMS - (System.currentTimeMillis() - timeBorn);
    }

    public boolean timeExpired() {
        long timeAlive = System.currentTimeMillis() - timeBorn;
        return timeAlive >= durationMS;
    }

    protected int getFoodX() {
        return picture.getX();
    }

    protected int getFoodY() {
        return picture.getY();
    }

    public void updateTimerPath(){}

    public void delete() {
        picture.delete();
    }
}
