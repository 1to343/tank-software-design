package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;

public interface MovementEnvironment {
    boolean isBlocked(GridPoint2 coordinates);
    boolean isInside(GridPoint2 coordinates);
}
