package ru.mipt.bit.platformer.level;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class FileLevelLayoutFactory implements LevelLayoutFactory {
    private final String resourcePath;
    private final TextLevelLayoutParser parser;

    public FileLevelLayoutFactory(String resourcePath, TextLevelLayoutParser parser) {
        this.resourcePath = resourcePath;
        this.parser = parser;
    }

    @Override
    public LevelLayout createLevelLayout() {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Level resource not found: " + resourcePath);
            }
            String text = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            return parser.parse(text);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read level resource: " + resourcePath, e);
        }
    }
}
