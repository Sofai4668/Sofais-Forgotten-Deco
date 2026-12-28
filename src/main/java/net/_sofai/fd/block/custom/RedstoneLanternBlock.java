package net._sofai.fd.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.redstone.ExperimentalRedstoneUtils;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;

public class RedstoneLanternBlock extends LanternBlock {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    public RedstoneLanternBlock(final BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(POWERED, false));
    }

    @Override
    protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(POWERED);
    }

    @Override
    protected InteractionResult useWithoutItem(final BlockState state, final Level level, final BlockPos pos, final Player player, final BlockHitResult hitResult) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        BlockState newState = state.cycle(POWERED);
        level.setBlock(pos, newState, Block.UPDATE_ALL);

        float pitch = newState.getValue(POWERED) ? 0.6F : 0.5F;
        level.playSound(null, pos, SoundEvents.LEVER_CLICK, SoundSource.BLOCKS, 0.3F, pitch);
        level.gameEvent(player, newState.getValue(POWERED) ? GameEvent.BLOCK_ACTIVATE : GameEvent.BLOCK_DEACTIVATE, pos);

        this.updateNeighbours(newState, level, pos);
        return InteractionResult.CONSUME;
    }

    @Override
    protected boolean isSignalSource(final BlockState state) {
        return true;
    }

    @Override
    protected int getSignal(final BlockState state, final BlockGetter level, final BlockPos pos, final Direction direction) {
        if (!state.getValue(POWERED)) {
            return 0;
        }
        Direction emitDir = state.getValue(HANGING) ? Direction.UP : Direction.DOWN;
        return direction == emitDir.getOpposite() ? 15 : 0;
    }

    @Override
    protected int getDirectSignal(final BlockState state, final BlockGetter level, final BlockPos pos, final Direction direction) {
        // Strong power strongly powers the solid block 1 block away, allowing it to power redstone 2 blocks away
        return this.getSignal(state, level, pos, direction);
    }

    @Override
    protected void affectNeighborsAfterRemoval(final BlockState state, final net.minecraft.server.level.ServerLevel level, final BlockPos pos, final boolean movedByPiston) {
        if (!movedByPiston && state.getValue(POWERED)) {
            this.updateNeighbours(state, level, pos);
        }
    }

    private void updateNeighbours(final BlockState state, final Level level, final BlockPos pos) {
        Direction emitDir = state.getValue(HANGING) ? Direction.UP : Direction.DOWN;
        Orientation orientation = ExperimentalRedstoneUtils.initialOrientation(level, emitDir, null);
        level.updateNeighborsAt(pos, this, orientation);
        level.updateNeighborsAt(pos.relative(emitDir), this, orientation);
    }
}