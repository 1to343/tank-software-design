package ru.mipt.bit.platformer.ai;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;
import ru.mipt.bit.platformer.command.GameCommand;
import ru.mipt.bit.platformer.command.TankMoveService;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.GameWorld;
import ru.mipt.bit.platformer.model.Tank;

import java.util.List;
import java.util.Random;

import static org.junit.Assert.assertEquals;

public class EnemyTankAiTest {
    @Test
    public void createsOneMoveCommandPerEnemyTank() {
        List<Tank> enemies = List.of(new Tank(new GridPoint2(1, 1)), new Tank(new GridPoint2(2, 2)));
        GameField field = new GameField(10, 8, List.of());
        GameWorld world = new GameWorld(field, new Tank(new GridPoint2(0, 0)), enemies);
        TankMoveService moveService = new TankMoveService(field, world.allTanks());

        List<GameCommand> commands = new EnemyTankAi(new Random(123)).createCommands(enemies, moveService, world);

        assertEquals(2, commands.size());
    }
}
