package ru.mipt.bit.platformer.command;

import ru.mipt.bit.platformer.model.GameWorld;
import ru.mipt.bit.platformer.model.Tank;

public class ShootTankCommand implements GameCommand {
    private final GameWorld gameWorld;
    private final Tank tank;

    public ShootTankCommand(GameWorld gameWorld, Tank tank) {
        this.gameWorld = gameWorld;
        this.tank = tank;
    }

    @Override
    public void execute() {
        gameWorld.shoot(tank);
    }
}
