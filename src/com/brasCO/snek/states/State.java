package com.brasCO.snek.states;

public interface State {

    void enter();
    State update();
    void exit();
}
