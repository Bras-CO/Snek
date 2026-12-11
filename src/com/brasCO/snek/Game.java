package com.brasCO.snek;

public class Game {

    private static final int STARTING_SLEEP = 500;
    private static final int MINIMUM_SLEEP = 150;
    private static final int SLEEP_CHECKPOINT = 400;

    private int currentSpeed = STARTING_SLEEP;

    private Snake snake;
    private Grid grid;
    private GameKeyboard keyboard;
    private Food food;

    private boolean isRunning = true;

    public void init() {
        grid = new Grid();
        grid.drawBoard();
        snake = new Snake(grid, Direction.LEFT);
        food = new Food(grid);
        food.spawn();
        keyboard = new GameKeyboard(snake);
        keyboard.init();



    }

    public void start() {
        while (isRunning){

        try {   snake.move();
                System.out.println(snake.getHead().getCol());
                Thread.sleep(currentSpeed);
                if (snake.getHead().equals(food.getPosition())) {
                    food.respawn();
                    snake.grow();
                    if (currentSpeed <= MINIMUM_SLEEP) {
                        currentSpeed = MINIMUM_SLEEP;
                    }
                    else if (currentSpeed >= SLEEP_CHECKPOINT) {
                        currentSpeed = (int) (currentSpeed - (STARTING_SLEEP * 0.03));
                    }
                    else {
                        currentSpeed = (int) (currentSpeed - (STARTING_SLEEP * 0.01));
                    }
                    System.out.println("Current speed: " + currentSpeed);
                }


        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        }
    }

}
