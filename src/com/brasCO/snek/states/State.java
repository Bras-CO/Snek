package com.brasCO.snek.states;

public sealed interface State permits GameOverState, MenuState, PlayingState {

    void enter();
    State update();
    void exit();
}
