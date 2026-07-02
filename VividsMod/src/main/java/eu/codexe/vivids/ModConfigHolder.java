package eu.codexe.vivids;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ModConfigHolder {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue SPAWN_VIVIDS_IN_VILLAGES;
    public static final ForgeConfigSpec.BooleanValue SPAWN_VIVIDS_IN_CAMPS;
    public static final ForgeConfigSpec.IntValue VIVID_RAY_OVERHEAT_SHOTS;
    public static final ForgeConfigSpec.IntValue VIVID_RAY_COOLDOWN_TICKS;
    public static final ForgeConfigSpec.IntValue BATH_RAY_OVERHEAT_SHOTS;
    public static final ForgeConfigSpec.IntValue BATH_RAY_COOLDOWN_TICKS;
    public static final ForgeConfigSpec.IntValue VIVID_BABY_GROWTH_TICKS;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("world");
        SPAWN_VIVIDS_IN_VILLAGES = builder.comment("Allow Vivid Normal to spawn in villages.")
                .define("spawnVividsInVillages", true);
        SPAWN_VIVIDS_IN_CAMPS = builder.comment("Allow Vivid Normal to spawn in Vivid camps.")
                .define("spawnVividsInCamps", true);
        builder.pop();

        builder.push("weapons");
        VIVID_RAY_OVERHEAT_SHOTS = builder.comment("Shots before the Vivid Ray overheats.")
                .defineInRange("vividRayOverheatShots", 8, 1, 100);
        VIVID_RAY_COOLDOWN_TICKS = builder.comment("Cooldown ticks after overheating the Vivid Ray.")
                .defineInRange("vividRayCooldownTicks", 400, 20, 2000);
        BATH_RAY_OVERHEAT_SHOTS = builder.comment("Shots before the Bath Ray overheats.")
                .defineInRange("bathRayOverheatShots", 10, 1, 100);
        BATH_RAY_COOLDOWN_TICKS = builder.comment("Cooldown ticks after overheating the Bath Ray.")
                .defineInRange("bathRayCooldownTicks", 400, 20, 2000);
        builder.pop();

        builder.push("creatures");
        VIVID_BABY_GROWTH_TICKS = builder.comment("How long a Vivid baby takes to grow.")
                .defineInRange("vividBabyGrowthTicks", 24000, 200, 120000);
        builder.pop();

        SPEC = builder.build();
    }

    private ModConfigHolder() {
    }
}