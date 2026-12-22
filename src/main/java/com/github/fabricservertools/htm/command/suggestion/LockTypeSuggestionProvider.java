package com.github.fabricservertools.htm.command.suggestion;

import com.github.fabricservertools.htm.api.Lock;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Arrays;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;

public final class LockTypeSuggestionProvider {
	public static final SuggestionProvider<CommandSourceStack> INSTANCE = SuggestionProviders.serverOnly((server, context, builder) ->
			SuggestionContext.suggest(Arrays.stream(Lock.Type.values()).map(Lock.Type::uiName), builder)
	);

	private LockTypeSuggestionProvider() {
	}
}
