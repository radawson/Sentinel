package org.mcmonkey.sentinel.utilities;

import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.mcmonkey.sentinel.SentinelPlugin;
import org.mcmonkey.sentinel.targeting.SentinelTarget;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SentinelVersionCompat {

    /**
     * HashSets of Materials within a category.
     */
    public static final HashSet<Material> SWORD_MATERIALS = new HashSet<>(),
            PICKAXE_MATERIALS = new HashSet<>(),
            AXE_MATERIALS = new HashSet<>(),
            HELMET_MATERIALS = new HashSet<>(),
            CHESTPLATE_MATERIALS = new HashSet<>(),
            LEGGINGS_MATERIALS = new HashSet<>(),
            BOOTS_MATERIALS = new HashSet<>(),
            BOW_MATERIALS = new HashSet<>(),
            POTION_MATERIALS = new HashSet<>(),
            SKULL_MATERIALS = new HashSet<>(),
            OTHER_RANGED_MATERIALS = new HashSet<>(),
            TRANSPARENT_BLOCKS = new HashSet<>();

    /**
     * A map of weapon materials to their damage multipliers.
     */
    public static final Map<Material, Double> WEAPON_DAMAGE_MULTIPLIERS = new HashMap<>();

    /**
     * A map of armor materials to their protection multipliers.
     */
    public static final Map<Material, Double> ARMOR_PROTECTION_MULTIPLIERS = new HashMap<>();

    /**
     * Specific materials used by weapon helpers.
     */
    public static final Material MATERIAL_SNOW_BALL, MATERIAL_NETHER_STAR, MATERIAL_BLAZE_ROD;

    /**
     * Paper 26.3 is the only supported runtime, so every historical feature flag is enabled.
     */
    public static final boolean v1_8 = true, v1_9 = true, v1_10 = true, v1_11 = true, v1_12 = true,
            v1_13 = true, v1_14 = true, v1_15 = true, v1_16 = true, v1_17 = true, v1_18 = true,
            v1_19 = true, v1_20 = true, v1_21 = true, v26_1 = true, v26_2 = true, v26_3 = true, vFuture = false;

    static {
        SentinelTarget.SHULKERS = new SentinelTarget(new EntityType[]{EntityType.SHULKER}, "SHULKER");
        SentinelTarget.POLAR_BEARS = new SentinelTarget(new EntityType[]{EntityType.POLAR_BEAR}, "POLARBEAR", "POLAR_BEAR");
        SentinelTarget.VEXES = new SentinelTarget(new EntityType[]{EntityType.VEX}, "VEX", "VEXE");
        SentinelTarget.DONKEYS = new SentinelTarget(new EntityType[]{EntityType.DONKEY}, "DONKEY");
        SentinelTarget.LLAMAS = new SentinelTarget(new EntityType[]{EntityType.LLAMA}, "LLAMA");
        SentinelTarget.MULES = new SentinelTarget(new EntityType[]{EntityType.MULE}, "MULE");
        SentinelTarget.HUSKS = new SentinelTarget(new EntityType[]{EntityType.HUSK}, "HUSK");
        SentinelTarget.ELDER_GUARDIANS = new SentinelTarget(new EntityType[]{EntityType.ELDER_GUARDIAN}, "ELDER_GUARDIAN", "ELDERGUARDIAN");
        SentinelTarget.EVOKERS = new SentinelTarget(new EntityType[]{EntityType.EVOKER}, "EVOKER");
        SentinelTarget.SKELETON_HORSES = new SentinelTarget(new EntityType[]{EntityType.SKELETON_HORSE}, "SKELETON_HORSE", "SKELETONHORSE");
        SentinelTarget.STRAYS = new SentinelTarget(new EntityType[]{EntityType.STRAY}, "STRAY");
        SentinelTarget.ZOMBIE_VILLAGERS = new SentinelTarget(new EntityType[]{EntityType.ZOMBIE_VILLAGER}, "ZOMBIE_VILLAGER", "ZOMBIEVILLAGER");
        SentinelTarget.ZOMBIE_HORSES = new SentinelTarget(new EntityType[]{EntityType.ZOMBIE_HORSE}, "ZOMBIE_HORSE", "ZOMBIEHORSE");
        SentinelTarget.WITHER_SKELETONS = new SentinelTarget(new EntityType[]{EntityType.WITHER_SKELETON}, "WITHER_SKELETON", "WITHERSKELETON");
        SentinelTarget.VINDICATORS = new SentinelTarget(new EntityType[]{EntityType.VINDICATOR}, "VINDICATOR");
        SentinelTarget.PARROTS = new SentinelTarget(new EntityType[]{EntityType.PARROT}, "PARROT");
        SentinelTarget.ILLUSIONERS = new SentinelTarget(new EntityType[]{EntityType.ILLUSIONER}, "ILLUSIONER");
        SentinelTarget.DOLPHINS = new SentinelTarget(new EntityType[]{EntityType.DOLPHIN}, "DOLPHIN");
        SentinelTarget.DROWNED = new SentinelTarget(new EntityType[]{EntityType.DROWNED}, "DROWNED");
        SentinelTarget.COD = new SentinelTarget(new EntityType[]{EntityType.COD}, "COD");
        SentinelTarget.SALMON = new SentinelTarget(new EntityType[]{EntityType.SALMON}, "SALMON");
        SentinelTarget.PUFFERFISH = new SentinelTarget(new EntityType[]{EntityType.PUFFERFISH}, "PUFFERFISH", "PUFFERFISHE");
        SentinelTarget.TROPICAL_FISH = new SentinelTarget(new EntityType[]{EntityType.TROPICAL_FISH}, "TROPICAL_FISH", "TROPICALFISH", "TROPICAL_FISHE", "TROPICALFISHE");
        SentinelTarget.FISH = new SentinelTarget(new EntityType[]{EntityType.TROPICAL_FISH, EntityType.PUFFERFISH, EntityType.SALMON, EntityType.COD}, "FISH", "FISHE");
        SentinelTarget.PHANTOMS = new SentinelTarget(new EntityType[]{EntityType.PHANTOM}, "PHANTOM");
        SentinelTarget.TURTLES = new SentinelTarget(new EntityType[]{EntityType.TURTLE}, "TURTLE");
        SentinelTarget.RAVAGERS = new SentinelTarget(new EntityType[]{EntityType.RAVAGER}, "RAVAGER");
        SentinelTarget.PILLAGERS = new SentinelTarget(new EntityType[]{EntityType.PILLAGER}, "PILLAGER");
        SentinelTarget.CATS = new SentinelTarget(new EntityType[]{EntityType.CAT}, "CAT");
        SentinelTarget.PANDAS = new SentinelTarget(new EntityType[]{EntityType.PANDA}, "PANDA");
        SentinelTarget.TRADER_LLAMAS = new SentinelTarget(new EntityType[]{EntityType.TRADER_LLAMA}, "TRADER_LLAMA", "TRADERLLAMA");
        SentinelTarget.WANDERING_TRADERS = new SentinelTarget(new EntityType[]{EntityType.WANDERING_TRADER}, "WANDERING_TRADER", "WANDERINGTRADER", "TRADER");
        SentinelTarget.FOXES = new SentinelTarget(new EntityType[]{EntityType.FOX}, "FOX", "FOXE");
        SentinelTarget.BEES = new SentinelTarget(new EntityType[]{EntityType.BEE}, "BEE");
        SentinelTarget.HOGLINS = new SentinelTarget(new EntityType[]{EntityType.HOGLIN}, "HOGLIN");
        SentinelTarget.PIGLINS = new SentinelTarget(new EntityType[]{EntityType.PIGLIN}, "PIGLIN");
        SentinelTarget.STRIDERS = new SentinelTarget(new EntityType[]{EntityType.STRIDER}, "STRIDER");
        SentinelTarget.ZOGLINS = new SentinelTarget(new EntityType[]{EntityType.ZOGLIN}, "ZOGLIN");
        SentinelTarget.PIGLIN_BRUTE = new SentinelTarget(new EntityType[]{EntityType.PIGLIN_BRUTE}, "PIGLIN_BRUTE");
        SentinelTarget.ZOMBIFIED_PIGLINS = new SentinelTarget(new EntityType[]{EntityType.ZOMBIFIED_PIGLIN}, "ZOMBIFIED_PIGLIN", "ZOMBIFIEDPIGLIN", "ZOMBIE_PIGLIN", "ZOMBIEPIGLIN", "PIG_ZOMBIE", "PIGZOMBIE", "ZOMBIEPIGMAN", "ZOMBIEPIGMEN", "ZOMBIE_PIGMAN", "ZOMBIE_PIGMEN");
        SentinelTarget.GOATS = new SentinelTarget(new EntityType[]{EntityType.GOAT}, "GOAT");
        SentinelTarget.AXOLOTLS = new SentinelTarget(new EntityType[]{EntityType.AXOLOTL}, "AXOLOTL");
        SentinelTarget.GLOW_SQUIDS = new SentinelTarget(new EntityType[]{EntityType.GLOW_SQUID}, "GLOW_SQUID", "GLOWSQUID");
        SentinelTarget.TADPOLES = new SentinelTarget(new EntityType[]{EntityType.TADPOLE}, "TADPOLE");
        SentinelTarget.FROGS = new SentinelTarget(new EntityType[]{EntityType.FROG}, "FROG");
        SentinelTarget.ALLAYS = new SentinelTarget(new EntityType[]{EntityType.ALLAY}, "ALLAY");
        SentinelTarget.WARDENS = new SentinelTarget(new EntityType[]{EntityType.WARDEN}, "WARDEN");
        SentinelTarget.CAMELS = new SentinelTarget(new EntityType[]{EntityType.CAMEL}, "CAMEL");
        SentinelTarget.SNIFFERS = new SentinelTarget(new EntityType[]{EntityType.SNIFFER}, "SNIFFER");
        SentinelTarget.BREEZES = new SentinelTarget(new EntityType[]{EntityType.BREEZE}, "BREEZE");
        SentinelTarget.BOGGEDS = new SentinelTarget(new EntityType[]{EntityType.BOGGED}, "BOGGED", "BOGGEDSKELETON", "BOGGED_SKELETON");
        SentinelTarget.ARMADILLOS = new SentinelTarget(new EntityType[]{EntityType.ARMADILLO}, "ARMADILLO");
        SentinelTarget.CREAKINGS = new SentinelTarget(new EntityType[]{EntityType.CREAKING}, "CREAKING");
        SentinelTarget.HAPPY_GHASTS = new SentinelTarget(new EntityType[]{EntityType.HAPPY_GHAST}, "HAPPY_GHAST", "HAPPYGHAST");
        SentinelTarget.COPPER_GOLEMS = new SentinelTarget(new EntityType[]{EntityType.COPPER_GOLEM}, "COPPER_GOLEM", "COPPERGOLEM");
        SentinelTarget.NAUTILUSES = new SentinelTarget(new EntityType[]{EntityType.NAUTILUS}, "NAUTILUS", "NAUTILUSES");
        SentinelTarget.ZOMBIE_NAUTILUSES = new SentinelTarget(new EntityType[]{EntityType.ZOMBIE_NAUTILUS}, "ZOMBIE_NAUTILUS", "ZOMBIENAUTILUS");
        SentinelTarget.CAMEL_HUSKS = new SentinelTarget(new EntityType[]{EntityType.CAMEL_HUSK}, "CAMEL_HUSK", "CAMELHUSK");
        SentinelTarget.PARCHEDS = new SentinelTarget(new EntityType[]{EntityType.PARCHED}, "PARCHED");
        SentinelTarget.SULFUR_CUBES = new SentinelTarget(new EntityType[]{EntityType.SULFUR_CUBE}, "SULFUR_CUBE", "SULFURCUBE");

        SentinelTarget.PASSIVE_MOBS = new SentinelTarget(passiveMobs(), passiveNames());
        SentinelTarget.MONSTERS = new SentinelTarget(monsters(), "MONSTER");
        SentinelTarget.MOBS = new SentinelTarget(combine(passiveMobs(), monsters()), "MOB");

        TRANSPARENT_BLOCKS.add(getMaterial("LIGHT"));
        addAllMaterials(SWORD_MATERIALS, "NETHERITE_SWORD");
        WEAPON_DAMAGE_MULTIPLIERS.put(getMaterial("NETHERITE_SWORD"), 8.0);
        addAllMaterials(PICKAXE_MATERIALS, "NETHERITE_PICKAXE");
        addAllMaterials(AXE_MATERIALS, "NETHERITE_AXE");
        addAllMaterials(HELMET_MATERIALS, "NETHERITE_HELMET");
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("NETHERITE_HELMET"), 0.12);
        addAllMaterials(CHESTPLATE_MATERIALS, "NETHERITE_CHESTPLATE");
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("NETHERITE_CHESTPLATE"), 0.32);
        addAllMaterials(LEGGINGS_MATERIALS, "NETHERITE_LEGGINGS");
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("NETHERITE_LEGGINGS"), 0.24);
        addAllMaterials(BOOTS_MATERIALS, "NETHERITE_BOOTS");
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("NETHERITE_BOOTS"), 0.12);

        addAllMaterials(SWORD_MATERIALS, "DIAMOND_SWORD", "IRON_SWORD", "STONE_SWORD", "GOLDEN_SWORD", "WOODEN_SWORD");
        WEAPON_DAMAGE_MULTIPLIERS.put(getMaterial("DIAMOND_SWORD"), 7.0);
        WEAPON_DAMAGE_MULTIPLIERS.put(getMaterial("IRON_SWORD"), 6.0);
        WEAPON_DAMAGE_MULTIPLIERS.put(getMaterial("STONE_SWORD"), 5.0);
        WEAPON_DAMAGE_MULTIPLIERS.put(getMaterial("GOLDEN_SWORD"), 4.0);
        WEAPON_DAMAGE_MULTIPLIERS.put(getMaterial("WOODEN_SWORD"), 4.0);
        WEAPON_DAMAGE_MULTIPLIERS.put(getMaterial("TRIDENT"), 8.0);
        WEAPON_DAMAGE_MULTIPLIERS.put(getMaterial("BOOK"), 6.0);
        OTHER_RANGED_MATERIALS.add(getMaterial("TRIDENT"));
        addAllMaterials(PICKAXE_MATERIALS, "DIAMOND_PICKAXE", "IRON_PICKAXE", "STONE_PICKAXE", "GOLDEN_PICKAXE", "WOODEN_PICKAXE");
        allMaterialsTo(WEAPON_DAMAGE_MULTIPLIERS, PICKAXE_MATERIALS, 3.0);
        addAllMaterials(AXE_MATERIALS, "DIAMOND_AXE", "IRON_AXE", "STONE_AXE", "GOLDEN_AXE", "WOODEN_AXE");
        allMaterialsTo(WEAPON_DAMAGE_MULTIPLIERS, AXE_MATERIALS, 9.0);
        BOW_MATERIALS.add(getMaterial("BOW"));
        BOW_MATERIALS.add(getMaterial("CROSSBOW"));
        addAllMaterials(HELMET_MATERIALS, "DIAMOND_HELMET", "GOLDEN_HELMET", "IRON_HELMET", "LEATHER_HELMET", "CHAINMAIL_HELMET", "TURTLE_HELMET");
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("DIAMOND_HELMET"), 0.12);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("GOLDEN_HELMET"), 0.08);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("IRON_HELMET"), 0.08);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("LEATHER_HELMET"), 0.04);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("CHAINMAIL_HELMET"), 0.08);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("TURTLE_HELMET"), 0.08);
        addAllMaterials(CHESTPLATE_MATERIALS, "DIAMOND_CHESTPLATE", "GOLDEN_CHESTPLATE", "IRON_CHESTPLATE", "LEATHER_CHESTPLATE", "CHAINMAIL_CHESTPLATE");
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("DIAMOND_CHESTPLATE"), 0.32);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("GOLDEN_CHESTPLATE"), 0.20);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("IRON_CHESTPLATE"), 0.24);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("LEATHER_CHESTPLATE"), 0.12);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("CHAINMAIL_CHESTPLATE"), 0.20);
        addAllMaterials(LEGGINGS_MATERIALS, "DIAMOND_LEGGINGS", "GOLDEN_LEGGINGS", "IRON_LEGGINGS", "LEATHER_LEGGINGS", "CHAINMAIL_LEGGINGS");
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("DIAMOND_LEGGINGS"), 0.24);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("GOLDEN_LEGGINGS"), 0.12);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("IRON_LEGGINGS"), 0.20);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("LEATHER_LEGGINGS"), 0.08);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("CHAINMAIL_LEGGINGS"), 0.16);
        addAllMaterials(BOOTS_MATERIALS, "DIAMOND_BOOTS", "GOLDEN_BOOTS", "IRON_BOOTS", "LEATHER_BOOTS", "CHAINMAIL_BOOTS");
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("DIAMOND_BOOTS"), 0.12);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("GOLDEN_BOOTS"), 0.04);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("IRON_BOOTS"), 0.08);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("LEATHER_BOOTS"), 0.04);
        ARMOR_PROTECTION_MULTIPLIERS.put(getMaterial("CHAINMAIL_BOOTS"), 0.04);
        addAllMaterials(POTION_MATERIALS, "POTION", "LINGERING_POTION", "SPLASH_POTION");
        addAllMaterials(SKULL_MATERIALS, "WITHER_SKELETON_SKULL", "WITHER_SKELETON_WALL_SKULL");
        MATERIAL_SNOW_BALL = getMaterial("SNOWBALL");
        addAllMaterials(TRANSPARENT_BLOCKS, "CAVE_AIR", "VOID_AIR");
        MATERIAL_NETHER_STAR = getMaterial("NETHER_STAR");
        MATERIAL_BLAZE_ROD = getMaterial("BLAZE_ROD");
        for (Material mat : Material.values()) {
            if (mat.name().startsWith("LEGACY_") || !mat.isBlock()) {
                continue;
            }
            if (isSeeThrough(mat) || !mat.isSolid() || mat.name().contains("GLASS") || mat.name().contains("LEAVES") || mat.name().contains("FENCE") || mat.name().contains("SAPLING")) {
                TRANSPARENT_BLOCKS.add(mat);
            }
        }
        addAllMaterials(TRANSPARENT_BLOCKS, "COBWEB", "IRON_BARS", "FIRE", "AIR", "BARRIER", "WATER", "LAVA");
    }

    /**
     * Paper still exposes the historical transparent-material list used by Sentinel line-of-sight checks.
     * Slabs, stairs, and chests stay opaque for targeting.
     */
    @SuppressWarnings("removal")
    private static boolean isSeeThrough(Material mat) {
        return mat.isTransparent();
    }

    public static void init() {
        SentinelPlugin.instance.getLogger().info("Sentinel loaded for Paper 26.3.");
    }

    /**
     * Returns whether an item material is a valid weapon type.
     */
    public static boolean isWeapon(Material mat) {
        return WEAPON_DAMAGE_MULTIPLIERS.containsKey(mat)
                || POTION_MATERIALS.contains(mat)
                || BOW_MATERIALS.contains(mat)
                || SKULL_MATERIALS.contains(mat)
                || mat == MATERIAL_SNOW_BALL
                || mat == MATERIAL_BLAZE_ROD
                || mat == MATERIAL_NETHER_STAR;
    }

    /**
     * Returns whether an item is a valid ranged weapon type.
     */
    public static boolean isRangedWeapon(ItemStack item) {
        if (item == null) {
            return false;
        }
        Material mat = item.getType();
        return BOW_MATERIALS.contains(mat)
                || OTHER_RANGED_MATERIALS.contains(mat)
                || mat == MATERIAL_SNOW_BALL;
    }

    /**
     * Combines two arrays of EntityType values.
     */
    public static EntityType[] combine(EntityType[] a, EntityType... b) {
        EntityType[] types = new EntityType[a.length + b.length];
        System.arraycopy(a, 0, types, 0, a.length);
        System.arraycopy(b, 0, types, a.length, b.length);
        return types;
    }

    /**
     * Name array for passive mob types.
     */
    static String[] passiveNames() {
        return new String[]{"PASSIVE_MOB", "PASSIVEMOB", "GOODMOB", "GOOD_MOB", "FRIENDLYMOB", "FRIENDLY_MOB"};
    }

    static EntityType[] passiveMobs() {
        return new EntityType[]{
                EntityType.PIG, EntityType.OCELOT, EntityType.COW, EntityType.RABBIT, EntityType.SHEEP, EntityType.CHICKEN,
                EntityType.MOOSHROOM, EntityType.HORSE, EntityType.IRON_GOLEM, EntityType.SQUID, EntityType.GLOW_SQUID,
                EntityType.VILLAGER, EntityType.WOLF, EntityType.SNOW_GOLEM, EntityType.POLAR_BEAR, EntityType.DONKEY,
                EntityType.LLAMA, EntityType.MULE, EntityType.ZOMBIE_HORSE, EntityType.SKELETON_HORSE, EntityType.PARROT,
                EntityType.DOLPHIN, EntityType.COD, EntityType.SALMON, EntityType.PUFFERFISH, EntityType.TROPICAL_FISH,
                EntityType.TURTLE, EntityType.CAT, EntityType.PANDA, EntityType.TRADER_LLAMA, EntityType.WANDERING_TRADER,
                EntityType.FOX, EntityType.STRIDER, EntityType.GOAT, EntityType.AXOLOTL, EntityType.TADPOLE, EntityType.FROG,
                EntityType.ALLAY, EntityType.CAMEL, EntityType.SNIFFER, EntityType.ARMADILLO, EntityType.HAPPY_GHAST,
                EntityType.COPPER_GOLEM, EntityType.NAUTILUS
        };
    }

    static EntityType[] monsters() {
        return new EntityType[]{
                EntityType.GUARDIAN, EntityType.CREEPER, EntityType.SKELETON, EntityType.ZOMBIE,
                EntityType.MAGMA_CUBE, EntityType.SILVERFISH, EntityType.BAT, EntityType.BLAZE,
                EntityType.GHAST, EntityType.GIANT, EntityType.SLIME, EntityType.SPIDER, EntityType.CAVE_SPIDER, EntityType.ENDERMAN,
                EntityType.ENDERMITE, EntityType.WITHER, EntityType.ENDER_DRAGON, EntityType.WITCH,
                EntityType.SHULKER,
                EntityType.VEX, EntityType.HUSK, EntityType.ELDER_GUARDIAN,
                EntityType.EVOKER, EntityType.STRAY, EntityType.ZOMBIE_VILLAGER,
                EntityType.WITHER_SKELETON, EntityType.VINDICATOR,
                EntityType.ILLUSIONER,
                EntityType.DROWNED, EntityType.PHANTOM,
                EntityType.RAVAGER, EntityType.PILLAGER,
                EntityType.BEE,
                EntityType.HOGLIN, EntityType.PIGLIN, EntityType.ZOGLIN, EntityType.ZOMBIFIED_PIGLIN, EntityType.PIGLIN_BRUTE,
                EntityType.WARDEN, EntityType.BREEZE, EntityType.BOGGED,
                EntityType.CREAKING, EntityType.ZOMBIE_NAUTILUS, EntityType.CAMEL_HUSK, EntityType.PARCHED,
                EntityType.SULFUR_CUBE
        };
    }

    /**
     * Gets the Material instance for a name.
     */
    public static Material getMaterial(String name) {
        try {
            return Material.valueOf(name);
        }
        catch (IllegalArgumentException ex) {
            SentinelPlugin.instance.getLogger().warning("Sentinel loader failed to handle material name '" + name + "', that material will not function (REPORT THIS ERROR!)");
            return Material.valueOf("STICK");
        }
    }

    /**
     * Adds a list of named Materials to a set.
     */
    public static void addAllMaterials(Set<Material> set, String... matNames) {
        for (String mat : matNames) {
            set.add(getMaterial(mat));
        }
    }

    /**
     * Adds a set of materials to a map as keys with a specific value.
     */
    public static void allMaterialsTo(Map<Material, Double> map, Set<Material> set, Double val) {
        for (Material mat : set) {
            map.put(mat, val);
        }
    }
}
