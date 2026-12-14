package com.brasCO.snek;

import com.brasCO.snek.states.PlayingState;
import com.brasCO.snek.states.State;

public class Game {

    private boolean isRunning = true;

    private State currentState;

    public void init() {
        currentState = new PlayingState();
        currentState.enter();

    }

    public void start() {

        while (isRunning) {
            State nextState = currentState.update();

            if (nextState != currentState) {
                currentState.exit();
                currentState = nextState;
                currentState.enter();

            }

        }
    }
}
