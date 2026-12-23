package com.brasCO.snek;

import com.codeforall.simplegraphics.pictures.Picture;

import java.util.EnumMap;
import java.util.LinkedList;
import java.util.Map;

public class Snake {

    private static final Map<Direction, Direction> OPPOSITE_MAP = new EnumMap<>(Direction.class);

    static {
        OPPOSITE_MAP.put(Direction.LEFT, Direction.RIGHT);
        OPPOSITE_MAP.put(Direction.RIGHT, Direction.LEFT);
        OPPOSITE_MAP.put(Direction.UP, Direction.DOWN);
        OPPOSITE_MAP.put(Direction.DOWN, Direction.UP);
    }


    private Direction currentDirection;
    private boolean shouldGrow = false;
    private final Grid grid;
    private Direction lastDirection;
    private final Picture headPicture;

    LinkedList<Position> snake = new LinkedList<>();
    LinkedList<Picture> snakeBody = new LinkedList<>();
    LinkedList<Direction> snakeDirection = new LinkedList<>();

    public LinkedList<Position> getSnake() {
        return snake;
    }

    public Snake(Grid grid, Direction direction) {
        this.grid = grid;
        this.currentDirection = direction;
        lastDirection = currentDirection;
        int randomCol = (int) (Math.random() * grid.getCols());
        int randomRow = (int) (Math.random() * grid.getRows());
        snake.addFirst(new Position(randomCol, randomRow));
        headPicture = new Picture(grid.colToX(randomCol), grid.rowToY(randomRow), SnakeSprites.valueOf("HEAD_" + direction.name()).getPicPath());
        headPicture.draw();

    }

    public void setDirection(Direction direction) {
        if (!OPPOSITE_MAP.get(lastDirection).equals(direction)){
            this.currentDirection = direction;


        }

//        if (lastDirection.equals(Direction.LEFT) && direction.equals(Direction.RIGHT)
//                || lastDirection.equals(Direction.UP) && direction.equals(Direction.DOWN)
//                || lastDirection.equals(Direction.RIGHT) && direction.equals(Direction.LEFT)
//                || lastDirection.equals(Direction.DOWN) && direction.equals(Direction.UP)) {
//            return;
//        }

//        this.currentDirection = direction;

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

        } else if (newCol < 0) {
            newCol = grid.getCols() - 1;
        }

        if (newRow >= grid.getRows()) {
            newRow = 0;

        } else if (newRow < 0) {
            newRow = grid.getRows() - 1;
        }

        if (shouldGrow || !(snakeBody.isEmpty())) {
            if (lastDirection == currentDirection) {
                if (lastDirection.equals(Direction.LEFT) || lastDirection.equals(Direction.RIGHT)) {
                    snakeBody.addFirst(new Picture(grid.colToX(head.getCol()), grid.rowToY(head.getRow()), SnakeSprites.BODY_HORIZONTAL.getPicPath()));
                    snakeBody.get(0).draw();
                    snakeDirection.addFirst(currentDirection);

                } else if (lastDirection.equals(Direction.DOWN) || lastDirection.equals(Direction.UP)) {
                    snakeBody.addFirst(new Picture(grid.colToX(head.getCol()), grid.rowToY(head.getRow()), SnakeSprites.BODY_VERTICAL.getPicPath()));
                    snakeBody.get(0).draw();
                    snakeDirection.addFirst(currentDirection);
                }
            } else {
                snakeBody.addFirst(new Picture(grid.colToX(head.getCol()), grid.rowToY(head.getRow()), cornerSprite(lastDirection.opposite(), currentDirection)));
                snakeBody.get(0).draw();
                snakeDirection.addFirst(currentDirection);
            }
        }

        if (shouldGrow) {
            shouldGrow = false;

        } else {
            snake.removeLast();

            if (!snakeBody.isEmpty()) {
                snakeBody.removeLast().delete();
                snakeDirection.removeLast();
            }

        }

        if (lastDirection != currentDirection) {
            headPicture.load(SnakeSprites.valueOf("HEAD_" + currentDirection.name()).getPicPath());
        }

        headPicture.translate(grid.colToX(newCol) - headPicture.getX(), grid.rowToY(newRow) - headPicture.getY());
        snake.addFirst(new Position(newCol, newRow));
        lastDirection = currentDirection;

        if (!snakeBody.isEmpty()) {
            snakeBody.getLast().load(SnakeSprites.valueOf("TAIL_" + snakeDirection.getLast()).getPicPath());
        }

    }

    public void grow() {
        shouldGrow = true;
    }

    private String cornerSprite(Direction aSide, Direction bSide) {

        if ((aSide.equals(Direction.UP) && bSide.equals(Direction.LEFT)) || (aSide.equals(Direction.LEFT) && bSide.equals(Direction.UP))) {
            return SnakeSprites.CORNER_LEFT_UP.getPicPath();

        } else if ((aSide.equals(Direction.UP) && bSide.equals(Direction.RIGHT)) || (aSide.equals(Direction.RIGHT) && bSide.equals(Direction.UP))) {
            return SnakeSprites.CORNER_UP_RIGHT.getPicPath();

        } else if ((aSide.equals(Direction.DOWN) && bSide.equals(Direction.LEFT)) || (aSide.equals(Direction.LEFT) && bSide.equals(Direction.DOWN))) {
            return SnakeSprites.CORNER_DOWN_LEFT.getPicPath();

        } else {
            return SnakeSprites.CORNER_RIGHT_DOWN.getPicPath();
        }

    }

}
