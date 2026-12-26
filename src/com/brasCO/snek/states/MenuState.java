package com.brasCO.snek.states;

import com.brasCO.snek.ui.SoundManager;
import com.codeforall.simplegraphics.keyboard.Keyboard;
import com.codeforall.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.simplegraphics.keyboard.KeyboardEventType;
import com.codeforall.simplegraphics.keyboard.KeyboardHandler;
import com.codeforall.simplegraphics.pictures.Picture;

import java.util.LinkedList;
import java.util.List;

public final class MenuState implements State, KeyboardHandler {

    private Picture picture;
    private Picture arrow;
    private Keyboard keyboard;
    private SoundManager sound;

    private final List<KeyboardEvent> keyList = new LinkedList<>();
    private final int[] allKeys = {KeyboardEvent.KEY_UP, KeyboardEvent.KEY_DOWN, KeyboardEvent.KEY_ENTER};

    private int selected = PLAY;
    private boolean confirm = false;

    private static final String MENU_PATH = "images/menus/menu.png";
    private static final String ARROW_PATH = "images/menus/arrow.png";
    private static final String HIGHSCORES_PATH = "images/menus/highscores.png";
    private static final String HOWTOPLAY_PATH = "images/menus/howtoplay.png";
    private static final String CONFIRM_CLICK = "menu_confirm";
    private static final String SELECT_CLICK = "menu_selecting";
    private static final String BACK_CLICK = "back_sound";

    private static final int ARROW_X = 715;
    private static final int[] ARROW_Y = {463, 551, 639, 727, 815, 903};

    private static final int PLAY = 0;
    private static final int SOUND = 1;
    private static final int HIGHSCORES = 2;
    private static final int HOW_TO_PLAY = 3;
    private static final int CREDITS = 4;
    private static final int EXIT = 5;

    public MenuState(SoundManager sound) {
        this.sound = sound;
    }

    @Override
    public void enter() {
        picture = new Picture(0, 0, MENU_PATH);
        picture.draw();
        arrow = new Picture(ARROW_X, ARROW_Y[selected], ARROW_PATH);
        arrow.draw();

        if (!sound.isMusicPlaying("snek_menu")) {
            sound.playMusic("snek_menu", 0);
        }

        keyboard = new Keyboard(this);

        for (int key : allKeys) {
            KeyboardEvent event = new KeyboardEvent();
            event.setKey(key);
            event.setKeyboardEventType(KeyboardEventType.KEY_PRESSED);
            keyList.add(event);
            keyboard.addEventListener(event);
        }
    }

    @Override
    public State update() {

        if (confirm) {
            confirm = false;

            switch (selected) {
                case PLAY -> {
                    return new PlayingState(sound);
                }
                case SOUND -> {
                    return new SoundSettingsState(sound);
                }
                case HIGHSCORES -> {
                    return new InfoState(sound, HIGHSCORES_PATH);
                }
                case HOW_TO_PLAY -> {
                    return new InfoState(sound, HOWTOPLAY_PATH);
                }
                case CREDITS -> {
                    return this;
                }
                case EXIT -> {
                    System.exit(0);
                }
            }
        }
        confirm = false;
        return this;


    }

    @Override
    public void exit() {
        picture.delete();
        arrow.delete();
        for (KeyboardEvent key : keyList) {
            keyboard.removeEventListener(key);
        }
        keyList.clear();

    }

    private void moveArrow(int direction) {

        int previous = selected;
        sound.playEffect(SELECT_CLICK);

        selected += direction;
        if (selected < 0) {
            selected = ARROW_Y.length - 1;
        } else if (selected >= ARROW_Y.length) {
            selected = 0;
        }

        arrow.translate(0, ARROW_Y[selected] - ARROW_Y[previous]);
    }

    @Override
    public void keyPressed(KeyboardEvent keyboardEvent) {
        if (keyboardEvent.getKey() == KeyboardEvent.KEY_DOWN) {
            moveArrow(1);
        }
        if (keyboardEvent.getKey() == KeyboardEvent.KEY_UP) {
            moveArrow(-1);
        }
        if (keyboardEvent.getKey() == KeyboardEvent.KEY_ENTER) {
            confirm = true;
            sound.playEffect(CONFIRM_CLICK);
        }
    }

    @Override
    public void keyReleased(KeyboardEvent keyboardEvent) {
// No key release method needed
    }
}
