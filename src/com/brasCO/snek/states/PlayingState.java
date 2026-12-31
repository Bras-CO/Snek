package com.brasCO.snek.states;

import com.brasCO.snek.food.Food;
import com.brasCO.snek.food.FoodFactory;
import com.brasCO.snek.input.GameKeyboard;
import com.brasCO.snek.movement.Direction;
import com.brasCO.snek.movement.Position;
import com.brasCO.snek.paths.ImagePaths;
import com.brasCO.snek.paths.SoundPaths;
import com.brasCO.snek.score.Score;
import com.brasCO.snek.snake.Snake;
import com.brasCO.snek.ui.Grid;
import com.brasCO.snek.ui.ScoreHUD;
import com.brasCO.snek.ui.SoundManager;
import com.codeforall.simplegraphics.pictures.Picture;

public final class PlayingState implements State {

    private Picture picture;
    private Snake snake;

    private Grid grid;
    private GameKeyboard keyboard;

    private Food food;
    private FoodFactory foodFactory;
    private Food specialFood;

    private SoundManager sound;
    private Score score;
    private ScoreHUD scoreHUD;

    private long snakeLastMove;
    private int timesEaten = 0;

    private static final int STARTING_SLEEP = 250;
    private static final int MINIMUM_SLEEP = 100;
    private static final int SLEEP_CHECKPOINT = 180;
    private static final double BIG_MULTIPLIER = 0.03;
    private static final double SMALL_MULTIPLIER = 0.01;

    private static final int DOUBLE_POINTS = 2;
    private static final int STREAK_POINTS = 5;
    private static final int STREAK_CHECKPOINT = 10;

    private int currentSpeed = STARTING_SLEEP;

    public PlayingState(SoundManager sound) {
        this.sound = sound;
    }

    @Override
    public void enter() {
        picture = new Picture(0, 0, ImagePaths.ARENA.getImagePath());
        picture.draw();
        sound.playMusic(SoundPaths.GAME_SOUNDTRACK.getSoundPath(), 0);

        grid = new Grid();
        snake = new Snake(grid, Direction.LEFT);
        foodFactory = new FoodFactory(grid);
        food = foodFactory.createFood(snake.getSnake());


        keyboard = new GameKeyboard(snake);
        keyboard.init();

        snakeLastMove = System.currentTimeMillis();

        score = new Score();
        scoreHUD = new ScoreHUD();
        scoreHUD.draw();

    }

    @Override
    public State update() {

        long currentTime = System.currentTimeMillis();

        if (currentTime - snakeLastMove >= currentSpeed) {
            snake.move();

            for (int i = 1; i < snake.getSnake().size(); i++) {
                Position body = snake.getSnake().get(i);

                if (snake.getHead().equals(body)) {
                    return new GameOverState(this, sound);
                }
            }


            if (snake.getHead().equals(food.getPosition())) {
                timesEaten++;
                    if (timesEaten >= STREAK_CHECKPOINT) {
                        score.addPoints(food.getPoints() * DOUBLE_POINTS);
                        timesEaten = 0;
                    } else {
                        score.addPoints(food.getPoints());
                    }
                scoreHUD.update(score.getPoints());
                food.delete();
                food = foodFactory.createFood(snake.getSnake());
                if (specialFood == null) {
                    specialFood = foodFactory.createSpecialFood(snake.getSnake());
                }
                if (specialFood != null && specialFood.getPosition().equals(food.getPosition())) {
                    specialFood.delete();
                    specialFood = foodFactory.createSpecialFood(snake.getSnake());
                }
                snake.grow();
                if (currentSpeed <= MINIMUM_SLEEP) {
                    currentSpeed = MINIMUM_SLEEP;
                } else if (currentSpeed >= SLEEP_CHECKPOINT) {
                    currentSpeed = (int) (currentSpeed - (STARTING_SLEEP * BIG_MULTIPLIER));
                } else {
                    currentSpeed = (int) (currentSpeed - (STARTING_SLEEP * SMALL_MULTIPLIER));
                }
            }

            if (specialFood != null && specialFood.timeExpired()){
                specialFood.delete();
                specialFood = null;
            }
            if (specialFood != null) {
                specialFood.updateTimerPath();
            }

            if (specialFood != null && snake.getHead().equals(specialFood.getPosition())) {
                score.addPoints(specialFood.getPoints());
                scoreHUD.update(score.getPoints());
                specialFood.delete();
                specialFood = null;
            }
            snakeLastMove = currentTime;
        }
        return this;

    }

    public void clear() {
        snake.delete();
        food.delete();
        picture.delete();
        keyboard.delete();
        scoreHUD.delete();
        if (specialFood != null) {
            specialFood.delete();
        }
    }

    @Override
    public void exit() {
        //I want the screen to freeze, clear already handles that
    }
}
