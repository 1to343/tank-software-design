package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TreeObstacleTest {
    @Test
    public void storesCoordinatesCopy() {
        GridPoint2 source = new GridPoint2(1, 3);
        TreeObstacle treeObstacle = new TreeObstacle(source);
        source.set(9, 9);

        assertEquals(new GridPoint2(1, 3), treeObstacle.coordinates());
    }
}
