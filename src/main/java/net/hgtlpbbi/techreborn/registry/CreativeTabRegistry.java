package net.hgtlpbbi.techreborn.registry;

import net.hgtlpbbi.techreborn.TechReborn;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CreativeTabRegistry {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TechReborn.MOD_ID);

    public static final Supplier<CreativeModeTab> COMPONENTS_TAB = TABS.register("components_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.techreborn.components"))
            .icon(() -> new ItemStack(ItemRegistry.REFINED_IRON_INGOT.get()))
            .displayItems((params, output) -> {
            })
            .build());

    public static final Supplier<CreativeModeTab> MACHINE_TAB = TABS.register("machine_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.techreborn.machine"))
            .icon(() -> new ItemStack(MachineRegistry.FUSION_CONTROL_COMPUTER.get()))
            .displayItems((params, output) -> {
                MachineRegistry.BLOCK_ITEMS.getEntries().forEach(entry -> output.accept(entry.get()));
            })
            .build());

    public static final Supplier<CreativeModeTab> EQUIPMENT_TAB = TABS.register("equipment_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.techreborn.equipment"))
            .icon(() -> new ItemStack(EquipmentRegistry.QUANTUM_CHESTPLATE.get()))
            .displayItems((params, output) -> {
                EquipmentRegistry.EQUIPMENT.getEntries().forEach(entry -> output.accept(entry.get()));
            })
            .build());

    public static final Supplier<CreativeModeTab> BLOCK_TAB = TABS.register("block_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.techreborn.block"))
            .icon(() -> new ItemStack(BlockRegistry.INDUSTRIAL_MACHINE_FRAME.get()))
            .displayItems((params, output) -> {
                BlockRegistry.BLOCK_ITEMS.getEntries().forEach(entry -> output.accept(entry.get()));
            })
            .build());

    public static final Supplier<CreativeModeTab> ITEM_TAB = TABS.register("item_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.techreborn.item"))
            .icon(() -> new ItemStack(ItemRegistry.ENERGY_FLOW_CHIP.get()))
            .displayItems((params, output) -> {
                ItemRegistry.ITEMS.getEntries().forEach(entry -> output.accept(entry.get()));
            })
            .build());
}
