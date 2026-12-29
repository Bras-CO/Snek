package com.brasCO.snek.score;

public class Score {

    private int points = 0;

    public void addPoints(int howManyPoints) {
            points += howManyPoints;
    }

    public int getPoints() {
        return points;
    }
}
