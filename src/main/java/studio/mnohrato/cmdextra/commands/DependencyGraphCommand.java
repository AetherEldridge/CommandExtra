package studio.mnohrato.cmdextra.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import studio.mnohrato.cmdextra.CmdExtra;
import studio.mnohrato.cmdextra.Config;
import studio.mnohrato.cmdextra.util.dependency.DependencyGraph;
import studio.mnohrato.cmdextra.util.file.FileOutput;

import java.nio.file.Path;

public class DependencyGraphCommand
{
	public static LiteralArgumentBuilder< CommandSourceStack > build( )
	{
		return Commands
			.literal( "dependency_graph" )
			.requires( source -> source.hasPermission( 2 ) )
			.executes( DependencyGraphCommand::execute );
	}
	
	private static int execute( @NotNull CommandContext< CommandSourceStack > context )
	{
		CommandSourceStack source = context.getSource( );
		
		try
		{
			Path outputDirectory = FileOutput.outputDirectory( "dependency_graph" );
			DependencyGraph.Result result = DependencyGraph.export( outputDirectory, Config.getDependencyGraphIgnoreIsolatedMods( ) );
			
			String displayPath = FileOutput.displayPath( result.file( ) );
			source.sendSuccess( ( ) -> Component.translatable( "commands.cmdextra.dependency_graph.success", result.nodes( ), result.edges( ), displayPath ), false );
			return 1;
		}
		catch( Exception exception )
		{
			CmdExtra.LOGGER.error( "Failed to write the dependency graph", exception );
			String message = exception.getMessage( ) == null ? exception.getClass( ).getSimpleName( ) : exception.getMessage( );
			source.sendFailure( Component.translatable( "commands.cmdextra.dependency_graph.write_failed", message ) );
			return 0;
		}
	}
}
