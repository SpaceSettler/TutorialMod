package net.Devon.tutorialmod.util;

import net.minecraftforge.common.ForgeConfigSpec;

public class ModCommonConfigs {
    //Defines the config for the mod
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Double> ENEMY_SPEED;
    public static final ForgeConfigSpec.ConfigValue<Integer> ENEMY_ATTACK;
    public static final ForgeConfigSpec.ConfigValue<Integer> ENEMY_HEALTH;

    static {
        BUILDER.push("Config");

        ENEMY_SPEED = BUILDER
                .comment("How fast the Bereft Soul moves")
                .defineInRange("maxSpeed", .5D, .1D, 5D);
        ENEMY_ATTACK = BUILDER
                .comment("How hard the Bereft Soul hits")
                .defineInRange("maxItemUseCount", 10, 1, 150);
        ENEMY_HEALTH = BUILDER
                .comment("How much health the Bereft Soul has")
                .defineInRange("maxHealth", 35, 1, 200);


        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
