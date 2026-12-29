package com.brasCO.snek.input;

import com.brasCO.snek.snake.Snake;
import com.brasCO.snek.movement.Direction;
import com.codeforall.simplegraphics.keyboard.Keyboard;
import com.codeforall.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.simplegraphics.keyboard.KeyboardEventType;
import com.codeforall.simplegraphics.keyboard.KeyboardHandler;

import java.util.LinkedList;
import java.util.List;

public class GameKeyboard implements KeyboardHandler {

    private Keyboard keyboard;
    private final Snake snake;
    private final List<KeyboardEvent> keyList = new LinkedList<>();

    public GameKeyboard(Snake snake) {
        this.snake = snake;
    }

    public void init() {
        keyboard = new Keyboard(this);

        Direction[] allDirections = Direction.values();
        for (Direction dir : allDirections) {
            KeyboardEvent key = new KeyboardEvent();
            key.setKey(dir.getKey());
            keyList.add(key);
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

    public void delete() {
        for (KeyboardEvent key : keyList) {
        keyboard.removeEventListener(key);

        }
    }
}
