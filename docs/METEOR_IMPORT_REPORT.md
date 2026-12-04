# Meteor JAR inspection and Ryucac import plan

## What was inspected

- File: `Meteor-Client-Mod-Fabric-1.21.11.jar`
- SHA-256: `d4f711420ed6a096041eb8e1f012ddd59fa376b7424f4c39b45eca41429dc74f`
- Fabric mod id: `meteor-client`
- Version: `1.21.11-82`
- Minecraft: `1.21.11`
- Java: `>=21`
- Fabric Loader: `>=0.18.2`
- Archive entries: 1533
- Class files: 1355
- Module class files found: 166
- Embedded dependency JARs: 10

Module class files by category:
- Combat: 30 module class files
- Misc: 15 module class files
- Movement: 29 module class files
- Player: 32 module class files
- Render: 35 module class files
- World: 25 module class files

The upload is a **compiled Meteor mod JAR**, not a source-code archive. It contains bytecode and resources, but not the original Java source files needed to port and maintain the implementations reliably. The module names are identified from class paths; this does not prove that every feature is compatible with Ryucac or that its behavior has been reproduced.

## Candidate features to implement independently in Ryucac

These are lower-risk client utility / visual ideas identified in the uploaded JAR. They are **not yet implemented** by this report:

- `Zoom` — hold-to-zoom camera utility.
- `Fullbright` — local brightness option.
- `WaypointsModule` — saved local coordinate markers.
- `Breadcrumbs` — local movement trail rendering.
- `BetterTooltips` — expanded item information tooltips.
- `ItemHighlight` — highlight selected item types in the local UI.
- `BetterTab` — improve the player-list display.
- `CameraTweaks` — local camera presentation settings.
- `Notifier` — local notifications for selected client events.
- `AutoReconnect` — reconnect helper, subject to user control and server rules.

## Not included in this import

The JAR also contains combat automation, movement exploits, packet manipulation, player automation, X-ray / wall-visibility, storage ESP and stash-scanning modules. This first import review focuses on ordinary local HUD and visual utilities; it does not port code or claim any of those features work in Ryucac.

## Licensing and attribution

The inspected JAR includes `LICENSE_meteor-client`, which is GNU GPL version 3. The upstream Meteor repository also identifies itself as GPL-3.0 and states that code reuse requires source disclosure, attribution, and the same license. Ryucac has **not copied Meteor bytecode or source code** into this project. Future direct code ports must first obtain and review the matching upstream source and comply with GPL-3.0.

Upstream project: https://github.com/MeteorDevelopment/meteor-client

Upstream commit recorded in the uploaded JAR: `7fc97a87f9b9108b4bf462e08129a6b2ae47350b`

## Current Ryucac status

The project still contains the existing Right Shift ClickGUI and local Coordinates/FPS HUD. No Meteor modules are claimed as working in Ryucac yet. Build verification is still pending because the current environment does not have a working Gradle installation / wrapper JAR.
