package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;

public class GameField {
    private final int width;
    private final int height;
    private final TreeObstacle treeObstacle;

    public GameField(int width, int height, TreeObstacle treeObstacle) {
        this.width = width;
        this.height = height;
        this.treeObstacle = treeObstacle;
    }

    public boolean isBlocked(GridPoint2 coordinates) {
        return treeObstacle.coordinates().equals(coordinates);
    }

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

    public TreeObstacle treeObstacle() {
        return treeObstacle;
    }
}
