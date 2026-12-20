package com.truetilemetronome;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Keybind;
import net.runelite.client.config.Range;
import net.runelite.client.config.Units;

@ConfigGroup(TrueTileMetronomeConfig.GROUP)
public interface TrueTileMetronomeConfig extends Config
{
	String GROUP = "truetilemetronome";

	@ConfigSection(
		name = "Metronome settings",
		description = "How the tick counter behaves.",
		position = 0
	)
	String metronomeSection = "metronomeSection";

	@ConfigSection(
		name = "Font style",
		description = "How the tick number looks.",
		position = 1
	)
	String fontSection = "fontSection";

	// ---------------------------------------------------------------- Metronome settings

	@ConfigItem(
		keyName = "cycleLength",
		name = "Cycle length",
		description = "How many ticks to count before the counter loops (e.g. 4 for a 4-tick rhythm).",
		section = metronomeSection,
		position = 0
	)
	@Range(min = 1, max = 20)
	@Units(Units.TICKS)
	default int cycleLength()
	{
		return 4;
	}

	@ConfigItem(
		keyName = "resetHotkey",
		name = "Reset hotkey",
		description = "Press to restart the cycle on the current tick, so you can sync it to your own rhythm.",
		section = metronomeSection,
		position = 1
	)
	default Keybind resetHotkey()
	{
		return Keybind.NOT_SET;
	}

	@ConfigItem(
		keyName = "countDown",
		name = "Count down",
		description = "Count down from the cycle length to 1 instead of up from 1.",
		section = metronomeSection,
		position = 2
	)
	default boolean countDown()
	{
		return false;
	}

	@ConfigItem(
		keyName = "highlightTick",
		name = "Highlighted tick",
		description = "Which number is drawn in the highlight color, like a metronome's downbeat. Set to 0 to disable.",
		section = metronomeSection,
		position = 3
	)
	@Range(min = 0, max = 20)
	default int highlightTick()
	{
		return 1;
	}

	// ---------------------------------------------------------------- Font style

	@ConfigItem(
		keyName = "fontFamily",
		name = "Font",
		description = "Font used for the tick number. Choose Custom to use any font installed on your system.",
		section = fontSection,
		position = 0
	)
	default MetronomeFont fontFamily()
	{
		return MetronomeFont.RUNESCAPE;
	}

	@ConfigItem(
		keyName = "customFontName",
		name = "Custom font name",
		description = "Name of an installed font, e.g. Arial or Impact. Only used when Font is set to Custom. "
			+ "Falls back to a default font if it isn't installed.",
		section = fontSection,
		position = 1
	)
	default String customFontName()
	{
		return "Arial";
	}

	@ConfigItem(
		keyName = "fontSize",
		name = "Size",
		description = "Size of the tick number. The RuneScape font looks sharpest at 16 and multiples of 16.",
		section = fontSection,
		position = 2
	)
	@Range(min = 8, max = 72)
	default int fontSize()
	{
		return 16;
	}

	@ConfigItem(
		keyName = "fontBold",
		name = "Bold",
		description = "Draw the number in bold.",
		section = fontSection,
		position = 3
	)
	default boolean fontBold()
	{
		return true;
	}

	@ConfigItem(
		keyName = "fontItalic",
		name = "Italic",
		description = "Draw the number in italics.",
		section = fontSection,
		position = 4
	)
	default boolean fontItalic()
	{
		return false;
	}

	@Alpha
	@ConfigItem(
		keyName = "textColor",
		name = "Text color",
		description = "Color of the tick number.",
		section = fontSection,
		position = 5
	)
	default Color textColor()
	{
		return Color.CYAN;
	}

	@Alpha
	@ConfigItem(
		keyName = "highlightColor",
		name = "Highlight color",
		description = "Color of the number on the highlighted tick.",
		section = fontSection,
		position = 6
	)
	default Color highlightColor()
	{
		return Color.GREEN;
	}

	@ConfigItem(
		keyName = "textShadow",
		name = "Text shadow",
		description = "Draw a black shadow behind the number so it stays readable on any background.",
		section = fontSection,
		position = 7
	)
	default boolean textShadow()
	{
		return true;
	}

	@ConfigItem(
		keyName = "heightOffset",
		name = "Height offset",
		description = "Raise (positive) or lower (negative) the number relative to the ground of your tile.",
		section = fontSection,
		position = 8
	)
	@Range(min = -200, max = 400)
	default int heightOffset()
	{
		return 0;
	}
}
