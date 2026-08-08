package net.hgtlpbbi.techreborn;

import net.hgtlpbbi.techreborn.init.TRArmorMaterials;
import net.hgtlpbbi.techreborn.registry.BlockRegistry;
import net.hgtlpbbi.techreborn.registry.CreativeTabRegistry;
import net.hgtlpbbi.techreborn.registry.EquipmentRegistry;
import net.hgtlpbbi.techreborn.registry.ItemRegistry;
import net.hgtlpbbi.techreborn.registry.MachineRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;


@Mod(TechReborn.MOD_ID)
public class TechReborn {
    public static final String MOD_ID = "techreborn";

    public TechReborn(IEventBus modBus) {
        ItemRegistry.ITEMS.register(modBus);
        EquipmentRegistry.EQUIPMENT.register(modBus);
        TRArmorMaterials.ARMOR_MATERIALS.register(modBus);

        BlockRegistry.BLOCKS.register(modBus);
        BlockRegistry.BLOCK_ITEMS.register(modBus);

        MachineRegistry.BLOCKS.register(modBus);
        MachineRegistry.BLOCK_ITEMS.register(modBus);

        CreativeTabRegistry.TABS.register(modBus);
    }
}
