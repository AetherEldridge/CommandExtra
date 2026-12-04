package studio.mnohrato.cmdextra.util.file;

import com.google.gson.JsonElement;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import studio.mnohrato.cmdextra.CmdExtra;
import studio.mnohrato.cmdextra.Config;

import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class RecipeOutput
{
	public static void dump( String dir, @NotNull Map< ResourceLocation, JsonElement > json )
	{
		for( Map.Entry< ResourceLocation, JsonElement > entry : json.entrySet( ) )
		{
			ResourceLocation k = entry.getKey( );
			JsonElement v = entry.getValue( );
			
			dump( dir, k, v );
		}
	}
	
	public static void dump( String dir, ResourceLocation k, JsonElement v )
	{
		Config.getOutputRecipes( ).forEach( pattern -> {
			if( !k.toString( ).matches( pattern.toString( ) ) ) return;
			CmdExtra.LOGGER.info( "Find recipe with id \"{}\" containing following data: \n{}", k, v );
			try
			{
				Path output = FileOutput.outputDirectory( dir );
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
