package ru.mipt.bit.platformer.command;

import ru.mipt.bit.platformer.ui.HealthBarsVisibility;

public class ToggleHealthBarsCommand implements GameCommand {
    private final HealthBarsVisibility healthBarsVisibility;

    public ToggleHealthBarsCommand(HealthBarsVisibility healthBarsVisibility) {
        this.healthBarsVisibility = healthBarsVisibility;
    }

    @Override
    public void execute() {
        healthBarsVisibility.toggle();
    }
}
