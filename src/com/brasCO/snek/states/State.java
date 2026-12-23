package com.brasCO.snek.states;

public sealed interface State permits PlayingState {

    void enter();
    State update();
    void exit();
}
