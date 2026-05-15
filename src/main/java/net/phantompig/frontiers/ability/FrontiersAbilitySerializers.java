package net.phantompig.frontiers.ability;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.phantompig.frontiers.Frontiers;
import net.threetag.palladium.power.ability.AbilitySerializer;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

@SuppressWarnings("NullableProblems")
public class FrontiersAbilitySerializers {
    public static DeferredRegister<AbilitySerializer<?>> ABILITIES = DeferredRegister.create(PalladiumRegistryKeys.ABILITY_SERIALIZER, Frontiers.MOD_ID);

    public static DeferredHolder<AbilitySerializer<?>, ConcentrateOverTimeAbility.Serializer> CONCENTRATE_OVER_TIME = ABILITIES.register("concentrate_over_time", ConcentrateOverTimeAbility.Serializer::new);
    public static DeferredHolder<AbilitySerializer<?>, StartFlightAbility.Serializer> START_FLIGHT = ABILITIES.register("start_flight", StartFlightAbility.Serializer::new);
    public static DeferredHolder<AbilitySerializer<?>, AddPowerMasteryAbility.Serializer> ADD_POWER_MASTERY = ABILITIES.register("add_power_mastery", AddPowerMasteryAbility.Serializer::new);

    public static void init(IEventBus modEventBus) {
        ABILITIES.register(modEventBus);
    }
}
