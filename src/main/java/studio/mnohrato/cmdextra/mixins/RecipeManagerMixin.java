package studio.mnohrato.cmdextra.mixins;

import com.google.gson.JsonElement;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.crafting.RecipeManager;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import studio.mnohrato.cmdextra.CmdExtra;
import studio.mnohrato.cmdextra.commands.ORecipesCommand;
import studio.mnohrato.cmdextra.util.file.RecipeOutput;

import java.util.Map;

@Mixin(
	value = RecipeManager.class
)
public abstract class RecipeManagerMixin
{
	@Inject(
		method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
		at = @At(
			value = "HEAD"
		)
	)
	private void onApply( @NotNull Map< ResourceLocation, JsonElement > json, ResourceManager rm, ProfilerFiller pf, CallbackInfo ci )
	{
		if( !ORecipesCommand.isEnabled( ) )
		{
			CmdExtra.LOGGER.info( "ORecipes feature disabled, run \"orecipes true\" to turn it on." );
			return;
		}
		RecipeOutput.dump( "orecipes", json );
	}
}