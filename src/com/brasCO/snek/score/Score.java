package com.brasCO.snek.score;

public class Score {

    private int points = 0;

    public void addPoints(int howManyPoints) {
        if (points < 0) {
            points = 0;
        }
            points += howManyPoints;
    }

    public int getPoints() {
        return points;
    }
}
