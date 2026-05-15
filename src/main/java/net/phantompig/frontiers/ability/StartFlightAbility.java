package net.phantompig.frontiers.ability;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.entity.LivingEntity;
import net.threetag.palladium.documentation.CodecDocumentationBuilder;
import net.threetag.palladium.entity.data.PalladiumEntityDataType;
import net.threetag.palladium.entity.data.PalladiumEntityDataTypes;
import net.threetag.palladium.entity.flight.EntityFlightHandler;
import net.threetag.palladium.power.ability.*;
import net.threetag.palladium.power.energybar.EnergyBarUsage;

import java.util.List;

public class StartFlightAbility extends Ability {
    public static final MapCodec<StartFlightAbility> CODEC = RecordCodecBuilder.mapCodec((instance) ->
            instance.group(propertiesCodec(), stateCodec(), energyBarUsagesCodec()).apply(instance, StartFlightAbility::new)
    );

    public StartFlightAbility(AbilityProperties properties, AbilityStateManager stateManager, List<EnergyBarUsage> energyBarUsages) {
        super(properties, stateManager, energyBarUsages);
    }

    @Override
    public boolean tick(LivingEntity entity, AbilityInstance<?> abilityInstance, boolean enabled) {
        if (enabled) {
            EntityFlightHandler flight = (EntityFlightHandler)EntityFlightHandler.get(entity, (PalladiumEntityDataType)PalladiumEntityDataTypes.FLIGHT.get());
            if (!flight.isFlying()) {
                flight.startFlight();
            }
        }
        return super.tick(entity, abilityInstance, enabled);
    }

    @Override
    public AbilitySerializer<?> getSerializer() {
        return FrontiersAbilitySerializers.START_FLIGHT.get();
    }

    public static class Serializer extends AbilitySerializer<StartFlightAbility> {
        public Serializer() {
        }

        public MapCodec<StartFlightAbility> codec() {
            return StartFlightAbility.CODEC;
        }

        public void addDocumentation(CodecDocumentationBuilder<Ability, StartFlightAbility> builder, HolderLookup.Provider provider) {
            builder.setName("Start Flight").setDescription("Forces the entity to begin flight. Will not forcibly stop flight when disabled").addExampleObject(new StartFlightAbility(AbilityProperties.BASIC, AbilityStateManager.EMPTY, List.of()));
        }
    }
}
