package studio.mnohrato.cmdextra.commands;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

public class ORecipesCommand
{
	private static boolean enabled = false;
	
	public static LiteralArgumentBuilder< CommandSourceStack > build( )
	{
		return Commands
			.literal( "orecipes" )
			.requires( source -> source.hasPermission( 2 ) )
			.executes( ORecipesCommand::toggle )
			.then( Commands.argument( "state", BoolArgumentType.bool( ) ).executes( ORecipesCommand::toggle ) );
	}
	
	private static int toggle( @NotNull CommandContext< CommandSourceStack > context )
	{
		try
		{
			enabled = BoolArgumentType.getBool( context, "state" );
		}
		catch( IllegalArgumentException iaEx )
		{
			enabled = !enabled;
		}
		
		Entity executer = context.getSource( ).getEntity( );
		if( executer != null ) executer.sendSystemMessage( Component.translatable( "commands.cmdextra.orecipes.toggled_to", enabled ) );
		return 0;
	}
	
	public static void setEnabled( boolean enabled )
	{
		ORecipesCommand.enabled = enabled;
	}
	
	public static boolean isEnabled( )
	{
		return enabled;
	}
}
