package com.brasCO.snek.food;

import com.brasCO.snek.movement.Position;
import com.brasCO.snek.ui.Grid;

import java.util.LinkedList;

public class GoldenMaize extends Food{

    private static final FoodType FOOD_TYPE = FoodType.MAIZE;
    protected static final int MAIZE_MILLISECONDS = 6000;

    public GoldenMaize(Grid grid, LinkedList<Position> occupiedPositions) {
        super(grid, occupiedPositions, FOOD_TYPE, MAIZE_MILLISECONDS);
    }
}
