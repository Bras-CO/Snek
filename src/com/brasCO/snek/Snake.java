package com.brasCO.snek;

import com.codeforall.simplegraphics.graphics.Rectangle;
import com.codeforall.simplegraphics.pictures.Picture;

import java.util.LinkedList;

public class Snake {

    private Direction currentDirection;
    private boolean shouldGrow = false;
    private Grid grid;
    private Direction lastDirection;

    LinkedList<Position> snake = new LinkedList<>();
    LinkedList<Picture> snakeBody = new LinkedList<>();

    public LinkedList<Position> getSnake() {
        return snake;
    }

    public Snake (Grid grid, Direction direction) {
        this.grid = grid;
        this.currentDirection = direction;
        lastDirection = currentDirection;
        int randomCol = (int) (Math.random() * grid.getCols());
        int randomRow = (int) (Math.random() * grid.getRows());
        snake.addFirst(new Position(randomCol, randomRow));
        snakeBody.addFirst(new Picture(grid.colToX(randomCol), grid.rowToY(randomRow), "image/snake/head_left"));
        snakeBody.get(0).draw();

    }

    public void setDirection(Direction direction) {
        if (currentDirection.equals(Direction.LEFT) && direction.equals(Direction.RIGHT)
                || currentDirection.equals(Direction.UP) && direction.equals(Direction.DOWN)
                || currentDirection.equals(Direction.RIGHT) && direction.equals(Direction.LEFT)
                || currentDirection.equals(Direction.DOWN) && direction.equals(Direction.UP)) {
            return;
        }

        this.currentDirection = direction;

    }

    public Position getHead() {
        return snake.getFirst();
    }

    public Position getTail() {
        return snake.getLast();
    }

    public Direction getCurrentDirection() {
        return currentDirection;
    }

    public boolean isShouldGrow() {
        return shouldGrow;
    }

    public void move() {
        Position head = getHead();
        int newCol = head.getCol() + currentDirection.getCol();
        int newRow = head.getRow() + currentDirection.getRow();

        if (newCol >= grid.getCols()) {
            newCol = 0;

        } else if (newCol < 0){
            newCol = grid.getCols() - 1;
        }

        if (newRow >= grid.getRows()) {
            newRow = 0;

        } else if (newRow < 0) {
            newRow = grid.getRows() - 1;
        }

        if (shouldGrow) {
            shouldGrow = false;

        } else {
            snake.removeLast();
            snakeBody.removeLast().delete();
        }

        if (!snakeBody.isEmpty()) {

        if (lastDirection == currentDirection) {
            snakeBody.getFirst().delete();

            if (lastDirection.equals(Direction.LEFT) || lastDirection.equals(Direction.RIGHT)) {
                snakeBody.set(0, new Picture(grid.colToX(snake.getFirst().getCol()), grid.rowToY(snake.getFirst().getRow()), "images/snake/body_horizontal.png"));
                snakeBody.get(0).draw();


            }
            else {
                snakeBody.set(0, new Picture(grid.colToX(snake.getFirst().getCol()), grid.rowToY(snake.getFirst().getRow()), "images/snake/body_vertical.png"));
                snakeBody.get(0).draw();
            }
        }
        }

        snake.addFirst(new Position(newCol, newRow));
        snakeBody.addFirst(new Picture(grid.colToX(newCol), grid.rowToY(newRow), currentDirection.getPicPath()));
        snakeBody.get(0).draw();
        lastDirection = currentDirection;
    }

    public void grow() {
        shouldGrow = true;
    }

}
