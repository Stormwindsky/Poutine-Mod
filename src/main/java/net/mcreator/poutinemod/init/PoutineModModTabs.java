
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.poutinemod.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.poutinemod.PoutineModMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class PoutineModModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PoutineModMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
			tabData.accept(PoutineModModItems.FRENCH_FRIES.get());
			tabData.accept(PoutineModModItems.COOKED_FRIES.get());
			tabData.accept(PoutineModModItems.POUTINE.get());
			tabData.accept(PoutineModModItems.CHEESE_CURDS.get());
		}
	}
}
