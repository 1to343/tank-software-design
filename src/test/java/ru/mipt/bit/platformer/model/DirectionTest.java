package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DirectionTest {
    @Test
    public void storesVectorAndRotation() {
        assertEquals(0, Direction.UP.deltaX());
        assertEquals(1, Direction.UP.deltaY());
        assertEquals(90f, Direction.UP.rotation(), 0.0001f);
    }

    @Test
    public void calculatesNextPoint() {
        GridPoint2 next = Direction.LEFT.next(new GridPoint2(4, 5));
        assertEquals(new GridPoint2(3, 5), next);
    }
}
