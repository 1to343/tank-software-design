package ru.mipt.bit.platformer.command;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;
import ru.mipt.bit.platformer.model.Direction;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.Tank;
import ru.mipt.bit.platformer.model.TreeObstacle;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class TankMoveServiceTest {
    @Test
    public void commandMovesTankThroughService() {
        Tank player = new Tank(new GridPoint2(1, 1));
        GameField field = new GameField(10, 8, List.of(new TreeObstacle(new GridPoint2(5, 5))));
        TankMoveService service = new TankMoveService(field, List.of(player));

        new MoveTankCommand(service, player, Direction.RIGHT).execute();

        assertEquals(new GridPoint2(2, 1), player.destinationCoordinates());
    }

    @Test
    public void movingTankOccupiesCurrentAndDestinationCells() {
        Tank tankA = new Tank(new GridPoint2(1, 1));
        Tank tankB = new Tank(new GridPoint2(3, 1));
        GameField field = new GameField(10, 8, List.of());
        TankMoveService service = new TankMoveService(field, Arrays.asList(tankA, tankB));

        service.move(tankA, Direction.RIGHT);
        service.move(tankB, Direction.LEFT);

        assertEquals(new GridPoint2(2, 1), tankA.destinationCoordinates());
        // tankB must not move into tankA destination because it is considered occupied
        assertEquals(new GridPoint2(3, 1), tankB.destinationCoordinates());
    }

    @Test
    public void tankCannotLeaveFieldBoundary() {
        Tank tank = new Tank(new GridPoint2(0, 0));
        GameField field = new GameField(10, 8, List.of());
        TankMoveService service = new TankMoveService(field, List.of(tank));

        service.move(tank, Direction.LEFT);

        assertEquals(new GridPoint2(0, 0), tank.destinationCoordinates());
    }
}
