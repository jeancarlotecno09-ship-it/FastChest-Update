package re.domi.fastchest.mixin;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.TickingBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import re.domi.fastchest.config.Config;

import java.util.function.Supplier;

@Mixin(value = TrappedChestBlock.class, priority = 1500)
public abstract class TrappedChestBlockMixin extends AbstractChestBlock<ChestBlockEntity>
{
    @Override
    @Unique(silent = true)
    public RenderShape getRenderShape(BlockState state)
    {
        return super.getRenderShape(state);
    }

    @SuppressWarnings({"DataFlowIssue", "unused"})
    protected TrappedChestBlockMixin(Properties settings, Supplier<BlockEntityType<? extends ChestBlockEntity>> entityTypeRetriever)
    {
        super(null, null);
    }
}