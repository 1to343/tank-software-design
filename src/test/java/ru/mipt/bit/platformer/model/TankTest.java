package ru.mipt.bit.platformer.model;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class TankTest {
    private GameField gameField;

    @Before
    public void setUp() {
        gameField = new GameField(10, 8, List.of(new TreeObstacle(new GridPoint2(1, 3))));
    }

    @Test
    public void startsMoveWhenTargetIsFree() {
        Tank tank = new Tank(new GridPoint2(1, 1));

        tank.tryStartMove(Direction.RIGHT, gameField);

        assertEquals(new GridPoint2(1, 1), tank.coordinates());
        assertEquals(new GridPoint2(2, 1), tank.destinationCoordinates());
        assertEquals(Direction.RIGHT, tank.direction());
    }

    @Test
    public void doesNotMoveIntoObstacleButKeepsRotationDirection() {
        Tank tank = new Tank(new GridPoint2(1, 2));

        tank.tryStartMove(Direction.UP, gameField);

        assertEquals(new GridPoint2(1, 2), tank.destinationCoordinates());
        assertEquals(Direction.UP, tank.direction());
    }

    @Test
    public void doesNotMoveOutsideLevel() {
        Tank tank = new Tank(new GridPoint2(0, 0));

        tank.tryStartMove(Direction.LEFT, gameField);

        assertEquals(new GridPoint2(0, 0), tank.destinationCoordinates());
        assertEquals(Direction.LEFT, tank.direction());
    }

    @Test
    public void finishesMoveAfterProgressReachesOne() {
        Tank tank = new Tank(new GridPoint2(1, 1));
        tank.tryStartMove(Direction.RIGHT, gameField);

        tank.update(0.4f, 0.4f);

        assertEquals(new GridPoint2(2, 1), tank.coordinates());
        assertEquals(1f, tank.movementProgress(), 0.0001f);
    }

    @Test
    public void dependsOnMovementEnvironmentAbstraction() {
        Tank tank = new Tank(new GridPoint2(1, 1));
        MovementEnvironment fakeEnvironment = new MovementEnvironment() {
            @Override
            public boolean isBlocked(GridPoint2 coordinates) {
                return false;
            }

            @Override
            public boolean isInside(GridPoint2 coordinates) {
                return true;
            }
        };

        tank.tryStartMove(Direction.UP, fakeEnvironment);

        assertEquals(new GridPoint2(1, 2), tank.destinationCoordinates());
    }
}
