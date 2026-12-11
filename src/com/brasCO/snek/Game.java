package com.brasCO.snek;

public class Game {

    private static final int STARTING_SLEEP = 600;
    private static final int MINIMUM_SLEEP = 0;

    private int currentSpeed = STARTING_SLEEP;

    private Snake snake;
    private Grid grid;
    private GameKeyboard keyboard;

    private boolean isRunning = true;

    public void init() {
        grid = new Grid();
        grid.drawBoard();
        snake = new Snake(grid, Direction.LEFT);
        keyboard = new GameKeyboard(snake);
        keyboard.init();

    }

    public void start() {
        while (isRunning){

        try {   snake.move();
                System.out.println(snake.getHead().getCol());
                Thread.sleep(STARTING_SLEEP);


        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        }
    }

}
