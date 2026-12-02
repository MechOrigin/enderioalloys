package net.secretasain.enderioalloys;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.secretasain.enderioalloys.config.ConfOptions;
import net.secretasain.enderioalloys.init.Blocks;
import net.secretasain.enderioalloys.init.Items;

@Mod("enderioalloys")
public class enderioalloys {
	
	public static final String MODID = "enderioalloys";
	public static final Logger LOGGER = LogManager.getLogger();

	public enderioalloys() {

        final IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

		ConfOptions.setup();

		Blocks.BLOCKS.register(modEventBus);
        Items.ITEMS.register(modEventBus);
		Items.addItems();
		Blocks.addBlocks();

		MinecraftForge.EVENT_BUS.register(this);
	}

}