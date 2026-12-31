package com.brasCO.snek.food;

import com.brasCO.snek.movement.Position;
import com.brasCO.snek.ui.Grid;

import java.util.LinkedList;

public class ChilliPepper extends Food {


    private static final FoodType FOOD_TYPE = FoodType.CHILLI_PEPPER;
    protected static final int PILL_MILLISECONDS = 7500;

    public ChilliPepper(Grid grid, LinkedList<Position> occupiedPositions) {
        super(grid, occupiedPositions, FOOD_TYPE, PILL_MILLISECONDS);
    }
}
