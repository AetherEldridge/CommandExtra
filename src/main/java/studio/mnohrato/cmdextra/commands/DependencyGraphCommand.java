package studio.mnohrato.cmdextra.commands;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.jetbrains.annotations.NotNull;

public class DependencyGraphCommand
{
	public static LiteralArgumentBuilder< CommandSourceStack > build( )
	{
		return Commands
			.literal( "dependency_graph" )
			.requires( source -> source.hasPermission( 2 ) )
			.executes( DependencyGraphCommand::execute )
			.then( Commands.argument( "state", BoolArgumentType.bool( ) ).executes( DependencyGraphCommand::execute ) );
	}
	
	private static int execute( @NotNull CommandContext< CommandSourceStack > context )
	{
		// todo
		return 0;
	}
}
