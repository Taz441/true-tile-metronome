package com.truetilemetronome;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.Perspective;
import net.runelite.api.Player;
import net.runelite.api.Point;
import net.runelite.api.coords.LocalPoint;
import net.runelite.api.coords.WorldPoint;
import net.runelite.client.ui.FontManager;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;

public class TrueTileMetronomeOverlay extends Overlay
{
	private final Client client;
	private final TrueTileMetronomePlugin plugin;
	private final TrueTileMetronomeConfig config;

	// The font is only rebuilt when one of the font settings actually changes.
	private Font cachedFont;
	private MetronomeFont cachedFamily;
	private String cachedCustomName;
	private int cachedSize;
	private boolean cachedBold;
	private boolean cachedItalic;

	@Inject
	private TrueTileMetronomeOverlay(Client client, TrueTileMetronomePlugin plugin, TrueTileMetronomeConfig config)
	{
		super(plugin);
		this.client = client;
		this.plugin = plugin;
		this.config = config;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ABOVE_SCENE);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		final Player player = client.getLocalPlayer();
		if (player == null)
		{
			return null;
		}

		// getWorldLocation() is the server-side ("true") tile, not the smoothly
		// interpolated position the player model is drawn at.
		final WorldPoint trueTile = player.getWorldLocation();
		if (trueTile == null)
		{
			return null;
		}

		final LocalPoint localPoint = LocalPoint.fromWorld(client.getTopLevelWorldView(), trueTile);
		if (localPoint == null)
		{
			return null;
		}

		final int tick = plugin.getDisplayedTick();
		final int highlight = config.highlightTick();
		final Color color = highlight > 0 && tick == highlight ? config.highlightColor() : config.textColor();
		final String text = Integer.toString(tick);

		final Font originalFont = graphics.getFont();
		graphics.setFont(getFont());

		final Point textPoint = Perspective.getCanvasTextLocation(client, graphics, localPoint, text, config.heightOffset());
		if (textPoint != null)
		{
			if (config.textShadow())
			{
				graphics.setColor(Color.BLACK);
				graphics.drawString(text, textPoint.getX() + 1, textPoint.getY() + 1);
			}
			graphics.setColor(color);
			graphics.drawString(text, textPoint.getX(), textPoint.getY());
		}

		graphics.setFont(originalFont);
		return null;
	}

	private Font getFont()
	{
		final MetronomeFont family = config.fontFamily();
		final String customName = config.customFontName();
		final int size = config.fontSize();
		final boolean bold = config.fontBold();
		final boolean italic = config.fontItalic();

		if (cachedFont != null
			&& family == cachedFamily
			&& size == cachedSize
			&& bold == cachedBold
			&& italic == cachedItalic
			&& (family != MetronomeFont.CUSTOM || customName.equals(cachedCustomName)))
		{
			return cachedFont;
		}

		final int style = (bold ? Font.BOLD : Font.PLAIN) | (italic ? Font.ITALIC : Font.PLAIN);
		final Font font;
		switch (family)
		{
			case RUNESCAPE:
			{
				// The RuneScape fonts ship regular and bold as separate files, so bold is picked
				// by choosing the file; italic is then synthesized on top.
				final Font base = bold ? FontManager.getRunescapeBoldFont() : FontManager.getRunescapeFont();
				font = base.deriveFont(italic ? base.getStyle() | Font.ITALIC : base.getStyle(), (float) size);
				break;
			}
			case CUSTOM:
				// Java substitutes a default font if this name isn't installed.
				font = new Font(customName, style, size);
				break;
			default:
				font = new Font(family.getFamilyName(), style, size);
				break;
		}

		cachedFont = font;
		cachedFamily = family;
		cachedCustomName = customName;
		cachedSize = size;
		cachedBold = bold;
		cachedItalic = italic;
		return font;
	}
}
