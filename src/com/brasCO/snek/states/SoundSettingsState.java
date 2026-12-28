package com.brasCO.snek.states;

import com.brasCO.snek.ui.SoundManager;
import com.codeforall.simplegraphics.keyboard.Keyboard;
import com.codeforall.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.simplegraphics.keyboard.KeyboardEventType;
import com.codeforall.simplegraphics.keyboard.KeyboardHandler;
import com.codeforall.simplegraphics.pictures.Picture;
import com.codeforall.simplegraphics.graphics.Rectangle;
import com.codeforall.simplegraphics.graphics.Color;

import java.awt.*;
import java.util.LinkedList;
import java.util.List;

public final class SoundSettingsState implements State, KeyboardHandler {

    private Picture picture;
    private Picture backPicture;
    private Picture arrow;
    private Rectangle musicRectangle;
    private Rectangle effectsRectangle;
    private Keyboard keyboard;
    private KeyboardEvent key;
    private SoundManager sound;

    private boolean confirm = false;
    private boolean goBack = false;

    private final List<KeyboardEvent> keyList = new LinkedList<>();
    private final int[] allKeys = {KeyboardEvent.KEY_UP, KeyboardEvent.KEY_DOWN, KeyboardEvent.KEY_ESC, KeyboardEvent.KEY_LEFT, KeyboardEvent.KEY_RIGHT};

    private static final String BACKGROUND = "images/menus/sounds.png";
    private static final String ARROW_PATH = "images/menus/arrow.png";
    private static final String BACK_PATH = "images/menus/press_esc.png";
    private static final String CONFIRM_CLICK = "menu_confirm";
    private static final String SELECT_CLICK = "menu_selecting";
    private static final String BACK_CLICK = "back_sound";

    private static final int SELECT_MUSIC = 0;
    private static final int SELECT_EFFECTS = 1;
    private int selected = SELECT_MUSIC;

    private static final int BOX_X = 643;
    private static final int MUSIC_BOX_Y = 504;
    private static final int EFFECTS_BOX_Y = 689;
    private static final int BOX_WIDTH = 634;
    private static final int BOX_HEIGHT = 34;

    private static final int ARROW_X = 660;
    private static final int[] ARROW_Y = {417, 602};

    private static final int BACK_X = 580;
    private static final int BACK_Y = 980;

    public SoundSettingsState(SoundManager sound) {
        this.sound = sound;
    }


    @Override
    public void enter() {
        picture = new Picture(0, 0, BACKGROUND);
        picture.draw();
        backPicture = new Picture(BACK_X, BACK_Y, BACK_PATH);
        backPicture.draw();
        arrow = new Picture(ARROW_X, ARROW_Y[0], ARROW_PATH);
        arrow.draw();
        drawBars();
        keyboard = new Keyboard(this);

        for (int key : allKeys) {
            KeyboardEvent event = new KeyboardEvent();
            event.setKey(key);
            event.setKeyboardEventType(KeyboardEventType.KEY_PRESSED);
            keyList.add(event);
            keyboard.addEventListener(event);
        }

    }

    private void drawBars() {
        if (musicRectangle != null && effectsRectangle != null) {
            musicRectangle.delete();
            effectsRectangle.delete();
        }
        musicRectangle = new Rectangle(BOX_X, MUSIC_BOX_Y, (double) (BOX_WIDTH * sound.getMusicLevel()) / 10, BOX_HEIGHT);
        effectsRectangle = new Rectangle(BOX_X, EFFECTS_BOX_Y, (double) (BOX_WIDTH * sound.getEffectsLevel()) / 10, BOX_HEIGHT);
        musicRectangle.setColor(Color.GREEN);
        effectsRectangle.setColor(Color.GREEN);
        musicRectangle.fill();
        effectsRectangle.fill();
    }

    private void changeVolume(int volume) {
        if (selected == SELECT_MUSIC) {
            sound.setMusicVolume(sound.getMusicLevel() + volume);
        } else {
            sound.setEffectsVolume(sound.getEffectsLevel() + volume);
        }
    }

    @Override
    public State update() {

        if (confirm) {
            confirm = false;

            if (goBack) {
                return new MenuState(sound);
            }

        }
            return this;
    }

    @Override
    public void exit() {
        picture.delete();
        arrow.delete();
        backPicture.delete();
        musicRectangle.delete();
        effectsRectangle.delete();
        for (KeyboardEvent key : keyList) {
            keyboard.removeEventListener(key);
        }
        keyList.clear();
    }

    @Override
    public void keyPressed(KeyboardEvent keyboardEvent) {
        if (keyboardEvent.getKey() == KeyboardEvent.KEY_DOWN && selected == SELECT_MUSIC) {
            selected = SELECT_EFFECTS;
            sound.playEffect(SELECT_CLICK);
            arrow.translate(0, ARROW_Y[1] - ARROW_Y[0]);
        }
        else if (keyboardEvent.getKey() == KeyboardEvent.KEY_UP && selected == SELECT_EFFECTS) {
            selected = SELECT_MUSIC;
            sound.playEffect(SELECT_CLICK);
            arrow.translate(0, ARROW_Y[0] - ARROW_Y[1]);
        }
        if (keyboardEvent.getKey() == KeyboardEvent.KEY_LEFT) {
            changeVolume(-1);
            drawBars();
            sound.playEffect(CONFIRM_CLICK);
        }
        if (keyboardEvent.getKey() == KeyboardEvent.KEY_RIGHT) {
         changeVolume(1);
         drawBars();
         sound.playEffect(CONFIRM_CLICK);
        }
        if (keyboardEvent.getKey() == KeyboardEvent.KEY_ESC) {
            sound.playEffect(BACK_CLICK);
            confirm = true;
            goBack = true;
        }
    }

    @Override
    public void keyReleased(KeyboardEvent keyboardEvent) {
        // No release method needed
    }
}
