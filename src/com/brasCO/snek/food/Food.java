package com.brasCO.snek.food;

import com.brasCO.snek.movement.Position;
import com.brasCO.snek.paths.ImagePaths;
import com.brasCO.snek.ui.Grid;
import com.codeforall.simplegraphics.pictures.Picture;

import java.util.LinkedList;

public class Food {

    private Position position;
    private Picture picture;
    private Grid grid;

    public Food(Grid grid, LinkedList<Position> occupiedPositions) {
        this.grid = grid;
        getRandomMovement(occupiedPositions);
        picture = new Picture(grid.colToX(position.getCol()), grid.rowToY(position.getRow()), ImagePaths.CACAO.getImagePath());
        picture.draw();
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

    public void delete() {
        picture.delete();
    }
}
