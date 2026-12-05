# Mod UI Fixes for SB4

## Overview

Mod UI Fixes for SB4 is a small client-side mod made for the FTB StoneBlock 4 modpack. Several mods in the pack draw parts of their UI from fixed English text, so a resource pack cannot translate them. This mod patches those spots to read translation keys instead, and fixes a few related display issues. It adds no blocks, items or recipes, and it does not need to be installed on the server.

## Features

* **Translatable McJtyLib GUIs.** Labels, toggle buttons, window tooltips, tooltip lines and the "Press F1 for help" hint in McJtyLib-based mods (RFTools, XNet and others) are looked up as `moduifixes.mcjty.<original text>` keys, so a resource pack can translate them. When no key exists, the original English text is shown. A Korean translation is included.
* **No more icons over tooltip text.** Item icons in McJtyLib filter tooltips are given their own space instead of being drawn over the tooltip lines.
* **Mod names in Custom Machinery structure lists.** Blocks listed in a machine's structure requirements show the mod that adds them, for example `Casing (Mekanism)`, so blocks with the same name can be told apart.
* **Translatable Custom Machinery ranges.** Requirement ranges such as a recipe's required temperature ("Greater than 450.0", "Between 1 and 5") are read from `moduifixes.custommachinery.range.*` keys. Languages without these keys keep the original English text.
* **Translatable Refined Types resource names.** Refined Types shows its resource types (Soul, Source) as fixed English text in JEI and in storage screens. This mod makes them use Refined Types' own `misc.refinedtypes.resource_type.<name>` keys. Types without a key, such as FE, keep their original name.
* **Clickable Mekanism gauges in JEI.** In Mekanism's JEI recipes, fluid and chemical gauges took mouse clicks for themselves, so only the R/U keys showed a fluid's or chemical's recipes and uses. Left and right clicks on a gauge now work like on any other JEI ingredient.
* **Safe when mods change.** Every fix is optional. If a target mod is missing, or a new version no longer matches, that fix is skipped and the game loads normally.

## Screenshots

Left: without the mod. Right: with Mod UI Fixes 1.3.1.

**Custom Machinery structure list:** each block now shows the mod that adds it.
![Structure](art/compare/side/01_cm_structure.png)

**Mekanism gauges in JEI:** right-clicking the gold gauge in a Chemical Oxidizer recipe now opens gold's uses. Without the mod, nothing happens.
![Mekanism gauge click](art/compare/side/02_mek_jei_gauge_click.png)

The rest add translation keys for text that was hardcoded in English.

**McJtyLib filter tooltip:** the tooltip lines and F1 hint can be translated, and icons no longer cover the text.
![Filter tooltip](art/compare/side/04_filter_tooltip.png)

**Custom Machinery:** translated temperature range in JEI.
![Range](art/compare/side/06_cm_range.png)

**Refined Types:** translated resource type name.
![Refined Types](art/compare/side/07_refinedtypes.png)

More comparisons are in [`art/compare/side`](art/compare/side).

## Adding a language

Put a `<language>.json` file (for example `ja_jp.json`) in `assets/moduifixes/lang/`, either in a resource pack or in the mod itself. The easiest way is to copy `ko_kr.json` and change only the values.

* McJtyLib keys are `moduifixes.mcjty.<original English text>`. The key must match the original text exactly, including spaces, letter case and `§` color codes.
* Custom Machinery ranges use `moduifixes.custommachinery.range.*`.
* Refined Types names use Refined Types' own `misc.refinedtypes.resource_type.<name>` keys, which can go in the same file.

Any key you leave out shows the original English text.

## Compatibility

* Minecraft 1.21.1, NeoForge 21.1
* Client only
* Tested with McJtyLib 1.21-9.0.21, Custom Machinery 0.10.74, Refined Types 1.21.1-0.3.2, Mekanism 1.21.1-10.7.19.85 and JEI 19.69.0.456

## Building

Run `./gradlew build` (on Windows, `gradlew.bat build`) with JDK 21. The jar is written to `build/libs/moduifixes-sb4-<version>.jar`. The target mods are fetched from Modrinth's Maven as compile-only dependencies; their versions are set in `gradle.properties`.

`./gradlew runClient` starts a development client.

## License

All source code and assets are licensed under MIT.
