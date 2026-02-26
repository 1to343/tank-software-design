package ru.mipt.bit.platformer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import ru.mipt.bit.platformer.ai.EnemyTankAi;
import ru.mipt.bit.platformer.ai.RandomTankSpawner;
import ru.mipt.bit.platformer.app.GameSessionFactory;
import ru.mipt.bit.platformer.input.GdxKeyState;
import ru.mipt.bit.platformer.level.FileLevelLayoutFactory;
import ru.mipt.bit.platformer.level.RandomLevelLayoutFactory;
import ru.mipt.bit.platformer.level.TextLevelLayoutParser;
import ru.mipt.bit.platformer.ui.HealthBarsVisibility;

import java.util.Random;

@Configuration
public class SpringAppConfig {
    private static final int DEFAULT_LEVEL_WIDTH = 10;
    private static final int DEFAULT_LEVEL_HEIGHT = 8;
    private static final int RANDOM_TREES_COUNT = 10;
    private static final String LEVEL_FILE_RESOURCE = "levels/level-4.txt";

    @Bean
    public Random random() {
        return new Random();
    }

    @Bean
    public TextLevelLayoutParser textLevelLayoutParser() {
        return new TextLevelLayoutParser();
    }

    @Bean
    public FileLevelLayoutFactory fileLevelLayoutFactory(TextLevelLayoutParser parser) {
        return new FileLevelLayoutFactory(LEVEL_FILE_RESOURCE, parser);
    }

    @Bean
    public RandomLevelLayoutFactory randomLevelLayoutFactory(Random random) {
        return new RandomLevelLayoutFactory(DEFAULT_LEVEL_WIDTH, DEFAULT_LEVEL_HEIGHT, RANDOM_TREES_COUNT, random);
    }

    @Bean
    public RandomTankSpawner randomTankSpawner(Random random) {
        return new RandomTankSpawner(random);
    }

    @Bean
    public EnemyTankAi enemyTankAi(Random random) {
        return new EnemyTankAi(random);
    }

    @Bean
    public GdxKeyState gdxKeyState() {
        return new GdxKeyState();
    }

    @Bean
    @Scope("prototype")
    public HealthBarsVisibility healthBarsVisibility() {
        return new HealthBarsVisibility();
    }

    @Bean
    public GameSessionFactory gameSessionFactory(
            FileLevelLayoutFactory fileLevelLayoutFactory,
            RandomLevelLayoutFactory randomLevelLayoutFactory,
            RandomTankSpawner randomTankSpawner,
            EnemyTankAi enemyTankAi,
            GdxKeyState gdxKeyState,
            org.springframework.beans.factory.ObjectProvider<HealthBarsVisibility> healthBarsVisibilityProvider
    ) {
        return new GameSessionFactory(
                fileLevelLayoutFactory,
                randomLevelLayoutFactory,
                randomTankSpawner,
                enemyTankAi,
                gdxKeyState,
                healthBarsVisibilityProvider
        );
    }
}
