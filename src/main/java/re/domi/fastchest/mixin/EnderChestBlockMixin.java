package re.domi.fastchest.mixin;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import re.domi.fastchest.config.Config;

import java.util.function.Supplier;

@Mixin(value = EnderChestBlock.class, priority = 1500)
public abstract class EnderChestBlockMixin extends AbstractChestBlock<EnderChestBlockEntity>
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
        if (!Config.simplifiedChest || !Config.simplifiedEnderChest)
        {
            cir.setReturnValue(RenderShape.INVISIBLE);
        }
    }

    @Inject(method = "getTicker", at = @At("HEAD"), cancellable = true)
    private <T extends BlockEntity> void removeTicker(Level world, BlockState state, BlockEntityType<T> type, CallbackInfoReturnable<TickingBlockEntity> cir)
    {
        if (Config.simplifiedChest && Config.simplifiedEnderChest)
        {
            cir.setReturnValue(null);
        }
    }

    @SuppressWarnings({"DataFlowIssue", "unused"})
    protected EnderChestBlockMixin(Properties settings, Supplier<BlockEntityType<? extends ChestBlockEntity>> entityTypeRetriever)
    {
        super(null, null);
    }
}