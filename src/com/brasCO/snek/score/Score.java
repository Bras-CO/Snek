package com.brasCO.snek.score;

public class Score {

    private int points = 0;

    public void addPoints(int howManyPoints) {
            points += howManyPoints;

        if (points < 0) {
            points = 0;
        }
    }

    public int getPoints() {
        return points;
    }
}
