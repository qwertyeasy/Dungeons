package org.qwertyeasy.dungeons.client.initializers;

import java.util.function.Function;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.qwertyeasy.dungeons.Dungeons;
import org.qwertyeasy.dungeons.entities.blocks.DiceBlock;

public class ModBlocks {

  public static Block DARK_BLUE_TILE;

  public static DiceBlock DICE_BLOCK;

  public static void initialize() {
    DARK_BLUE_TILE = register("dark_blue_tile", Block::new, BlockBehaviour.Properties.of()
            .destroyTime(3f)
            .explosionResistance(4f)
            .sound(SoundType.AMETHYST)
            .requiresCorrectToolForDrops(),
        true);

    DICE_BLOCK = register("dice_block", DiceBlock::new, BlockBehaviour.Properties.of()
        .sound(SoundType.SCULK_SHRIEKER)
        .dynamicShape()
        .instabreak(),
        true);

    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS)
        .register(entry -> {
              entry.accept(DARK_BLUE_TILE);
              entry.accept(DICE_BLOCK);
            }
        );
  }

  private static <T extends Block> T register(String name, Function<BlockBehaviour.Properties, T> blockFactory, BlockBehaviour.Properties settings, boolean shouldRegisterItem) {

    ResourceKey<Block> blockKey = keyOfBlock(name);
    T block = blockFactory.apply(settings.setId(blockKey));

    if (shouldRegisterItem) {
      ResourceKey<Item> itemKey = keyOfItem(name);
      BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
      Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
    }
    return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
  }

  private static ResourceKey<Block> keyOfBlock(String name) {
    return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Dungeons.MOD_ID, name));
  }

  private static ResourceKey<Item> keyOfItem(String name) {
    return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Dungeons.MOD_ID, name));
  }
}
