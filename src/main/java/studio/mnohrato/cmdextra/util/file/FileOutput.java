package studio.mnohrato.cmdextra.util.file;

import net.minecraftforge.fml.loading.FMLPaths;
import org.jetbrains.annotations.NotNull;
import studio.mnohrato.cmdextra.Config;

import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileOutput
{
	/**
	 * @return the configured output directory as an absolute, normalised path
	 */
	@NotNull
	public static Path outputDirectory( String... sub )
	{
		String configured;
		try
		{
			configured = Config.getOutputPath( );
		}
		catch( IllegalStateException ignored )
		{
			configured = Config.DEFAULT_OUTPUT_PATH;
		}
		
		if( configured == null || configured.isBlank( ) ) configured = Config.DEFAULT_OUTPUT_PATH;
		
		Path path;
		try
		{
			path = Paths.get( configured ).resolve( String.join( "/", sub ) );
		}
		catch( InvalidPathException exception )
		{
			throw new IllegalArgumentException( "Invalid output_path: " + configured, exception );
		}
		
		if( !path.isAbsolute( ) ) path = FMLPaths.GAMEDIR.get( ).resolve( path );
		
		return path.normalize( );
	}
	
	/**
	 * @return a path relative to the game directory when possible, otherwise its absolute form
	 */
	@NotNull
	public static String displayPath( @NotNull Path path )
	{
		try
		{
			Path gameDirectory = FMLPaths.GAMEDIR.get( ).toAbsolutePath( ).normalize( );
			Path absolute = path.toAbsolutePath( ).normalize( );
			if( absolute.startsWith( gameDirectory ) )
			{
				Path relative = gameDirectory.relativize( absolute );
				if( !relative.toString( ).isEmpty( ) ) return relative.toString( );
			}
			return absolute.toString( );
		}
		catch( Exception ignored )
		{
			return path.toString( );
		}
	}
}
