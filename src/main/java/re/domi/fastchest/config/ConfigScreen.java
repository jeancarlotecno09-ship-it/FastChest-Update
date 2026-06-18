package re.domi.fastchest.config;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public class ConfigScreen extends Screen
{
    private static final Component SCREEN_TITLE = Component.literal("FastChest config");
    private static final Component SIMPLIFIED_ON = Component.literal("Simplified chest: ON");
    private static final Component SIMPLIFIED_OFF = Component.literal("Simplified chest: OFF");

    private final Screen parent;

    ConfigScreen(Screen parent)
    {
        super(SCREEN_TITLE);
        this.parent = parent;
    }

    @Override
    protected void init()
    {
        this.addRenderableWidget(Button.builder(
            Config.simplifiedChest ? SIMPLIFIED_ON : SIMPLIFIED_OFF,
            button ->
            {
                Config.simplifiedChest = !Config.simplifiedChest;
                Config.write();
                button.setMessage(Config.simplifiedChest ? SIMPLIFIED_ON : SIMPLIFIED_OFF);

                Minecraft mc = Minecraft.getInstance();
                mc.levelExtractor.allChanged();
            })
            .bounds(this.width / 2 - 100, 50, 200, 20)
            .build());

        this.addRenderableWidget(Button.builder(
            CommonComponents.GUI_DONE,
            button ->
            {
                Minecraft.getInstance().setScreenAndShow(this.parent);
            })
            .bounds(this.width / 2 - 100, this.height - 50, 200, 20)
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