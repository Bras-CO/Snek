package com.brasCO.snek.states;

import com.brasCO.snek.paths.ImagePaths;
import com.brasCO.snek.ui.SoundManager;
import com.codeforall.simplegraphics.keyboard.Keyboard;
import com.codeforall.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.simplegraphics.keyboard.KeyboardEventType;
import com.codeforall.simplegraphics.keyboard.KeyboardHandler;
import com.codeforall.simplegraphics.pictures.Picture;

public final class InfoState implements State, KeyboardHandler {

    private SoundManager sound;
    private String imagePath;
    private Picture picture;
    private Picture backPicture;
    private Keyboard keyboard;
    private KeyboardEvent key;

    private static final int BACK_X = 580;
    private static final int BACK_Y = 980;
    private static final String BACK_CLICK_SOUND = "back_sound";

    private boolean goBack = false;

    public InfoState(SoundManager sound, String imagePath) {
        this.sound = sound;
        this.imagePath = imagePath;
    }

    @Override
    public void enter() {
        picture = new Picture(0, 0, imagePath);
        picture.draw();
        keyboard = new Keyboard(this);
        key = new KeyboardEvent();
        key.setKey(KeyboardEvent.KEY_ESC);
        key.setKeyboardEventType(KeyboardEventType.KEY_PRESSED);
        keyboard.addEventListener(key);
        backPicture = new Picture(BACK_X, BACK_Y, ImagePaths.PRESS_ESC.getImagePath());
        backPicture.draw();

    }

    @Override
    public State update() {

        if (goBack) {
            sound.playEffect(BACK_CLICK_SOUND);
            return new MenuState(sound);
        }

        return this;
    }

    @Override
    public void exit() {
        picture.delete();
        backPicture.delete();
        keyboard.removeEventListener(key);

    }

    @Override
    public void keyPressed(KeyboardEvent keyboardEvent) {
        goBack = true;

    }

    @Override
    public void keyReleased(KeyboardEvent keyboardEvent) {
        // No released key method needed

    }
}
