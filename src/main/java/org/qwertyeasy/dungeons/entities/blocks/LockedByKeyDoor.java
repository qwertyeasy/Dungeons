package org.qwertyeasy.dungeons.entities.blocks;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;
import org.qwertyeasy.dungeons.client.initializers.ModDoors;
import org.qwertyeasy.dungeons.client.initializers.ModItems;

public class LockedByKeyDoor extends DoorBlock {

  private Set<BlockPos> openedDoorsSet = new HashSet<>();

  private String failMessage;

  SoundEvent doorFirstOpens = SoundEvents.TRIAL_SPAWNER_OPEN_SHUTTER;
  SoundEvent doorOpens = SoundEvents.COPPER_DOOR_OPEN;
  SoundEvent doorClosed = SoundEvents.IRON_TRAPDOOR_CLOSE;

  public LockedByKeyDoor(BlockSetType blockSetType, Properties properties) {
    super(blockSetType, properties);
  }

  public LockedByKeyDoor setFailMessage(String failMessage) {
    this.failMessage = failMessage;
    return this;
  }

  @Override
  protected InteractionResult useWithoutItem(
      BlockState blockState,
      Level level,
      BlockPos blockPos,
      Player player,
      BlockHitResult blockHitResult) {
    boolean doorKeyMatching = (blockState.is(ModDoors.RUBY_DOOR) && player.getMainHandItem().is(ModItems.RUBY_KEY)) ||
        (blockState.is(ModDoors.YELLOW_DOOR) && player.getMainHandItem().is(ModItems.YELLOW_KEY)) ||
        (blockState.is(ModDoors.GREEN_DOOR) && player.getMainHandItem().is(ModItems.GREEN_KEY)) ||
        (blockState.is(ModDoors.PURPLE_DOOR) && player.getMainHandItem().is(ModItems.PURPLE_KEY));
    boolean setContainsDoor = openedDoorsSet.contains(blockPos) ||
        openedDoorsSet.contains(blockPos.above()) ||
        openedDoorsSet.contains(blockPos.below());

    if(level.isClientSide()){
      if(doorKeyMatching){
        player.playSound(doorFirstOpens);
      } else if(setContainsDoor){
        player.playSound(doorOpens);
      } else {
        player.playSound(doorClosed);
      }
      return InteractionResult.CONSUME;
    }

    if(setContainsDoor){
      blockState = blockState.cycle(OPEN);
      level.setBlock(blockPos, blockState, 10);
      player.playSound(doorOpens);
      return InteractionResult.SUCCESS;
    } else if(doorKeyMatching){
        openedDoorsSet.add(blockPos);
        player.playSound(doorFirstOpens);
        player.displayClientMessage(Component.literal("The door is OPEN"), true);
        player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        return InteractionResult.CONSUME;
    } else {
      player.displayClientMessage(Component.literal(this.failMessage), true);
      player.playSound(doorClosed);
      return InteractionResult.CONSUME;
    }
  }

  @Override
  public @Nullable BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
    BlockPos blockPos = blockPlaceContext.getClickedPos();
    if(openedDoorsSet.contains(blockPos)){
      openedDoorsSet.remove(blockPos);
    }
    return super.getStateForPlacement(blockPlaceContext);
  }
}
