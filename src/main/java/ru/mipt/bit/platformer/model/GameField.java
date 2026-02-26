package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class GameField implements MovementEnvironment {
    private final int width;
    private final int height;
    private final List<Obstacle> obstacles;

    public GameField(int width, int height, Collection<? extends Obstacle> obstacles) {
        this.width = width;
        this.height = height;
        this.obstacles = Collections.unmodifiableList(new ArrayList<>(obstacles));
    }

    @Override
    public boolean isBlocked(GridPoint2 coordinates) {
        for (Obstacle obstacle : obstacles) {
            if (obstacle.coordinates().equals(coordinates)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isInside(GridPoint2 coordinates) {
        return coordinates.x >= 0 && coordinates.x < width
                && coordinates.y >= 0 && coordinates.y < height;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public List<Obstacle> obstacles() {
        return obstacles;
    }
}
