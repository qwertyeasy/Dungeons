package org.qwertyeasy.dungeons.client.initializers;

import java.util.function.Function;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Rarity;
import org.qwertyeasy.dungeons.Dungeons;

public class ModItems {

  public static Item RUBY;
  public static Item COIN;

  public static Item RUBY_KEY;
  public static Item YELLOW_KEY;
  public static Item GREEN_KEY;
  public static Item PURPLE_KEY;

  public static <GenericItem extends Item> GenericItem register(String name,
      Function<Item.Properties, GenericItem> itemFactory, Item.Properties settings) {

    ResourceKey<Item> itemKey = ResourceKey.create(
        Registries.ITEM, Identifier.fromNamespaceAndPath(Dungeons.MOD_ID, name));

    GenericItem item = itemFactory.apply(settings.setId(itemKey));

    Registry.register(BuiltInRegistries.ITEM, itemKey, item);

    return item;
  }

  public static void initialize() {
    RUBY = register("ruby", Item::new, new Properties()
        .rarity(Rarity.EPIC)
        .stacksTo(64));
    COIN = register("coin", Item::new, new Properties()
        .rarity(Rarity.UNCOMMON)
        .stacksTo(64));

    YELLOW_KEY = register("yellow_key", Item::new, new Properties()
        .rarity(Rarity.COMMON)
        .stacksTo(1));
    GREEN_KEY = register("green_key", Item::new, new Properties()
        .rarity(Rarity.UNCOMMON)
        .stacksTo(1));
    PURPLE_KEY = register("purple_key", Item::new, new Properties()
        .rarity(Rarity.RARE)
        .stacksTo(1));
    RUBY_KEY = register("ruby_key", Item::new, new Properties()
        .rarity(Rarity.EPIC)
        .stacksTo(1));


    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
        .register(entry -> {
              entry.accept(RUBY);
              entry.accept(COIN);

              entry.accept(YELLOW_KEY);
              entry.accept(GREEN_KEY);
              entry.accept(PURPLE_KEY);
              entry.accept(RUBY_KEY);
            }
        );
  }
}
