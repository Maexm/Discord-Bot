package system;

import java.util.function.Predicate;

import discord4j.core.object.emoji.Emoji;

public class AutoReact extends Middleware {
	
	private final Emoji[] emojis;

	public AutoReact(MiddlewareConfig config, Predicate<DecompiledMessage> mayAccept, Emoji[] emojis){
		super(config, true, mayAccept);
		this.emojis = emojis;
	}
	
	public AutoReact(MiddlewareConfig config, Predicate<DecompiledMessage> mayAccept, Emoji emoji) {
		this(config, mayAccept, new Emoji[]{emoji});
	}

	@Override
	protected boolean handle() {
		if(!this.isTextCommand()){
			return true;
		}

		for(Emoji emoji : this.emojis){
			try{
				this.getMessage().getMessage().get().addReaction(emoji).block();
			}
			catch(Exception e){
				e.printStackTrace();
			}
		}
		
		return true;
	}
}
