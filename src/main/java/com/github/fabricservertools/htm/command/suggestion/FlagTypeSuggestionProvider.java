package com.github.fabricservertools.htm.command.suggestion;

import com.github.fabricservertools.htm.api.FlagType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.SuggestionProviders;

public final class FlagTypeSuggestionProvider {
	public static final SuggestionProvider<CommandSourceStack> INSTANCE = SuggestionProviders.serverOnly((server, context, builder) -> {
		String current = builder.getRemaining().toUpperCase();

		for (FlagType flag : FlagType.values()) {
			if (flag.getSerializedName().contains(current.toLowerCase())) {
				builder.suggest(flag.getSerializedName().toUpperCase());
			}
		}

		return builder.buildFuture();
	});

	private FlagTypeSuggestionProvider() {
	}
}
