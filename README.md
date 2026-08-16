# SafeWalk (Minecraft Fabric Mod)

A client-side Fabric mod for Minecraft 1.21.1 that prevents the player from falling off block edges. This is a rewritten modern port of the classic Minecraft 1.8.9 SafeWalk mod.

---

## Features

- **Toggleable SafeWalk**: Quickly turn the safe walk feature on or off with a keybind.
- **Edge Protection**: Automatically stops player movement at block edges when active (similar to sneaking, but without the speed penalty).
- **HUD Feedback**: Displays a visual indicator (`SafeWalk: ON` / `SafeWalk: OFF`) in the action bar when toggled.
- **Client-Side Only**: Does not need to be installed on the server; runs entirely on your client.
- **Sneak-Safe Integration**: Automatically bypasses SafeWalk logic if you are already sneaking, ensuring vanilla behavior is preserved when intended.

---

## How It Works

The mod registers a client tick event (`END_CLIENT_TICK`) and monitors the player's movement:
1. It calculates the player's future position based on their current velocity:
   $$\text{futureX} = \text{player.getX()} + \text{motionX} \times 0.3$$
   $$\text{futureZ} = \text{player.getZ()} + \text{motionZ} \times 0.3$$
2. It checks the block state directly underneath the future position:
   $$\text{belowPos} = (\text{futureX}, \text{player.getY()} - 1.0, \text{futureZ})$$
3. If that block is air and the player is not currently sneaking, it overrides the player's horizontal velocity to `0`, preventing them from walking off the edge.

---

## Configuration & Controls

- **Default Toggle Keybind**: `V` (can be configured in Minecraft's Controls menu under the "SafeWalk" category).

---

## Prerequisites & Build Instructions

### Prerequisites
- [Java Development Kit (JDK) 21](https://adoptium.net/temurin/releases/?version=21)

### Build Instructions
1. Clone this repository (which you have already done!).
2. Open the project folder in your IDE of choice (recommended: **IntelliJ IDEA** with the Minecraft Development plugin).
3. If you have Gradle installed on your system, you can build the jar directly:
   ```bash
   gradle build
   ```
   *Note: Importing the project into IntelliJ IDEA will automatically set up Gradle and the wrapper.*
4. The compiled `.jar` file will be generated in:
   ```
   build/libs/
   ```

---

## License

This project is open-source. Feel free to modify, build upon, or distribute it as needed.
