package org.qwertyeasy.dungeons.client.initializers;

import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import org.qwertyeasy.dungeons.Dungeons;
import org.qwertyeasy.dungeons.entities.blocks.LockedByKeyDoor;

public class ModDoors {

  public static Block RUBY_DOOR;
  public static Block YELLOW_DOOR;
  public static Block GREEN_DOOR;
  public static Block PURPLE_DOOR;

  public static void initialize(){
    RUBY_DOOR = register("ruby_door").setFailMessage("Opens only with Ruby Key");
    YELLOW_DOOR = register("yellow_door").setFailMessage("Opens only with Yellow Key");
    GREEN_DOOR = register("green_door").setFailMessage("Opens only with Green Key");
    PURPLE_DOOR = register("purple_door").setFailMessage("Opens only with Purple Key");

    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS)
        .register(entry -> {
              entry.accept(RUBY_DOOR);
              entry.accept(YELLOW_DOOR);
              entry.accept(GREEN_DOOR);
              entry.accept(PURPLE_DOOR);
            }
        );
  }

  public static LockedByKeyDoor register(String name){

    LockedByKeyDoor door = new LockedByKeyDoor(
        BlockSetType.POLISHED_BLACKSTONE,
        Blocks.CHERRY_DOOR.properties()
            .sound(SoundType.TRIAL_SPAWNER)
            .dynamicShape()
    );

    BlockRenderLayerMap.putBlock(door, ChunkSectionLayer.CUTOUT);

    ResourceKey<Block> blockKey = keyOfBlock(name);
    ResourceKey<Item> itemKey = keyOfItem(name);

    BlockItem blockItem = new BlockItem(door, new Item.Properties().setId(itemKey));
    Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);

    return Registry.register(BuiltInRegistries.BLOCK, blockKey, door);
  }

  private static ResourceKey<Block> keyOfBlock(String name) {
    return ResourceKey.create(
        Registries.BLOCK, Identifier.fromNamespaceAndPath(Dungeons.MOD_ID, name));
  }

  private static ResourceKey<Item> keyOfItem(String name) {
    return ResourceKey
        .create(Registries.ITEM, Identifier.fromNamespaceAndPath(Dungeons.MOD_ID, name));
  }
}
