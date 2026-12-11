package com.brasCO.snek;

import com.codeforall.simplegraphics.keyboard.Keyboard;
import com.codeforall.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.simplegraphics.keyboard.KeyboardEventType;
import com.codeforall.simplegraphics.keyboard.KeyboardHandler;

public class GameKeyboard implements KeyboardHandler {

    private Keyboard keyboard;
    private Snake snake;

    public GameKeyboard(Snake snake) {
        this.snake = snake;
    }

    public void init() {
        keyboard = new Keyboard(this);

        Direction[] allDirections = Direction.values();
        for (Direction dir : allDirections) {
            KeyboardEvent key = new KeyboardEvent();
            key.setKey(dir.getKey());
            key.setKeyboardEventType(KeyboardEventType.KEY_PRESSED);
            keyboard.addEventListener(key);
        }
    }

    @Override
    public void keyPressed(KeyboardEvent keyboardEvent) {
        Direction[] allDirections = Direction.values();
        for (Direction dir : allDirections) {
            if (dir.getKey() == keyboardEvent.getKey()) {
                snake.setDirection(dir);
            }

        }

    }

    @Override
    public void keyReleased(KeyboardEvent keyboardEvent) {

    }
}
