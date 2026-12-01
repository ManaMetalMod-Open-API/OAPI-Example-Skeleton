package club.starry.example;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.manametal.oapi.api.core.M3ApiRegisterEvent;
import net.manametal.oapi.api.core.common.M3Potion;
import net.manametal.oapi.api.features.M3Register;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * NOTE：此处需要使用 before:m3oapi 抢先载入以便于注册事件。详见 {@link preInit}
 *
 * @see Event
 */
@Mod(modid = ExampleMod.MODID, name = ExampleMod.NAME, dependencies = "before:m3oapi")
public class ExampleMod {
  public static final String MODID = "examplemod";
  public static final String NAME = "Example Mod";
  public static final String VERSION = "0.0.1";
  public static final Logger LOG = LogManager.getLogger(NAME);

  public static final M3Potion PINEAPPLE = new M3Potion("pineapple", "textures/effect/pineapple.png");

  @Mod.EventHandler
  public void preInit(final FMLPreInitializationEvent event) {
    FMLCommonHandler.instance().bus().register(new Event());
  }

  public static class Event {
    /**
     * 当事件开始，这里就可以开始注册我们需要向 M3 提交的内容了。
     */
    @SubscribeEvent
    public void onApiSetup(final M3ApiRegisterEvent.Start event) {
      M3Register.registerPotion(PINEAPPLE);
    }
  }
}
