package ru.mipt.bit.platformer.command;

import ru.mipt.bit.platformer.model.Direction;
import ru.mipt.bit.platformer.model.Tank;

public class MoveTankCommand implements GameCommand {
    private final TankMoveService tankMoveService;
    private final Tank tank;
    private final Direction direction;

    public MoveTankCommand(TankMoveService tankMoveService, Tank tank, Direction direction) {
        this.tankMoveService = tankMoveService;
        this.tank = tank;
        this.direction = direction;
    }

    @Override
    public void execute() {
        tankMoveService.move(tank, direction);
    }
}
