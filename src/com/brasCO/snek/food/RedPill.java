package com.brasCO.snek.food;

import com.brasCO.snek.movement.Position;
import com.brasCO.snek.ui.Grid;

import java.util.LinkedList;

public class RedPill extends Food {


    private static final FoodType FOOD_TYPE = FoodType.RED_PILL;
    protected static final int PILL_MILLISECONDS = 10000;

    public RedPill(Grid grid, LinkedList<Position> occupiedPositions) {
        super(grid, occupiedPositions, FOOD_TYPE, PILL_MILLISECONDS);
    }
}
