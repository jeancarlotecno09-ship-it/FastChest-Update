package re.domi.fastchest.config;

import net.fabricmc.loader.api.FabricLoader;

import java.io.*;
import java.util.Properties;

@SuppressWarnings("CallToPrintStackTrace")
public class Config
{
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "fast-chest.properties");
    private static final String CONFIG_COMMENT = "FastChest config file";

    private static final String SIMPLIFIED_CHEST         = "simplifiedChest";
    private static final String SIMPLIFIED_NORMAL_CHEST  = "simplifiedNormalChest";
    private static final String SIMPLIFIED_ENDER_CHEST   = "simplifiedEnderChest";
    private static final String SIMPLIFIED_TRAPPED_CHEST = "simplifiedTrappedChest";
    private static final String SIMPLIFIED_COPPER_CHEST  = "simplifiedCopperChest";

    public static boolean simplifiedChest        = true;
    public static boolean simplifiedNormalChest  = true;
    public static boolean simplifiedEnderChest   = true;
    public static boolean simplifiedTrappedChest = true;
    public static boolean simplifiedCopperChest  = true;

    private static void read()
    {
        try
        {
            if (CONFIG_FILE.createNewFile())
            {
                write();
                return;
            }

            FileInputStream configInputStream = new FileInputStream(CONFIG_FILE);
            Properties properties = new Properties();
            properties.load(configInputStream);

            simplifiedChest        = "true".equals(properties.getProperty(SIMPLIFIED_CHEST, "true"));
            simplifiedNormalChest  = "true".equals(properties.getProperty(SIMPLIFIED_NORMAL_CHEST, "true"));
            simplifiedEnderChest   = "true".equals(properties.getProperty(SIMPLIFIED_ENDER_CHEST, "true"));
            simplifiedTrappedChest = "true".equals(properties.getProperty(SIMPLIFIED_TRAPPED_CHEST, "true"));
            simplifiedCopperChest  = "true".equals(properties.getProperty(SIMPLIFIED_COPPER_CHEST, "true"));
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    static void write()
    {
        try
        {
            FileOutputStream outputStream = new FileOutputStream(CONFIG_FILE);
            Properties properties = new Properties();
            properties.setProperty(SIMPLIFIED_CHEST,         Boolean.toString(simplifiedChest));
            properties.setProperty(SIMPLIFIED_NORMAL_CHEST,  Boolean.toString(simplifiedNormalChest));
            properties.setProperty(SIMPLIFIED_ENDER_CHEST,   Boolean.toString(simplifiedEnderChest));
            properties.setProperty(SIMPLIFIED_TRAPPED_CHEST, Boolean.toString(simplifiedTrappedChest));
            properties.setProperty(SIMPLIFIED_COPPER_CHEST,  Boolean.toString(simplifiedCopperChest));
            properties.store(outputStream, CONFIG_COMMENT);
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    static
    {
        read();
    }
}