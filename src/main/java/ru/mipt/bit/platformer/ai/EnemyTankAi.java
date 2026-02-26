package ru.mipt.bit.platformer.ai;

import ru.mipt.bit.platformer.command.GameCommand;
import ru.mipt.bit.platformer.command.MoveTankCommand;
import ru.mipt.bit.platformer.command.ShootTankCommand;
import ru.mipt.bit.platformer.command.TankMoveService;
import ru.mipt.bit.platformer.model.Direction;
import ru.mipt.bit.platformer.model.GameWorld;
import ru.mipt.bit.platformer.model.Tank;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

public class EnemyTankAi {
    private final Random random;

    public EnemyTankAi(Random random) {
        this.random = random;
    }

    public List<GameCommand> createCommands(Collection<Tank> enemyTanks, TankMoveService tankMoveService, GameWorld gameWorld) {
        List<GameCommand> commands = new ArrayList<>();
        for (Tank enemyTank : enemyTanks) {
            if (random.nextInt(5) == 0) {
                commands.add(new ShootTankCommand(gameWorld, enemyTank));
            } else {
                Direction direction = Direction.values()[random.nextInt(Direction.values().length)];
                commands.add(new MoveTankCommand(tankMoveService, enemyTank, direction));
            }
        }
        return commands;
    }
}
