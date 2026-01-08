package org.qwertyeasy.dungeons.client.initializers;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import org.qwertyeasy.dungeons.entities.structures.SmallCorridor;

public class ModStructurePieces {

  public static StructurePieceType SMALL_CORIDOR;

  public static void initialize(){
    SMALL_CORIDOR = StructurePieceType.
    Registry.register(
        Registries.STRUCTURE_PIECE,
        Identifier.fromNamespaceAndPath("dungeons", "small_coridor"),
        SmallCorridor::new
    );
  }
}
