
package net.mcreator.poutinemod.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class PoutineBowlItem extends Item {
	public PoutineBowlItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
