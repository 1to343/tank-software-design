package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;

public class TreeObstacle {
    private final GridPoint2 coordinates;

    public TreeObstacle(GridPoint2 coordinates) {
        this.coordinates = new GridPoint2(coordinates);
    }

    public GridPoint2 coordinates() {
        return coordinates;
    }
}
