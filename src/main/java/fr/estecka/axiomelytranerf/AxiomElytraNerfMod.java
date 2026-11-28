package fr.estecka.axiomelytranerf;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AxiomElytraNerfMod
implements ModInitializer
{
	static public final String MODID = "axiom-elytra-nerf";
	static public final Logger LOGGER = LoggerFactory.getLogger(MODID);

	static public final GameRuleCategory RULE_CATEGORY = GameRuleCategory.register(Identifier.fromNamespaceAndPath(MODID, "gamerules"));
	static public final GameRule<Boolean> ROCKET_RULE = GameRuleBuilder.forBoolean(false)
		.category(RULE_CATEGORY)
		.buildAndRegister(Identifier.fromNamespaceAndPath(MODID, "rocket-boost"))
		;


	@Override
	public void onInitialize() {
		// Static init
	}
}
