package fr.estecka.axiomelytranerf.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import fr.estecka.axiomelytranerf.AxiomElytraNerfMod;


@Mixin(FireworkRocketItem.class)
public class FireworkRocketItemMixin
{
	@ModifyExpressionValue(
		method = "use",
		at = @At(
			value = "INVOKE",
			target = "net/minecraft/world/entity/player/Player.isFallFlying()Z"
		)
	)
	private boolean CanUseRocket(boolean isFallFying, @Local(argsOnly=true) Level world) {
		return isFallFying 
		    && world instanceof ServerLevel serverWorld
		    && serverWorld.getGameRules().get(AxiomElytraNerfMod.ROCKET_RULE)
		    ;
	}
}
