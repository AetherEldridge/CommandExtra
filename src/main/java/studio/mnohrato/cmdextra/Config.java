package studio.mnohrato.cmdextra;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public final class Config
{
	public static final String DEFAULT_OUTPUT_PATH = "local/cmdextra";
	
	private static final ForgeConfigSpec.Builder BUILDER;
	private static final ForgeConfigSpec.ConfigValue< String > OUTPUT_PATH;
	private static final ForgeConfigSpec.ConfigValue< List< ? extends String > > OUTPUT_RECIPES;
	private static final ForgeConfigSpec.BooleanValue IGNORE_ISOLATED_MODS;
	private static final ForgeConfigSpec SPEC;
	
	public static final Predicate< Object > TAUTOLOGIC = o -> true;
	
	static
	{
		BUILDER = new ForgeConfigSpec.Builder( );
		OUTPUT_PATH = BUILDER
			.comment( "Directory where the commands write its files." )
			.comment( "Relative paths are resolved against the game directory." )
			.define( "output_path", DEFAULT_OUTPUT_PATH );
		BUILDER.push( "orecipes" );
		OUTPUT_RECIPES = BUILDER
			.comment( "Regexes of which recipes are output when loading." )
			.defineList( "output_recipes", List.of( ), TAUTOLOGIC );
		BUILDER.pop( );
		BUILDER.push( "dependency_graph" );
		IGNORE_ISOLATED_MODS = BUILDER
			.comment( "Whether /dependency_graph omits mods that have no dependency relationship with any other mod." )
			.comment( "Dependencies on forge and minecraft are ignored when checking this." )
			.define( "dependency_graph.ignore_isolated_mods", true );
		BUILDER.pop( );
		SPEC = BUILDER.build( );
	}
	
	@SubscribeEvent
	public static void onConfigLoad( ModConfigEvent event )
	{ }
	
	public static ForgeConfigSpec spec( )
	{
		return SPEC;
	}
	
	public static String getOutputPath( )
	{
		return OUTPUT_PATH.get( );
	}
	
	public static @NotNull List< Pattern > getOutputRecipes( )
	{
		List< Pattern > patterns = new ArrayList<>( );
		OUTPUT_RECIPES.get( ).forEach( recipe -> {
			try
			{
				patterns.add( Pattern.compile( recipe ) );
			}
			catch( PatternSyntaxException ignored )
			{
				CmdExtra.LOGGER.warn( "\"{}\" is not a valid regex", recipe );
			}
		} );
		return patterns;
	}
	
	public static boolean getDependencyGraphIgnoreIsolatedMods( )
	{
		try
		{
			return IGNORE_ISOLATED_MODS.get( );
		}
		catch( IllegalStateException ignored )
		{
			return true;
		}
	}
}
