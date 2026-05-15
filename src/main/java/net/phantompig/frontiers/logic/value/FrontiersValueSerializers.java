package net.phantompig.frontiers.logic.value;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.phantompig.frontiers.Frontiers;
import net.threetag.palladium.logic.value.ValueSerializer;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

@SuppressWarnings("NullableProblems")
public class FrontiersValueSerializers {
    public static final DeferredRegister<ValueSerializer<?>> VALUE_SERIALIZERS = DeferredRegister.create(PalladiumRegistryKeys.VALUE_SERIALIZER, Frontiers.MOD_ID);

    public static final DeferredHolder<ValueSerializer<?>, ConcentrationValue.Serializer> CONCENTRATION = VALUE_SERIALIZERS.register("concentration", ConcentrationValue.Serializer::new);
    public static final DeferredHolder<ValueSerializer<?>, PowerMasteryValue.Serializer> POWER_MASTERY = VALUE_SERIALIZERS.register("power_mastery", PowerMasteryValue.Serializer::new);

    public static void init(IEventBus modEventBus) {
        VALUE_SERIALIZERS.register(modEventBus);
    }
}
