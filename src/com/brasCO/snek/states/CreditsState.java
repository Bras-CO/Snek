package com.brasCO.snek.states;

import com.brasCO.snek.paths.ImagePaths;
import com.brasCO.snek.paths.SoundPaths;
import com.brasCO.snek.ui.SoundManager;
import com.codeforall.simplegraphics.keyboard.Keyboard;
import com.codeforall.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.simplegraphics.keyboard.KeyboardEventType;
import com.codeforall.simplegraphics.keyboard.KeyboardHandler;
import com.codeforall.simplegraphics.mouse.Mouse;
import com.codeforall.simplegraphics.mouse.MouseEvent;
import com.codeforall.simplegraphics.mouse.MouseEventType;
import com.codeforall.simplegraphics.mouse.MouseHandler;
import com.codeforall.simplegraphics.pictures.Picture;

import java.awt.*;
import java.io.IOException;
import java.net.URI;

public final class CreditsState implements State, MouseHandler, KeyboardHandler {

    private Picture picture;
    private Picture pressEsc;
    private SoundManager sound;
    private Keyboard keyboard;
    private KeyboardEvent key;
    private Mouse mouse;
    private Desktop desktop;

    private boolean goBack = false;

    private static final int[] GIT_BOX_X = {672, 1245};
    private static final int[] GIT_BOX_Y = {860, 970};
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
        mouse = new Mouse(this);

        key = new KeyboardEvent();
        key.setKey(KeyboardEvent.KEY_ESC);
        key.setKeyboardEventType(KeyboardEventType.KEY_PRESSED);

        keyboard.addEventListener(key);
        mouse.addEventListener(MouseEventType.MOUSE_CLICKED);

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
        mouse.removeEventListener(MouseEventType.MOUSE_CLICKED);

    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getX() > GIT_BOX_X[0] && mouseEvent.getX() < GIT_BOX_X[1]
                && mouseEvent.getY() > GIT_BOX_Y[0] && mouseEvent.getY() < GIT_BOX_Y[1]) {
            if (Desktop.isDesktopSupported()) {
                try {
                    desktop = Desktop.getDesktop();
                    desktop.browse(URI.create("https://github.com/Bras-CO"));
                } catch (IOException e) {
                    System.out.println("Could not open the browser");
                }
            }
        }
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
