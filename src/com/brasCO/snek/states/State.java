package com.brasCO.snek.states;

public sealed interface State permits GameOverState, InfoState, MenuState, PlayingState {

    void enter();
    State update();
    void exit();
}
