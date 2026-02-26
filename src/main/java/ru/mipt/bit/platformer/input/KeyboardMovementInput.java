package ru.mipt.bit.platformer.input;

import com.badlogic.gdx.Gdx;
import ru.mipt.bit.platformer.model.Direction;

import java.util.Optional;

public class KeyboardMovementInput {
    public Optional<Direction> findPressedDirection() {
        for (Direction direction : Direction.values()) {
            for (int keyCode : direction.keyCodes()) {
                if (Gdx.input.isKeyPressed(keyCode)) {
                    return Optional.of(direction);
                }
            }
        }
        return Optional.empty();
    }
}
