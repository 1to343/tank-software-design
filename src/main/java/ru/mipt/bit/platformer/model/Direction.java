package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.GridPoint2;

public enum Direction {
    UP(0, 1, 90f, new int[]{Input.Keys.UP, Input.Keys.W}),
    LEFT(-1, 0, -180f, new int[]{Input.Keys.LEFT, Input.Keys.A}),
    DOWN(0, -1, -90f, new int[]{Input.Keys.DOWN, Input.Keys.S}),
    RIGHT(1, 0, 0f, new int[]{Input.Keys.RIGHT, Input.Keys.D});

    private final int deltaX;
    private final int deltaY;
    private final float rotation;
    private final int[] keyCodes;

    Direction(int deltaX, int deltaY, float rotation, int[] keyCodes) {
        this.deltaX = deltaX;
        this.deltaY = deltaY;
        this.rotation = rotation;
        this.keyCodes = keyCodes;
    }

    public float rotation() {
        return rotation;
    }

    public int deltaX() {
        return deltaX;
    }

    public int deltaY() {
        return deltaY;
    }

    public int[] keyCodes() {
        return keyCodes;
    }

    public GridPoint2 next(GridPoint2 point) {
        return new GridPoint2(point).add(deltaX, deltaY);
    }
}
