package com.truetilemetronome;

import com.google.inject.Provides;
import javax.inject.Inject;
import net.runelite.api.GameState;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.client.callback.ClientThread;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.input.KeyManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.client.util.HotkeyListener;

@PluginDescriptor(
	name = "True-tile Metronome",
	description = "Displays a repeating tick counter on your true tile",
	tags = {"tick", "metronome", "true tile", "counter", "timing", "overlay"}
)
public class TrueTileMetronomePlugin extends Plugin
{
	@Inject
	private OverlayManager overlayManager;

	@Inject
	private TrueTileMetronomeOverlay overlay;

	@Inject
	private TrueTileMetronomeConfig config;

	@Inject
	private KeyManager keyManager;

	@Inject
	private ClientThread clientThread;

	/**
	 * Position in the cycle, always counting up 1..cycleLength. Only touched on the client thread.
	 * The "count down" option is applied when converting this to the displayed number.
	 */
	private int currentTick = 1;

	private final HotkeyListener resetHotkeyListener = new HotkeyListener(() -> config.resetHotkey())
	{
		@Override
		public void hotkeyPressed()
		{
			clientThread.invoke(() -> currentTick = 1);
		}
	};

	@Provides
	TrueTileMetronomeConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(TrueTileMetronomeConfig.class);
	}

	@Override
	protected void startUp()
	{
		currentTick = 1;
		overlayManager.add(overlay);
		keyManager.registerKeyListener(resetHotkeyListener);
	}

	@Override
	protected void shutDown()
	{
		overlayManager.remove(overlay);
		keyManager.unregisterKeyListener(resetHotkeyListener);
	}

	@Subscribe
	public void onGameTick(GameTick event)
	{
		currentTick = currentTick >= config.cycleLength() ? 1 : currentTick + 1;
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event)
	{
		// Always restart the cycle on login and world hops.
		if (event.getGameState() == GameState.LOGGED_IN)
		{
			currentTick = 1;
		}
	}

	@Subscribe
	public void onConfigChanged(ConfigChanged event)
	{
		if (!TrueTileMetronomeConfig.GROUP.equals(event.getGroup()))
		{
			return;
		}

		// Keep the counter valid if the cycle was shortened below the current position.
		if (currentTick > config.cycleLength())
		{
			currentTick = 1;
		}
	}

	/**
	 * The number to draw this frame, taking the "count down" option into account.
	 */
	int getDisplayedTick()
	{
		final int length = config.cycleLength();
		final int tick = Math.min(currentTick, length);
		return config.countDown() ? length - tick + 1 : tick;
	}
}
