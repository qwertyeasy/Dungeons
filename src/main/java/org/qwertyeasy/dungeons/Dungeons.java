package org.qwertyeasy.dungeons;

import net.fabricmc.api.ModInitializer;
import org.qwertyeasy.dungeons.client.initializers.ModBlocks;
import org.qwertyeasy.dungeons.client.initializers.ModDoors;
import org.qwertyeasy.dungeons.client.initializers.ModItems;
import org.qwertyeasy.dungeons.client.initializers.ModStructurePieces;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Dungeons implements ModInitializer {

  public static final String MOD_ID = "dungeons";

  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

  @Override
  public void onInitialize() {
    ModItems.initialize();
    ModBlocks.initialize();
    ModDoors.initialize();
    ModStructurePieces.initialize();
  }
}
