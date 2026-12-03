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
import studio.mnohrato.cmdextra.Config;
import studio.mnohrato.cmdextra.commands.ORecipesCommand;
import studio.mnohrato.cmdextra.util.file.FileOutput;

import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

@SuppressWarnings(
	value = "NameDoesntMatchTargetClass"
)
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
		for( Map.Entry< ResourceLocation, JsonElement > entry : json.entrySet( ) )
		{
			ResourceLocation k = entry.getKey( );
			JsonElement v = entry.getValue( );
			
			Config.getOutputRecipes( ).forEach( pattern -> {
				if( !k.toString( ).matches( pattern.toString( ) ) ) return;
				CmdExtra.LOGGER.info( "Find recipe with id \"{}\" has the following data: \n{}", k, v );
				try
				{
					Path output = FileOutput.outputDirectory( "orecipes" );
					Path directory = output.resolve( k.getNamespace( ) );
					Path file = directory.resolve( "recipes/%s.json".formatted( k.getPath( ) ) );
					Files.createDirectories( file.getParent( ) );
					if( Files.notExists( file ) ) Files.createFile( file );
					try( BufferedWriter writer = Files.newBufferedWriter( file, StandardCharsets.UTF_8 ) )
					{
						writer.write( v.toString( ) );
					}
				}
				catch( Exception exception )
				{
					CmdExtra.LOGGER.error( "Failed to output: ", exception );
				}
			} );
		}
	}
}