package net.phantompig.frontiers.ability;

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
import java.util.Optional;

public class AddPowerMasteryAbility extends Ability {
    public static final MapCodec<AddPowerMasteryAbility> CODEC = RecordCodecBuilder.mapCodec((instance) ->
            instance.group(Value.CODEC.fieldOf("power").forGetter(abil -> abil.power), Value.CODEC.optionalFieldOf("change", new StaticValue(0.00001f)).forGetter(abil -> abil.changePerTick), propertiesCodec(), stateCodec(), energyBarUsagesCodec()).apply(instance, AddPowerMasteryAbility::new)
    );

    public Value changePerTick, power;

    public AddPowerMasteryAbility(Value power, Value change, AbilityProperties properties, AbilityStateManager conditions, List<EnergyBarUsage> energyBarUsages) {
        super(properties, conditions, energyBarUsages);
        this.power = power;
        this.changePerTick = change;
    }

    public boolean tick(LivingEntity entity, AbilityInstance<?> abilityInstance, boolean enabled) {
        if (enabled) {
            DataContext context = DataContext.forAbility(entity, abilityInstance);
            final String power = this.power.getAsString(context);
            float mastery = FrontiersPlayerData.get(entity).getMastery(power);
            if (mastery < 1) {
                float change = this.changePerTick.getAsFloat(context) * abilityInstance.getAnimationTimerProgress(0);
                FrontiersPlayerData.get(entity).addMastery(power, change);
            }
        }
        return super.tick(entity, abilityInstance, enabled);
    }

    @Override
    public AbilitySerializer<?> getSerializer() {
        return FrontiersAbilitySerializers.ADD_POWER_MASTERY.get();
    }

    public static class Serializer extends AbilitySerializer<AddPowerMasteryAbility> {
        public Serializer() {
        }

        public MapCodec<AddPowerMasteryAbility> codec() {
            return AddPowerMasteryAbility.CODEC;
        }

        public void addDocumentation(CodecDocumentationBuilder<Ability, AddPowerMasteryAbility> builder, HolderLookup.Provider provider) {
            builder.setName("Add power mastery").setDescription("Increases the player's power mastery by a certain amount each tick.").addExampleObject(new AddPowerMasteryAbility(new StaticValue("flight"), new StaticValue(0.00001), AbilityProperties.BASIC, AbilityStateManager.EMPTY, List.of()));
        }
    }
}
