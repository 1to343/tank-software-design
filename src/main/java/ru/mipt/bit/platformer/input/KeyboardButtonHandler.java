package ru.mipt.bit.platformer.input;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class KeyboardButtonHandler<T> {
    private final KeyState keyState;
    private final List<KeyBinding<T>> keyBindings = new ArrayList<>();

    public KeyboardButtonHandler(KeyState keyState) {
        this.keyState = keyState;
    }

    public KeyboardButtonHandler<T> addBinding(T action, int... keyCodes) {
        keyBindings.add(new KeyBinding<>(action, keyCodes));
        return this;
    }

    public Optional<T> findPressedAction() {
        for (KeyBinding<T> keyBinding : keyBindings) {
            for (int keyCode : keyBinding.keyCodes()) {
                if (keyState.isKeyPressed(keyCode)) {
                    return Optional.of(keyBinding.action());
                }
            }
        }
        return Optional.empty();
    }

    public List<KeyBinding<T>> keyBindings() {
        return Collections.unmodifiableList(keyBindings);
    }

    public static final class KeyBinding<T> {
        private final T action;
        private final int[] keyCodes;

        private KeyBinding(T action, int[] keyCodes) {
            this.action = action;
            this.keyCodes = keyCodes.clone();
        }

        public T action() {
            return action;
        }

        public int[] keyCodes() {
            return keyCodes.clone();
        }
    }
}
