package net.phantompig.frontiers.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.phantompig.frontiers.Frontiers;

@SuppressWarnings("NullableProblems")
public class FrontiersItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Frontiers.MOD_ID);

    public static final DeferredItem<Item> EXAMPLE_ITEM = ITEMS.registerItem("example_item",
            Item::new
    );

    public static void init(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        CreativeModeTabs.init(modEventBus);
    }

    public static class CreativeModeTabs {
        public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Frontiers.MOD_ID);
        public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FRONTIERS = CREATIVE_MODE_TABS.register("frontiers", () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.frontiers"))
                .icon(() -> EXAMPLE_ITEM.get().getDefaultInstance())
                .displayItems((parameters, output) -> {
                    output.accept(EXAMPLE_ITEM.get());
                }).build());

        public static void init(IEventBus modEventBus) {
            CREATIVE_MODE_TABS.register(modEventBus);
        }
    }
}
