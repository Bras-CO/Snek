package com.brasCO.snek.states;

public sealed interface State permits CreditsState, GameOverState, InfoState, MenuState, PlayingState, SoundSettingsState {

    void enter();
    State update();
    void exit();
}
