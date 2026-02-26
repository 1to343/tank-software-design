package ru.mipt.bit.platformer.command;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.MovementEnvironment;
import ru.mipt.bit.platformer.model.Tank;

import java.util.Collection;

public class TankMovementEnvironment implements MovementEnvironment {
    private final GameField gameField;
    private final Collection<Tank> tanks;
    private final Tank movingTank;

    public TankMovementEnvironment(GameField gameField, Collection<Tank> tanks, Tank movingTank) {
        this.gameField = gameField;
        this.tanks = tanks;
        this.movingTank = movingTank;
    }

    @Override
    public boolean isBlocked(GridPoint2 coordinates) {
        if (gameField.isBlocked(coordinates)) {
            return true;
        }
        for (Tank tank : tanks) {
            if (tank == movingTank) {
                continue;
            }
            // If tank is moving, both current and destination cells are occupied.
            if (tank.coordinates().equals(coordinates) || tank.destinationCoordinates().equals(coordinates)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isInside(GridPoint2 coordinates) {
        return gameField.isInside(coordinates);
    }
}
