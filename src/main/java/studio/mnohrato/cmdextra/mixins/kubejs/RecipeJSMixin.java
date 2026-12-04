package studio.mnohrato.cmdextra.mixins.kubejs;

import com.google.gson.JsonObject;
import dev.latvian.mods.kubejs.recipe.RecipeJS;
import dev.latvian.mods.kubejs.recipe.RecipesEventJS;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import studio.mnohrato.cmdextra.CmdExtra;
import studio.mnohrato.cmdextra.commands.ORecipesCommand;
import studio.mnohrato.cmdextra.util.file.RecipeOutput;

@Mixin(
	value = RecipeJS.class,
	remap = false
)
public abstract class RecipeJSMixin
{
	@Shadow
	public ResourceLocation id;
	@Shadow
	public JsonObject json;
	
	@Inject(
		method = "createRecipe()Lnet/minecraft/world/item/crafting/Recipe;",
		at = @At(
			value = "RETURN"
		)
	)
	private void onCreate( CallbackInfoReturnable< Recipe< ? > > cir )
	{
		if( !ORecipesCommand.isEnabled( ) )
		{
			CmdExtra.LOGGER.info( "ORecipes feature disabled, run \"orecipes true\" to turn it on." );
			return;
		}
		RecipeOutput.dump( "orecipes", this.id, this.json );
	}
}