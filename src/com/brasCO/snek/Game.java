package com.brasCO.snek;

import com.brasCO.snek.states.MenuState;
import com.brasCO.snek.states.PlayingState;
import com.brasCO.snek.states.State;

import java.awt.*;

public class Game {

    private final static int TICK_MS = 16;

    private boolean isRunning = true;

    private State currentState;

    public void init() {
        currentState = new MenuState();
        currentState.enter();

    }

    public void start() {

        while (isRunning) {
            State nextState = currentState.update();
            Toolkit.getDefaultToolkit().sync();

            if (nextState != currentState) {
                currentState.exit();
                currentState = nextState;
                currentState.enter();
            }
            try {
                Thread.sleep(TICK_MS);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
