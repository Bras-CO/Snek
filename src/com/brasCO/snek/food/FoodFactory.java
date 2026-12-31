package com.brasCO.snek.food;

import com.brasCO.snek.movement.Position;
import com.brasCO.snek.ui.Grid;

import java.util.LinkedList;

public class FoodFactory {

    private final Grid grid;
    private Food food;


    public FoodFactory(Grid grid) {
        this.grid = grid;
    }

    public Food createFood(LinkedList<Position> occupiedPosition) {
        return new Cacao(grid, occupiedPosition);
    }

    public Food createSpecialFood(LinkedList<Position> occupiedPosition) {
        double roll = Math.random();

        if (roll < 0.25) {
            return new GoldenMaize(grid, occupiedPosition);
        } else if (roll < 0.45) {
            return new RedPill(grid, occupiedPosition);
        }
        else {
            return null;
        }
    }
}
