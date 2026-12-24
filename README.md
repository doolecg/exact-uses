# Exact Uses

Shows how many uses your tools, weapons and armour have left as a small number on the item, just above the durability bar.

- The number of uses left, e.g. `1061`, lined up with the left end of the bar.
- Everywhere the game draws items with their bar: hotbar, inventory, chests, crafting, creative.
- Same colour as the bar, green down to red, or one plain colour.
- Can show a percentage instead, hide the bar, or number brand new items too.
- From 10,000 up the number is shortened, e.g. `12k`.
- Items that do not wear out are left alone, including unbreakable ones. Bundles keep their own bar.
- Client-side only: no other mods needed, nothing needed on the server.

This source builds the NeoForge and Fabric jars for Minecraft 26.4.1.

## How it works

The mod draws the number just before the game draws an item's durability bar. The count is the item's maximum durability minus its damage. Enchantments such as Unbreaking are not counted in, so an enchanted tool lasts longer than the number says.

Percentages are rounded down, but an item that still works never shows less than `1%`.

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

## Building

Needs JDK 25. The Minecraft and NeoForge versions are set in `gradle.properties`, the Fabric Loader version in `ports/26.4.1-fabric/gradle.properties`.

    ./gradlew build
    ./gradlew -p ports/26.4.1-fabric build

The NeoForge jar is written to `build/libs`, the Fabric jar to `ports/26.4.1-fabric/build/libs`. Both are built from the same source in `src`.
