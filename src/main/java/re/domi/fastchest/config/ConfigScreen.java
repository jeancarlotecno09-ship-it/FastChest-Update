package re.domi.fastchest.config;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public class ConfigScreen extends Screen
{
    private static final Component SCREEN_TITLE     = Component.literal("FastChest config");
    private static final Component GLOBAL_ON        = Component.literal("All chests simplified: ON");
    private static final Component GLOBAL_OFF       = Component.literal("All chests simplified: OFF");
    private static final Component NORMAL_ON        = Component.literal("  Normal chest: ON");
    private static final Component NORMAL_OFF       = Component.literal("  Normal chest: OFF");
    private static final Component ENDER_ON         = Component.literal("  Ender chest: ON");
    private static final Component ENDER_OFF        = Component.literal("  Ender chest: OFF");
    private static final Component TRAPPED_ON       = Component.literal("  Trapped chest: ON");
    private static final Component TRAPPED_OFF      = Component.literal("  Trapped chest: OFF");
    private static final Component COPPER_ON        = Component.literal("  Copper chest: ON");
    private static final Component COPPER_OFF       = Component.literal("  Copper chest: OFF");

    private final Screen parent;

    ConfigScreen(Screen parent)
    {
        super(SCREEN_TITLE);
        this.parent = parent;
    }

    @Override
    protected void init()
    {
        int centerX = this.width / 2;
        int startY = 30;
        int spacing = 24;

        // Toggle global
        this.addRenderableWidget(Button.builder(
            Config.simplifiedChest ? GLOBAL_ON : GLOBAL_OFF,
            button ->
            {
                Config.simplifiedChest = !Config.simplifiedChest;
                Config.write();
                button.setMessage(Config.simplifiedChest ? GLOBAL_ON : GLOBAL_OFF);
                Minecraft.getInstance().levelExtractor.allChanged();
            })
            .bounds(centerX - 110, startY, 220, 20)
            .build());

        // Toggle cofre normal
        this.addRenderableWidget(Button.builder(
            Config.simplifiedNormalChest ? NORMAL_ON : NORMAL_OFF,
            button ->
            {
                Config.simplifiedNormalChest = !Config.simplifiedNormalChest;
                Config.write();
                button.setMessage(Config.simplifiedNormalChest ? NORMAL_ON : NORMAL_OFF);
                Minecraft.getInstance().levelExtractor.allChanged();
            })
            .bounds(centerX - 110, startY + spacing, 220, 20)
            .build());

        // Toggle cofre del Ender
        this.addRenderableWidget(Button.builder(
            Config.simplifiedEnderChest ? ENDER_ON : ENDER_OFF,
            button ->
            {
                Config.simplifiedEnderChest = !Config.simplifiedEnderChest;
                Config.write();
                button.setMessage(Config.simplifiedEnderChest ? ENDER_ON : ENDER_OFF);
                Minecraft.getInstance().levelExtractor.allChanged();
            })
            .bounds(centerX - 110, startY + spacing * 2, 220, 20)
            .build());

        // Toggle cofre trampa
        this.addRenderableWidget(Button.builder(
            Config.simplifiedTrappedChest ? TRAPPED_ON : TRAPPED_OFF,
            button ->
            {
                Config.simplifiedTrappedChest = !Config.simplifiedTrappedChest;
                Config.write();
                button.setMessage(Config.simplifiedTrappedChest ? TRAPPED_ON : TRAPPED_OFF);
                Minecraft.getInstance().levelExtractor.allChanged();
            })
            .bounds(centerX - 110, startY + spacing * 3, 220, 20)
            .build());

        // Toggle cofre de cobre
        this.addRenderableWidget(Button.builder(
            Config.simplifiedCopperChest ? COPPER_ON : COPPER_OFF,
            button ->
            {
                Config.simplifiedCopperChest = !Config.simplifiedCopperChest;
                Config.write();
                button.setMessage(Config.simplifiedCopperChest ? COPPER_ON : COPPER_OFF);
                Minecraft.getInstance().levelExtractor.allChanged();
            })
            .bounds(centerX - 110, startY + spacing * 4, 220, 20)
            .build());

        // Botón Done
        this.addRenderableWidget(Button.builder(
            CommonComponents.GUI_DONE,
            button -> Minecraft.getInstance().setScreenAndShow(this.parent))
            .bounds(centerX - 100, this.height - 30, 200, 20)
            .build());
    }

    @Override
    public void onClose()
    {
        Minecraft.getInstance().setScreenAndShow(this.parent);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta)
    {
        super.extractRenderState(context, mouseX, mouseY, delta);
        context.centeredText(this.font, this.title, this.width / 2, 5, 0xFFFFFFFF);
    }
}