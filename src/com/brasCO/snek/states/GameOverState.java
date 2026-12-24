package com.brasCO.snek.states;

import com.brasCO.snek.ui.SoundManager;
import com.codeforall.simplegraphics.keyboard.Keyboard;
import com.codeforall.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.simplegraphics.keyboard.KeyboardEventType;
import com.codeforall.simplegraphics.keyboard.KeyboardHandler;
import com.codeforall.simplegraphics.pictures.Picture;

public final class GameOverState implements State, KeyboardHandler {

    private Keyboard keyboard;
    private Picture overlay;
    private KeyboardEvent key;
    private final PlayingState oldState;
    private SoundManager sound;

    private static final int MIDDLE_X = 480;
    private static final int MIDDLE_Y = 291;

    private boolean goBack = false;

    public GameOverState(PlayingState oldState, SoundManager sound) {
        this.oldState = oldState;
        this.sound = sound;
    }

    @Override
    public void enter() {
        overlay = new Picture(MIDDLE_X, MIDDLE_Y, "images/menus/game_over_overlay.png");
        overlay.draw();
        keyboard = new Keyboard(this);
        key = new KeyboardEvent();
        key.setKey(KeyboardEvent.KEY_ESC);
        key.setKeyboardEventType(KeyboardEventType.KEY_PRESSED);
        keyboard.addEventListener(key);
    }

    @Override
    public State update() {

        if (goBack) {
            return new PlayingState(sound);
        }

        return this;
    }

    @Override
    public void exit() {
        overlay.delete();
        keyboard.removeEventListener(key);
        oldState.clear();
        sound.stopAll();

    }

    @Override
    public void keyPressed(KeyboardEvent keyboardEvent) {
            goBack = true;

    }

    @Override
    public void keyReleased(KeyboardEvent keyboardEvent) {
        // No need to release key
    }
}
