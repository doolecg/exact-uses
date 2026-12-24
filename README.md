<h1 align="center"><a href="https://www.curseforge.com/minecraft/mc-mods/exact-uses"><img src="media/banner.png" alt="Exact Uses"></a></h1>

<p align="center">Shows how many uses your tools, weapons and armour have left, right on the item.</p>

<p align="center">
<a href="https://www.curseforge.com/minecraft/mc-mods/exact-uses"><img src="https://img.shields.io/curseforge/dt/1850769?style=flat-square&label=downloads&labelColor=0f1113&color=FF7A00" alt="Downloads on CurseForge"></a>
<a href="https://www.curseforge.com/minecraft/mc-mods/exact-uses/files"><img src="https://img.shields.io/badge/Minecraft-26.4.1-FF7A00?style=flat-square&labelColor=0f1113" alt="Minecraft 26.4.1"></a>
<a href="LICENSE"><img src="https://img.shields.io/badge/licence-MIT-FF7A00?style=flat-square&labelColor=0f1113" alt="MIT licence"></a>
</p>

![The same hotbar without and with Exact Uses](media/before-after.png)

## What you get

- The exact number of uses left, e.g. `1061`, just above the durability bar.
- The same colour as the bar, green down to red.
- It works everywhere the game draws items: hotbar, inventory, chests, crafting, creative.
- From 10,000 up the number is shortened, e.g. `12k`.
- Items that do not wear out are left alone, and bundles keep their own bar.

<table>
<tr>
<td width="50%"><img src="media/inventory.png" alt="Numbers in the inventory"></td>
<td width="50%"><img src="media/percent.png" alt="Uses left and percentage"></td>
</tr>
<tr>
<td>Worn armour and tools in the bag get a number too.</td>
<td>Set <code>percent</code> to see a percentage instead.</td>
</tr>
</table>

<table>
<tr>
<td width="50%"><img src="media/colour.png" alt="Colours from green to red"></td>
<td width="50%"><img src="media/options.png" alt="Hidden bar, larger digits, one plain colour"></td>
</tr>
<tr>
<td>Green on a fresh tool, red on the last uses.</td>
<td>Hide the bar, make the digits bigger, or pick one colour.</td>
</tr>
</table>

## Config

Edit `config/exactuses.json`, then restart the game. The mod writes the file the first time it runs. There is no in-game settings screen.

| Option | Default | What it does |
| --- | --- | --- |
| `enabled` | `true` | Master switch. `false` restores the vanilla bar. |
| `percent` | `false` | Show what is left as a percentage instead of a count. |
| `hideBar` | `false` | `true` removes the vanilla bar and centres the number at the bottom of the slot. |
| `showUndamaged` | `false` | Also number items that have never been used. |
| `colored` | `true` | Use the bar's green-to-red colour. |
| `plainColor` | `"FFFFFF"` | Colour (RRGGBB) used when `colored` is off. |
| `shadow` | `true` | Drop shadow behind the number. |
| `scale` | `0.375` | Size of the digits, from `0.25` to `1.0`. On a low GUI scale they are never drawn thinner than one screen pixel. |

A `scale` or `plainColor` the mod cannot use is ignored and the default is used instead. If the file cannot be read, for example because it is not valid JSON or a value is of the wrong type, every option uses its default. Both are noted in the game's log.

## How it works

The mod draws the number just before the game draws an item's durability bar. The count is the item's maximum durability minus its damage. Enchantments such as Unbreaking are not counted in, so an enchanted tool lasts longer than the number says.

Percentages are rounded down, but an item that still works never shows less than `1%`.

## Download

Get it from [CurseForge](https://www.curseforge.com/minecraft/mc-mods/exact-uses/files). It is client-side only: put it in your own `mods` folder. No other mods are needed.

| Minecraft | Fabric | NeoForge | Forge |
| --- | :---: | :---: | :---: |
| 26.4.1 | Yes | Yes | |
| 26.4 | Yes | Yes | |
| 26.3 | Yes | Yes | Yes |
| 26.2 | Yes | Yes | Yes |
| 26.1.2 | Yes | Yes | Yes |
| 1.21.1 | Yes | Yes | Yes |

This repository holds the source of the 26.4.1 jars, version 1.0.1.

## Building

Needs JDK 25. The Minecraft and NeoForge versions are set in `gradle.properties`, the Fabric Loader version in `ports/26.4.1-fabric/gradle.properties`.

    ./gradlew build
    ./gradlew -p ports/26.4.1-fabric build

The NeoForge jar is written to `build/libs`, the Fabric jar to `ports/26.4.1-fabric/build/libs`. Both are built from the same source in `src`.

## Licence

[MIT](LICENSE). Use it in any modpack.
