package com.brasCO.snek.food;

import com.brasCO.snek.movement.Position;
import com.brasCO.snek.paths.TimerPaths;
import com.brasCO.snek.ui.Grid;
import com.codeforall.simplegraphics.pictures.Picture;

import java.util.LinkedList;

public class GoldenMaize extends Food{

    private final Picture timerPic;

    private static final FoodType FOOD_TYPE = FoodType.MAIZE;
    protected static final int MAIZE_MILLISECONDS = 5000;

    private static final int PIXEL_OFFSET = 10;

    public GoldenMaize(Grid grid, LinkedList<Position> occupiedPositions) {
        super(grid, occupiedPositions, FOOD_TYPE, MAIZE_MILLISECONDS);
        timerPic = new Picture(super.getFoodX() - PIXEL_OFFSET, super.getFoodY() - PIXEL_OFFSET, TimerPaths.MAIZE_TIMER_FULL.getImagePath());
        timerPic.draw();
    }

    @Override
    public void delete() {
        super.delete();
        timerPic.delete();
    }
}
