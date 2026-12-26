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
    private Picture backPicture;
    private KeyboardEvent key;
    private final PlayingState oldState;
    private SoundManager sound;

    private static final int MIDDLE_X = 480;
    private static final int MIDDLE_Y = 291;
    private static final int BACK_X = 580;
    private static final int BACK_Y = 850;
    private static final String BACK_PATH = "images/menus/press_esc.png";
    private static final String OVERLAY_PATH = "images/menus/game_over_overlay.png";

    private boolean goBack = false;

    public GameOverState(PlayingState oldState, SoundManager sound) {
        this.oldState = oldState;
        this.sound = sound;
    }

    @Override
    public void enter() {
        overlay = new Picture(MIDDLE_X, MIDDLE_Y, OVERLAY_PATH);
        overlay.draw();
        keyboard = new Keyboard(this);
        key = new KeyboardEvent();
        key.setKey(KeyboardEvent.KEY_ESC);
        key.setKeyboardEventType(KeyboardEventType.KEY_PRESSED);
        keyboard.addEventListener(key);
        backPicture = new Picture(BACK_X, BACK_Y, BACK_PATH);
        backPicture.draw();
    }

    @Override
    public State update() {

        if (goBack) {
            return new MenuState(sound);
        }

        return this;
    }

    @Override
    public void exit() {
        overlay.delete();
        backPicture.delete();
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
