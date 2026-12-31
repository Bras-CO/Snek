package com.brasCO.snek.food;

import com.brasCO.snek.paths.ImagePaths;

public enum FoodType {
    CACAO(ImagePaths.CACAO.getImagePath(), 100),
    CHILLI_PEPPER(ImagePaths.CHILLI_PEPPER.getImagePath(), -200),
    MAIZE(ImagePaths.MAIZE.getImagePath(), 500);

    private final String imagepath;
    private final int points;

    FoodType(String imagepath, int points) {
        this.imagepath = imagepath;
        this.points = points;
    }

    public String getImagepath() {
        return imagepath;
    }

    public int getPoints() {
        return points;
    }
}
