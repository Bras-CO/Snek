package com.brasCO.snek.states;

import com.brasCO.snek.paths.ImagePaths;
import com.brasCO.snek.paths.SoundPaths;
import com.brasCO.snek.ui.SoundManager;
import com.codeforall.simplegraphics.keyboard.Keyboard;
import com.codeforall.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.simplegraphics.keyboard.KeyboardEventType;
import com.codeforall.simplegraphics.keyboard.KeyboardHandler;
import com.codeforall.simplegraphics.mouse.MouseEvent;
import com.codeforall.simplegraphics.mouse.MouseHandler;
import com.codeforall.simplegraphics.pictures.Picture;

public final class CreditsState implements State, MouseHandler, KeyboardHandler {

    private Picture picture;
    private Picture pressEsc;
    private SoundManager sound;
    private Keyboard keyboard;
    private KeyboardEvent key;

    private boolean goBack = false;

    private static final int[] GIT_BOX_X = {672, 1245};
    private static final int[] GIT_BOX_Y = {836, 928};
    private static final int BACK_X = 580;
    private static final int BACK_Y = 980;

    public CreditsState(SoundManager sound) {
        this.sound = sound;
    }

    @Override
    public void enter() {
        picture = new Picture(0, 0, ImagePaths.CREDITS.getImagePath());
        picture.draw();
        pressEsc = new Picture(BACK_X, BACK_Y, ImagePaths.PRESS_ESC.getImagePath());
        pressEsc.draw();

        keyboard = new Keyboard(this);
        key = new KeyboardEvent();
        key.setKey(KeyboardEvent.KEY_ESC);
        key.setKeyboardEventType(KeyboardEventType.KEY_PRESSED);
        keyboard.addEventListener(key);

    }

    @Override
    public State update() {
        if (goBack) {
            sound.playEffect(SoundPaths.BACK_SOUND.getSoundPath());
            return new MenuState(sound);
        }
        return this;
    }

    @Override
    public void exit() {
        picture.delete();
        pressEsc.delete();
        keyboard.removeEventListener(key);

    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {

    }

    @Override
    public void keyPressed(KeyboardEvent keyboardEvent) {
        goBack = true;
    }

    @Override
    public void keyReleased(KeyboardEvent keyboardEvent) {
        //No release Key Method

    }
}
