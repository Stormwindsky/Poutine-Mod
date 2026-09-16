
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.poutinemod.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;

import net.mcreator.poutinemod.item.PoutineItem;
import net.mcreator.poutinemod.item.PoutineBowlItem;
import net.mcreator.poutinemod.item.FrenchFriesItem;
import net.mcreator.poutinemod.item.CookedFriesItem;
import net.mcreator.poutinemod.item.CheeseCurdsItem;
import net.mcreator.poutinemod.item.BrownGravyPowderItem;
import net.mcreator.poutinemod.PoutineModMod;

public class PoutineModModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, PoutineModMod.MODID);
	public static final RegistryObject<Item> BROWN_GRAVY_POWDER = REGISTRY.register("brown_gravy_powder", () -> new BrownGravyPowderItem());
	public static final RegistryObject<Item> FRENCH_FRIES = REGISTRY.register("french_fries", () -> new FrenchFriesItem());
	public static final RegistryObject<Item> COOKED_FRIES = REGISTRY.register("cooked_fries", () -> new CookedFriesItem());
	public static final RegistryObject<Item> POUTINE_BOWL = REGISTRY.register("poutine_bowl", () -> new PoutineBowlItem());
	public static final RegistryObject<Item> POUTINE = REGISTRY.register("poutine", () -> new PoutineItem());
	public static final RegistryObject<Item> CHEESE_CURDS = REGISTRY.register("cheese_curds", () -> new CheeseCurdsItem());
	// Start of user code block custom items
	// End of user code block custom items
}
