package com.brasCO.snek.food;

import com.brasCO.snek.movement.Position;
import com.brasCO.snek.ui.Grid;

import java.util.LinkedList;

public class Cacao extends Food{

    private static final FoodType FOOD_TYPE = FoodType.CACAO;

    public Cacao(Grid grid, LinkedList<Position> occupiedPositions) {
        super(grid, occupiedPositions, FOOD_TYPE, 0);
    }
}
