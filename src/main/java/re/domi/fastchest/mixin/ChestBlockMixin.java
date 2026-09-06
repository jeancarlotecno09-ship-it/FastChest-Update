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

@Mixin(value = ChestBlock.class, priority = 1500)
public abstract class ChestBlockMixin extends AbstractChestBlock<ChestBlockEntity>
{
    @Override
    @Unique(silent = true)
    public RenderShape getRenderShape(BlockState state)
    {
        return super.getRenderShape(state);
    }

    @Inject(method = "getRenderShape", at = @At("HEAD"), cancellable = true)
    private void replaceRenderType(BlockState state, CallbackInfoReturnable<RenderShape> cir)
    {
        boolean shouldSimplify;

        if ((Object) this instanceof TrappedChestBlock)
            shouldSimplify = Config.simplifiedChest && Config.simplifiedTrappedChest;
        else if ((Object) this instanceof CopperChestBlock)
            shouldSimplify = Config.simplifiedChest && Config.simplifiedCopperChest;
        else
            shouldSimplify = Config.simplifiedChest && Config.simplifiedNormalChest;

        if (!shouldSimplify)
            cir.setReturnValue(RenderShape.INVISIBLE);
    }

    @Inject(method = "getTicker", at = @At("HEAD"), cancellable = true)
    private <T extends BlockEntity> void removeTicker(Level world, BlockState state, BlockEntityType<T> type, CallbackInfoReturnable<TickingBlockEntity> cir)
    {
        boolean shouldSimplify;

        if ((Object) this instanceof TrappedChestBlock)
            shouldSimplify = Config.simplifiedChest && Config.simplifiedTrappedChest;
        else if ((Object) this instanceof CopperChestBlock)
            shouldSimplify = Config.simplifiedChest && Config.simplifiedCopperChest;
        else
            shouldSimplify = Config.simplifiedChest && Config.simplifiedNormalChest;

        if (shouldSimplify)
            cir.setReturnValue(null);
    }

    @SuppressWarnings({"DataFlowIssue", "unused"})
    protected ChestBlockMixin(Properties settings, Supplier<BlockEntityType<? extends ChestBlockEntity>> entityTypeRetriever)
    {
        super(null, null);
    }
}