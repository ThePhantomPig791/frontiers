package net.phantompig.frontiers.entity;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.threetag.palladium.entity.data.PalladiumEntityData;

import java.util.HashMap;
import java.util.Optional;

@SuppressWarnings("NullableProblems")
public class FrontiersPlayerData extends PalladiumEntityData<Player, FrontiersPlayerData> {
    public static final Codec<FrontiersPlayerData> CODEC = CompoundTag.CODEC.xmap(FrontiersPlayerData::new, FrontiersPlayerData::save);

    private CompoundTag data;

    public HashMap<String, Float> concentration;

    public HashMap<String, Float> powerMastery;

    public FrontiersPlayerData(CompoundTag tag) {
        this.data = tag;
        this.concentration = new HashMap<>();
        tag.getCompound("Concentration").orElseGet(CompoundTag::new).forEach((s, t) -> concentration.put(s, t.asFloat().orElse(0f)));
        powerMastery = new HashMap<>();
        tag.getCompound("PowerMastery").orElseGet(CompoundTag::new).forEach((s, t) -> powerMastery.put(s, t.asFloat().orElse(0f)));
    }

    public CompoundTag save() {
        CompoundTag concTag = new CompoundTag();
        concentration.forEach(concTag::putFloat);
        this.data.put("Concentration", concTag);

        CompoundTag masteryTag = new CompoundTag();
        powerMastery.forEach(masteryTag::putFloat);
        this.data.put("PowerMastery", masteryTag);

        return data;
    }

    @Override
    public void copyFrom(PalladiumEntityData<Player, FrontiersPlayerData> source) {
        if (source instanceof FrontiersPlayerData old) {
            this.data = old.data.copy();
            this.concentration = new HashMap<>();
        }
    }

    @Override
    public Codec<FrontiersPlayerData> codec() {
        return CODEC;
    }

    public static FrontiersPlayerData get(Entity entity) {
        return PalladiumEntityData.get(entity, FrontiersEntityDataTypes.PLAYER_DATA.get());
    }


    public float getConcentration(String power) {
        return Optional.ofNullable(concentration.get(power)).orElse(0f);
    }
    public void addConcentration(String power, float value) {
        concentration.put(power, Math.clamp(this.getConcentration(power) + value, 0, 1));
    }

    public float getMastery(String power) {
        return Optional.ofNullable(powerMastery.get(power)).orElse(0f);
    }
    public void addMastery(String power, float value) {
        powerMastery.put(power, Math.clamp(this.getMastery(power) + value, 0, 1));
    }
}