package org.mcmonkey.sentinel.utilities;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConfigUpdaterTest {

    @Test
    public void addsMissingKeysFromTheCurrentConfig() {
        String current = "random:\n    skull allowed: true\n";
        String correct = "random:\n    skull allowed: true\n    max health: 2000\n";
        String updated = ConfigUpdater.updateConfig(current, correct);
        assertNotNull(updated);
        assertTrue(updated.contains("max health"));
        assertTrue(updated.contains("times_changed"));
    }

    @Test
    public void leavesAMatchingConfigUnchanged() {
        String config = "random:\n    skull allowed: true\n";
        assertNull(ConfigUpdater.updateConfig(config, config));
    }
}
