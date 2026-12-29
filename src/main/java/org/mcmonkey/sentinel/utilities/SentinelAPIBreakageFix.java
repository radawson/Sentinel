package org.mcmonkey.sentinel.utilities;

import org.bukkit.Particle;
import org.bukkit.attribute.Attribute;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;

/**
 * Paper 26.3 names for types that were renamed in earlier Minecraft APIs.
 */
public class SentinelAPIBreakageFix {

    public static final EntityType ENTITY_TYPE_MUSHROOM_COW = EntityType.MOOSHROOM;

    public static final EntityType ENTITY_TYPE_SNOWMAN = EntityType.SNOW_GOLEM;

    public static final EntityType ENTITY_TYPE_FIREWORK = EntityType.FIREWORK_ROCKET;

    public static final Enchantment ENCHANTMENT_DAMAGE_ALL = Enchantment.SHARPNESS;

    public static final Enchantment ENCHANTMENT_ARROW_DAMAGE = Enchantment.POWER;

    public static final Enchantment ENCHANTMENT_ARROW_FIRE = Enchantment.FLAME;

    public static final Enchantment ENCHANTMENT_PROTECTION_FIRE = Enchantment.FIRE_PROTECTION;

    public static final Particle PARTICLE_SPELL = Particle.EFFECT;

    public static final Attribute ATTRIBUTE_GENERIC_KNOCKBACK_RESISTANCE = Attribute.KNOCKBACK_RESISTANCE;
}
