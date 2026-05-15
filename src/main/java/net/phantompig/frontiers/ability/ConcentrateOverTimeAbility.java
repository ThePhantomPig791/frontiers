package net.phantompig.frontiers.ability;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.entity.LivingEntity;
import net.phantompig.frontiers.entity.FrontiersPlayerData;
import net.threetag.palladium.documentation.CodecDocumentationBuilder;
import net.threetag.palladium.logic.context.DataContext;
import net.threetag.palladium.logic.value.StaticValue;
import net.threetag.palladium.logic.value.Value;
import net.threetag.palladium.power.ability.*;
import net.threetag.palladium.power.energybar.EnergyBarUsage;

import java.util.List;

public class ConcentrateOverTimeAbility extends Ability {
    public static final MapCodec<ConcentrateOverTimeAbility> CODEC = RecordCodecBuilder.mapCodec((instance) ->
            instance.group(Value.CODEC.fieldOf("power").forGetter(abil -> abil.power), Value.CODEC.optionalFieldOf("change", new StaticValue(0.005f)).forGetter(abil -> abil.changePerTick), propertiesCodec(), stateCodec(), energyBarUsagesCodec()).apply(instance, ConcentrateOverTimeAbility::new)
    );

    public Value power, changePerTick;

    public ConcentrateOverTimeAbility(Value power, Value change, AbilityProperties properties, AbilityStateManager conditions, List<EnergyBarUsage> energyBarUsages) {
        super(properties, conditions, energyBarUsages);
        this.power = power;
        this.changePerTick = change;
    }

    public AbilitySerializer<ConcentrateOverTimeAbility> getSerializer() {
        return FrontiersAbilitySerializers.CONCENTRATE_OVER_TIME.get();
    }

    @Override
    public boolean tick(LivingEntity entity, AbilityInstance<?> abilityInstance, boolean enabled) {
        var context = DataContext.forAbility(entity, abilityInstance);
        String power = this.power.getAsString(context);
        float conc = FrontiersPlayerData.get(entity).getConcentration(power);
        if (enabled) {
            if (conc < 1) {
                final float change = this.changePerTick.getAsFloat(context) * abilityInstance.getAnimationTimerProgress(0);
                FrontiersPlayerData.get(entity).addConcentration(power, change);
            }
        } else {
            if (conc > 0) {
                final float change = this.changePerTick.getAsFloat(context);
                FrontiersPlayerData.get(entity).addConcentration(power, -change);
            }
        }
        return super.tick(entity, abilityInstance, enabled);
    }

    public static class Serializer extends AbilitySerializer<ConcentrateOverTimeAbility> {
        public Serializer() {
        }

        public MapCodec<ConcentrateOverTimeAbility> codec() {
            return ConcentrateOverTimeAbility.CODEC;
        }

        public void addDocumentation(CodecDocumentationBuilder<Ability, ConcentrateOverTimeAbility> builder, HolderLookup.Provider provider) {
            builder.setName("Concentrate Over Time").setDescription("Concentrates over time; increases/decreases by the specified amount per tick.").addExampleObject(new ConcentrateOverTimeAbility(new StaticValue("flight"), new StaticValue(0.005), AbilityProperties.BASIC, AbilityStateManager.EMPTY, List.of()));
        }
    }
}
