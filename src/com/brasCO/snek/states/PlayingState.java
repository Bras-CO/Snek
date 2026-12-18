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

    private static final int STARTING_SLEEP = 500;
    private static final int MINIMUM_SLEEP = 150;
    private static final int SLEEP_CHECKPOINT = 400;

    private int currentSpeed = STARTING_SLEEP;

    private State currentState;

    @Override
    public void enter() {
        picture = new Picture(0, 0, imagePath);
        picture.draw();
        grid = new Grid();
        snake = new Snake(grid, Direction.LEFT);
        food = new Food(grid, snake.getSnake());
        keyboard = new GameKeyboard(snake);
        keyboard.init();

    }

    @Override
    public State update() {

            try {   snake.move();

                if (snake.getHead().equals(food.getPosition())) {
                    food.respawn(snake.getSnake());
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

                System.out.println(snake.getHead().getCol());
                Thread.sleep(currentSpeed);



            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        return this;

    }

    @Override
    public void exit() {

    }
}
