package com.brasCO.snek.states;

import com.brasCO.snek.*;
import com.codeforall.simplegraphics.pictures.Picture;

public class PlayingState implements State {

    private Picture picture;
    private Snake snake;
    private Grid grid;
    private GameKeyboard keyboard;
    private Food food;
    private String imagePath = "images/menus/arena1.png";
    private long snakeLastMove;

    private static final int STARTING_SLEEP = 500;
    private static final int MINIMUM_SLEEP = 150;
    private static final int SLEEP_CHECKPOINT = 400;
    private static final double BIG_MULTIPLIER = 0.03;
    private static final double SMALL_MULTIPLIER = 0.01;

    private int currentSpeed = STARTING_SLEEP;

    @Override
    public void enter() {
        picture = new Picture(0, 0, imagePath);
        picture.draw();
        grid = new Grid();
        snake = new Snake(grid, Direction.LEFT);
        food = new Food(grid, snake.getSnake());
        keyboard = new GameKeyboard(snake);
        keyboard.init();
        snakeLastMove = System.currentTimeMillis();

    }

    @Override
    public State update() {

        long currentTime = System.currentTimeMillis();

        if (currentTime - snakeLastMove >= currentSpeed) {
            snake.move();

            if (snake.getHead().equals(food.getPosition())) {
                food.respawn(snake.getSnake());
                snake.grow();
                if (currentSpeed <= MINIMUM_SLEEP) {
                    currentSpeed = MINIMUM_SLEEP;
                } else if (currentSpeed >= SLEEP_CHECKPOINT) {
                    currentSpeed = (int) (currentSpeed - (STARTING_SLEEP * BIG_MULTIPLIER));
                } else {
                    currentSpeed = (int) (currentSpeed - (STARTING_SLEEP * SMALL_MULTIPLIER));
                }
            }
            System.out.println(currentTime - snakeLastMove);
            snakeLastMove = currentTime;
        }


        return this;

    }

    @Override
    public void exit() {

    }
}
