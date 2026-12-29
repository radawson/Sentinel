package org.mcmonkey.sentinel.utilities;

import org.bukkit.EntityEffect;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.IronGolem;
import org.bukkit.entity.Shulker;
import org.bukkit.event.inventory.InventoryEvent;

/**
 * Paper API helpers for actions that previously needed NMS reflection.
 */
public class SentinelNMSHelper {

    public static void init() {
        // Paper 26.3 exposes these actions on the Bukkit API.
    }

    public static void animateIronGolemSwing(IronGolem entity) {
        entity.playEffect(EntityEffect.ENTITY_ATTACK);
    }

    public static void setEndermanAngry(Enderman entity, boolean angry) {
        entity.setScreaming(angry);
        entity.setHasBeenStaredAt(angry);
    }

    public static void setShulkerPeek(Shulker entity, int peek) {
        entity.setPeek(peek / 100.0f);
    }

    /**
     * Gets the title of an inventory in an InventoryEvent.
     */
    public static String getInventoryTitle(InventoryEvent event) {
        return event.getView().getTitle();
    }
}
