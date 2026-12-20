package com.truetilemetronome;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

/**
 * Launches a RuneLite client with this plugin loaded, for local testing.
 * Run with: ./gradlew run (via your IDE) or run this class's main directly with the
 * program argument --developer-mode.
 */
public class TrueTileMetronomePluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(TrueTileMetronomePlugin.class);
		RuneLite.main(args);
	}
}
