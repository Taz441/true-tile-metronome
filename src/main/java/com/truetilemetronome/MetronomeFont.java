package com.truetilemetronome;

import java.awt.Font;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Font families offered in the config. The Java logical fonts are guaranteed to exist on every
 * system; CUSTOM lets the user type the name of any installed font.
 */
@Getter
@RequiredArgsConstructor
public enum MetronomeFont
{
	RUNESCAPE("RuneScape", null),
	SANS_SERIF("Sans-serif", Font.SANS_SERIF),
	SERIF("Serif", Font.SERIF),
	MONOSPACED("Monospaced", Font.MONOSPACED),
	CUSTOM("Custom", null);

	private final String displayName;

	/**
	 * Java font family name, or null for fonts that are resolved some other way.
	 */
	private final String familyName;

	@Override
	public String toString()
	{
		return displayName;
	}
}
