package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class GameFieldTest {
    private GameField gameField;

    @Before
    public void setUp() {
        gameField = new GameField(10, 8, List.of(new TreeObstacle(new GridPoint2(1, 3))));
    }

    @Test
    public void checksBoundaries() {
        assertTrue(gameField.isInside(new GridPoint2(0, 0)));
        assertTrue(gameField.isInside(new GridPoint2(9, 7)));
        assertFalse(gameField.isInside(new GridPoint2(-1, 0)));
        assertFalse(gameField.isInside(new GridPoint2(10, 0)));
        assertFalse(gameField.isInside(new GridPoint2(0, 8)));
    }

    @Test
    public void marksTreeCellAsBlocked() {
        assertTrue(gameField.isBlocked(new GridPoint2(1, 3)));
        assertFalse(gameField.isBlocked(new GridPoint2(1, 2)));
    }

    @Test
    public void supportsMultipleObstaclesWithoutChangingGameFieldLogic() {
        GameField fieldWithTwoObstacles = new GameField(
                10,
                8,
                Arrays.asList(
                        new TreeObstacle(new GridPoint2(1, 3)),
                        new TreeObstacle(new GridPoint2(4, 5))
                )
        );

        assertTrue(fieldWithTwoObstacles.isBlocked(new GridPoint2(1, 3)));
        assertTrue(fieldWithTwoObstacles.isBlocked(new GridPoint2(4, 5)));
        assertFalse(fieldWithTwoObstacles.isBlocked(new GridPoint2(0, 0)));
    }
}
