package org.qwertyeasy.dungeons.entities.structures;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Block.UpdateFlags;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

public class SmallCorridor extends StructurePiece {

  public SmallCorridor(StructurePieceType structurePieceType, int i, BoundingBox boundingBox) {
    super(structurePieceType, i, boundingBox);
  }

  @Override
  protected void addAdditionalSaveData(
      StructurePieceSerializationContext structurePieceSerializationContext,
      CompoundTag compoundTag) {
  }

  @Override
  public void postProcess(WorldGenLevel worldGenLevel, StructureManager structureManager,
      ChunkGenerator chunkGenerator, RandomSource randomSource, BoundingBox boundingBox,
      ChunkPos chunkPos, BlockPos blockPos) {

    StructureTemplateManager manager = worldGenLevel.getServer().getStructureManager();
    Identifier template = Identifier.fromNamespaceAndPath("dungeons", "small_coridor");
    StructureTemplate structureTemplate = manager.getOrCreate(template);

    BlockPos placementPos = boundingBox.getCenter();

    StructurePlaceSettings settings = new StructurePlaceSettings()
        .setMirror(Mirror.NONE)
        .setBoundingBox(boundingBox);

    structureTemplate.placeInWorld(worldGenLevel,
        placementPos,
        placementPos,
        settings,
        randomSource,
        Block.UPDATE_ALL
        );
  }
}
