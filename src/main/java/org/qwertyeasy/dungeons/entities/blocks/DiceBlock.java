package org.qwertyeasy.dungeons.entities.blocks;

import java.util.Random;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jspecify.annotations.Nullable;

public class DiceBlock extends Block {

  private final Random random = new Random();

  public EnumProperty<Direction> FACING = BlockStateProperties.FACING;

  private Player blockSetter;

  private int moveCounter = 0;

  private Direction placedDirection;

  private Direction rotateDirection;

  private BlockState currentState;

  public DiceBlock(Properties properties) {
    super(properties);
    this.registerDefaultState(
        this.stateDefinition.any().setValue(BlockStateProperties.FACING, Direction.UP));
  }

  @Override
  protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
    builder.add(BlockStateProperties.FACING);
  }

  @Override
  public void setPlacedBy(Level level, BlockPos blockPos, BlockState blockState,
      @Nullable LivingEntity livingEntity, ItemStack itemStack) {
    if (livingEntity == null) {
      return;
    }
    blockSetter = level.getNearestPlayer(livingEntity, 1);
    placedDirection = livingEntity.getDirection();
    rotateDirection = placedDirection;
    moveCounter = random.nextInt(3, 8);

    this.defaultBlockState()
        .setValue(BlockStateProperties.FACING, Direction.getRandom(RandomSource.create(6)));

    level.scheduleTick(blockPos, this, 2);
  }

  @Override
  protected void tick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos,
      RandomSource randomSource) {

    currentState = serverLevel.getBlockState(blockPos.relative(placedDirection));

    if (moveCounter > 1 && currentState.getCollisionShape(serverLevel, blockPos).isEmpty()) {
      serverLevel.removeBlock(blockPos, false);
      blockPos = blockPos.relative(placedDirection);
      while (serverLevel.isEmptyBlock(blockPos.below())) {
        blockPos = blockPos.below();
      }
      serverLevel.setBlock(
          blockPos,
          this.defaultBlockState()
              .setValue(BlockStateProperties.FACING, rotateDirection),
          Block.UPDATE_ALL
      );
      rotateDirection = rotateDirection.getCounterClockWise();
      moveCounter--;
      if(moveCounter == 1){
        serverLevel.scheduleTick(blockPos, this, 0);
      } else {
      serverLevel.scheduleTick(blockPos, this, 2);
      }
    }

    currentState = serverLevel.getBlockState(blockPos.relative(placedDirection));

    if (moveCounter == 1 || !currentState.getCollisionShape(serverLevel, blockPos).isEmpty()) {
      int randomVal = random.nextInt(1, 7);
      blockSetter.displayClientMessage(
          Component.literal("На игральной коcти выпало " + randomVal), true
      );
      switch (randomVal) {
        case 6 -> blockState = this.defaultBlockState()
            .setValue(BlockStateProperties.FACING, Direction.DOWN);
        case 5 -> blockState = this.defaultBlockState()
            .setValue(BlockStateProperties.FACING, Direction.WEST);
        case 4 -> blockState = this.defaultBlockState()
            .setValue(BlockStateProperties.FACING, Direction.EAST);
        case 3 -> blockState = this.defaultBlockState()
            .setValue(BlockStateProperties.FACING, Direction.NORTH);
        case 2 -> blockState = this.defaultBlockState()
            .setValue(BlockStateProperties.FACING, Direction.SOUTH);
        case 1 -> blockState = this.defaultBlockState()
            .setValue(BlockStateProperties.FACING, Direction.UP);
      }
      serverLevel.removeBlock(blockPos, false);
      serverLevel.setBlock(
          blockPos,
          blockState,
          Block.UPDATE_ALL
      );
    }
    blockSetter.playSound(SoundEvents.AMETHYST_BLOCK_STEP);
  }
}

