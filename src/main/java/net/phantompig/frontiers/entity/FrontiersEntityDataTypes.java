package net.phantompig.frontiers.entity;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.phantompig.frontiers.Frontiers;
import net.threetag.palladium.entity.data.PalladiumEntityDataType;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

public class FrontiersEntityDataTypes {
    public static final DeferredRegister<PalladiumEntityDataType<?>> DATA_TYPES = DeferredRegister.create(PalladiumRegistryKeys.ENTITY_DATA_TYPE, Frontiers.MOD_ID);

    public static final DeferredHolder<PalladiumEntityDataType<?>, PalladiumEntityDataType<FrontiersPlayerData>> PLAYER_DATA = DATA_TYPES.register("player_data", () ->
            new PalladiumEntityDataType<>(FrontiersPlayerData.CODEC, PalladiumEntityDataType.FILTER_PLAYER)
    );

    public static void init(IEventBus modEventBus) {
        DATA_TYPES.register(modEventBus);
    }
}
