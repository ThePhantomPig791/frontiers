package net.phantompig.frontiers.logic.value;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.phantompig.frontiers.Frontiers;
import net.phantompig.frontiers.entity.FrontiersPlayerData;
import net.threetag.palladium.documentation.CodecDocumentationBuilder;
import net.threetag.palladium.logic.context.DataContext;
import net.threetag.palladium.logic.value.FloatValue;
import net.threetag.palladium.logic.value.StaticValue;
import net.threetag.palladium.logic.value.Value;
import net.threetag.palladium.logic.value.ValueSerializer;

import java.util.Optional;

public class PowerMasteryValue extends FloatValue {
    public static final MapCodec<PowerMasteryValue> CODEC = RecordCodecBuilder.mapCodec((instance) -> {
        return instance.group(Value.CODEC.fieldOf("power").forGetter(v -> v.power), modifyFunctionCodec()).apply(instance, PowerMasteryValue::new);
    });

    public Value power;

    public PowerMasteryValue(Value power, String molang) {
        super(molang);
        this.power = power;
    }

    @Override
    public float getFloat(DataContext dataContext) {
        return Optional.ofNullable(FrontiersPlayerData.get(dataContext.getEntity()).powerMastery.get(power.getAsString(dataContext))).orElse(0f);
    }

    @Override
    public ValueSerializer<?> getSerializer() {
        return FrontiersValueSerializers.POWER_MASTERY.get();
    }

    public static class Serializer extends FloatSerializer<PowerMasteryValue> {
        public Serializer() {
        }

        public MapCodec<PowerMasteryValue> codec() {
            return PowerMasteryValue.CODEC;
        }

        public void addDocumentation(CodecDocumentationBuilder<Value, PowerMasteryValue> builder, HolderLookup.Provider provider) {
            builder.setName("Concentration").setDescription("Returns the power mastery of the entity for a specific (Frontiers) power.").addExampleObject(new PowerMasteryValue(new StaticValue("flight"), "")).addExampleObject(new PowerMasteryValue(new StaticValue("flight"), "this * 2"));
        }
    }
}
