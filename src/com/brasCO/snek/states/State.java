package com.brasCO.snek.states;

public sealed interface State permits GameOverState, PlayingState {

    void enter();
    State update();
    void exit();
}
