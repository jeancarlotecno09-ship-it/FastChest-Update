package re.domi.fastchest;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.platform.InputConstants;
import re.domi.fastchest.config.ConfigScreen;

public class FastChestClient implements ClientModInitializer
{
    private static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(Identifier.fromNamespaceAndPath("fastchest", "main"));

    private static KeyMapping openConfigKey;

    @Override
    public void onInitializeClient()
    {
        openConfigKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.fastchest.open_config",
            InputConstants.KEY_F6,
            CATEGORY));

        ClientTickEvents.END_CLIENT_TICK.register(mc ->
        {
            while (openConfigKey.consumeClick())
            {
                mc.setScreenAndShow(new ConfigScreen(null));
            }
        });
    }
}
