package ru.mipt.bit.platformer.input;

import org.junit.Test;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class KeyboardButtonHandlerTest {
    @Test
    public void returnsFirstPressedAction() {
        FakeKeyState keyState = new FakeKeyState(2);
        KeyboardButtonHandler<String> handler = new KeyboardButtonHandler<String>(keyState)
                .addBinding("up", 1)
                .addBinding("right", 2, 3);

        Optional<String> action = handler.findPressedAction();

        assertEquals(Optional.of("right"), action);
    }

    @Test
    public void returnsEmptyWhenNothingPressed() {
        KeyboardButtonHandler<String> handler = new KeyboardButtonHandler<String>(new FakeKeyState())
                .addBinding("up", 1, 2);

        assertFalse(handler.findPressedAction().isPresent());
    }

    private static class FakeKeyState implements KeyState {
        private final Set<Integer> pressedKeys = new HashSet<>();

        private FakeKeyState(int... keyCodes) {
            for (int keyCode : keyCodes) {
                pressedKeys.add(keyCode);
            }
        }

        @Override
        public boolean isKeyPressed(int keyCode) {
            return pressedKeys.contains(keyCode);
        }
    }
}
