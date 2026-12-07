# Pawsome Army Tactics - Minecraft Plugin

Pawsome Army Tactics is a Minecraft server plugin for Paper 1.21 that lets players summon and dismiss a loyal army of enchanted dogs. When a player uses the special Army bow, a fully drawn shot spawns eight tamed, glowing-labeled Army Dogs around the player that fight alongside them. Using the matching Darmy fishing rod, players can reel in and dismiss the entire dog army at once. The plugin includes commands to obtain both special items, uses persistent item data so the enchanted behavior survives item moves and server restarts, and plays themed wolf sounds with chat messages for clear feedback.

## Install

1. Build the plugin with Maven: run `mvn package` in the project root. The compiled jar is created in the `target/` folder as `plugin.jar`.
2. Copy `plugin.jar` into your server's `plugins/` folder.
3. Restart or reload the server. The console should show the message "ArmyPlugin enabled."
4. Requires Paper (or a compatible fork) 1.21 or newer and Java 21.

## Use

1. Give yourself the Army bow with the command `/army`. You receive a gold-colored bow named "Army".
2. Fully draw the bow (at least 90% charge) and shoot. Eight tamed Army Dogs with gold names and orange collars spawn in a circle around you and charge into battle.
3. Give yourself the Darmy fishing rod with the command `/darmy`. You receive an aqua-colored fishing rod named "Darmy".
4. Cast the rod and fish (or start fishing) while holding it. All Army Dogs you own are removed, and a chat message tells you how many dogs were dismissed.
5. Only players can use the `/army` and `/darmy` commands; console use is rejected with an error message.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/ebbe74c6-1aa2-4f31-b4e6-694e700fdad6?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=ebbe74c6-1aa2-4f31-b4e6-694e700fdad6
