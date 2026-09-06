package re.domi.fastchest.mixin;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.TrappedChestBlockEntity;
import net.minecraft.world.level.block.CopperChestBlock;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import re.domi.fastchest.config.Config;

@Mixin(BlockEntityRenderDispatcher.class)
public class BlockEntityRenderManagerMixin
{
    @Inject(method = "tryExtractRenderState", at = @At("HEAD"), cancellable = true)
    private void removeBlockEntityRenderer(BlockEntity blockEntity, float partialTick,
        ModelFeatureRenderer.CrumblingOverlay crumblingOverlay, boolean checkVisibility,
        CallbackInfoReturnable<BlockEntityRenderState> cir)
    {
        if (!Config.simplifiedChest) return;

        if (blockEntity instanceof TrappedChestBlockEntity)
        {
            if (Config.simplifiedTrappedChest)
                cir.setReturnValue(null);
        }
        else if (blockEntity instanceof EnderChestBlockEntity)
        {
            if (Config.simplifiedEnderChest)
                cir.setReturnValue(null);
        }
        else if (blockEntity instanceof ChestBlockEntity)
        {
            // Distinguimos cofre de cobre del normal por el tipo de bloque
            boolean isCopperChest = blockEntity.getLevel() != null
                && blockEntity.getBlockState().getBlock() instanceof CopperChestBlock;

            if (isCopperChest && Config.simplifiedCopperChest)
                cir.setReturnValue(null);
            else if (!isCopperChest && Config.simplifiedNormalChest)
                cir.setReturnValue(null);
        }
    }
}