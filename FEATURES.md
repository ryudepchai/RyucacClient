# Ryucac Client feature status

## Implemented in this source snapshot
- Right Shift opens the ClickGUI (ESC closes it)
- Dropdown-style ClickGUI: one draggable panel per category (HUD, Client)
  - left-click a module to toggle, drag a header to move, right-click a header to collapse
- HUD modules: Coordinates, FPS, Ping, Direction
- Client modules: Watermark, ArrayList (enabled modules, top-right)
- Module on/off states are saved to `config/ryucacclient.properties`

## Not implemented
- KillAura: intentionally omitted; no automated attacks or multiplayer combat automation.
- Freecam, Zoom, Fullbright, Waypoints and other Meteor-inspired ideas: not implemented yet.
- Keybind rebinding per module and per-module settings.
- Other Meteor modules: not copied wholesale. Meteor is GPL-3.0; any direct source-code reuse must comply with the license.

This project has not been compiled or tested in Minecraft in this environment. The GUI uses the
Minecraft 1.21.9+ input API (`Click`), so a successful `gradlew build` is still needed to confirm it.
