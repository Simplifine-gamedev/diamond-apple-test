# Diamond Apple Test

A Minecraft Fabric 1.21.1 mod that adds a powerful Diamond Apple item to the game.

## Features

The Diamond Apple is a new food item that provides significant buffs when consumed:

- **Nutrition**: 6 hunger points (3 full hunger icons)
- **Saturation**: 1.2x modifier (high saturation, keeps you full longer)
- **Always Edible**: Can be eaten even when your hunger bar is full

### Status Effects

When eaten, the Diamond Apple grants these powerful effects:

| Effect | Level | Duration |
|--------|-------|----------|
| Regeneration | II | 10 seconds |
| Resistance | I | 2 minutes 30 seconds |
| Absorption | II | 2 minutes |

The combination of regeneration and resistance makes this an excellent emergency healing item, while absorption provides extra hearts for a buffer against damage.

## Installation

### Requirements
- Minecraft 1.21.1
- Fabric Loader 0.16.0 or higher
- Fabric API 0.116.10+1.21.1 or compatible version
- Java 21 or higher

### Steps

1. Download and install [Fabric Loader](https://fabricmc.net/use/installer/)
2. Download [Fabric API](https://modrinth.com/mod/fabric-api) and place it in your `mods` folder
3. Download `diamond-apple-test-1.0.0.jar` from the releases or the `build/libs` folder
4. Place the JAR file in your Minecraft `mods` folder
5. Launch Minecraft with the Fabric profile

## Usage

### Obtaining the Diamond Apple

In creative mode or with cheats enabled, use the give command:
```
/give @p diamond-apple-test:diamond_apple
```

### Using the Diamond Apple

Simply select the Diamond Apple in your hotbar and right-click (or use your "use item" key) to eat it. The apple can be consumed even when your hunger bar is full, making it useful as a combat buff item.

## Building from Source

If you want to build the mod yourself:

1. Clone this repository
2. Ensure you have Java 21 and Gradle installed
3. Run `gradle build` in the project directory
4. The compiled JAR will be in `build/libs/`

```bash
git clone https://github.com/Simplifine-gamedev/diamond-apple-test.git
cd diamond-apple-test
gradle build
```

## Technical Details

- **Mod ID**: `diamond-apple-test`
- **Item ID**: `diamond-apple-test:diamond_apple`
- **Package**: `com.orca.diamondapple`

The mod uses Fabric's item registration system and the built-in FoodComponent builder for the food properties and status effects.

## License

This mod is provided as-is for use in Minecraft gameplay.

## Author

**ali77sina**
