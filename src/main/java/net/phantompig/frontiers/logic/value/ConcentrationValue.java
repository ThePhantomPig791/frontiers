package net.phantompig.frontiers.logic.value;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.phantompig.frontiers.entity.FrontiersPlayerData;
import net.threetag.palladium.documentation.CodecDocumentationBuilder;
import net.threetag.palladium.logic.context.DataContext;
import net.threetag.palladium.logic.value.*;

import java.util.Optional;

public class ConcentrationValue extends FloatValue {
    public static final MapCodec<ConcentrationValue> CODEC = RecordCodecBuilder.mapCodec((instance) -> {
        return instance.group(Value.CODEC.fieldOf("power").forGetter(v -> v.power), modifyFunctionCodec()).apply(instance, ConcentrationValue::new);
    });

    public Value power;

    public ConcentrationValue(Value power, String molang) {
        super(molang);
        this.power = power;
    }

    @Override
    public float getFloat(DataContext dataContext) {
        return FrontiersPlayerData.get(dataContext.getEntity()).getConcentration(power.getAsString(dataContext));
    }

    @Override
    public ValueSerializer<?> getSerializer() {
        return FrontiersValueSerializers.CONCENTRATION.get();
    }

    public static class Serializer extends FloatValue.FloatSerializer<ConcentrationValue> {
        public Serializer() {
        }

        public MapCodec<ConcentrationValue> codec() {
            return ConcentrationValue.CODEC;
        }

        public void addDocumentation(CodecDocumentationBuilder<Value, ConcentrationValue> builder, HolderLookup.Provider provider) {
            builder.setName("Concentration").setDescription("Returns the concentration of the entity.").addExampleObject(new ConcentrationValue(new StaticValue("flight"), "this * 2"));
        }
    }
}
