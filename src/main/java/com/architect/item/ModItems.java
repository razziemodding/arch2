package com.architect.item;

import com.architect.ArchTrials;
import com.architect.item.custom.TestItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TridentItem;

import java.util.function.Function;

public class ModItems {
    //items
    public static final Item TEST = registerItem("test", TestItem::new, new Item.Properties());

    //weapns
    public static final Item WEAPON_ENERGY = registerItem(
            "w_energy",
            Item::new,
            new Item.Properties().sword(ToolMaterial.DIAMOND, 7f, 1.6f));
    public static final Item WEAPON_TIME = registerItem(
            "w_time",
            TridentItem::new,
            new Item.Properties()
    );
    public static final Item WEAPON_SPACE = registerItem(
            "w_space",
            MaceItem::new,
            new Item.Properties()
    );
    public static final Item WEAPON_ENTROPY = registerItem(
            "w_entropy",
            Item::new,
            new Item.Properties().spear(ToolMaterial.DIAMOND, 1.05F, 1.075F, 0.5F, 3.0F, 10.0F, 6.5F, 5.1F, 10.0F, 4.6F)
    );




    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static Item registerItem(String name, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        //make resourceKey
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, ArchTrials.id(name));

        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    /*
    private static Item registerItem(String name, Function<Item.Properties, Item> itemFactory) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, ArchTrials.id(name));

        return Registry.register(BuiltInRegistries.ITEM, itemKey, itemFactory.apply(new Item.Properties().setId(itemKey)));
    }
    */
    public static void regItems() {
        ArchTrials.LOGGER.info("helllooo!!! -doopter");
    }
}

