# Survivalists Magicks <img width="32" height="32" alt="titleIcon1" src="https://github.com/user-attachments/assets/8a3d49db-63e3-4a97-b4bd-0d4741feb51d" />

Survivalist's Magicks is an addon for the [Mana & Artifice](https://www.curseforge.com/minecraft/mc-mods/mana-and-artifice) and [Legendary Survival overhaul](https://www.curseforge.com/minecraft/mc-mods/legendary-survival-overhaul) Minecraft mods, intending to improve compatibility and add integration, as well as to add new content using the mechanics of both.

Should [MagiChem](https://www.curseforge.com/minecraft/mc-mods/magichem) be installed, this addon will also add compatibility to a lot of its items and blocks.

## Implemented Features:

### Components
3 New Components such as:

- **Warm Up**\
  <sub>A simple T3 spell component rapidly increasing one's temperature<sub/>
  
- **Cool Down**\
  <sub>A simple T3 spell component rapidly decreasing one's temperature<sub/>
  
- **Frost Mantle**\
  <sub>This Undead exclusive T3 component was made in reverence to the Demons' Flame Cloak;\
  while active, it will reduce any incoming frost damage and retaliate against the attacker with it.\
  It also improves heat resistance.<sub/>

### Pylons
Two whole new Pylons:

<img width="480" height="258" alt="bannerScaledDown" src="https://github.com/user-attachments/assets/87c0cb7e-916f-49a9-a908-20e8b406dc94" />\


These pylons use wind and water or fire eldrin power to either cool every player in the surrounding area down or warm them up.

### Misc

- Flame Cloak rebalance
  - Flame Cloak is now available at T3, its recipe has been adjusted accordingly
  - Flame Cloak now applies Cold Resistance on the Player depending on Magnitude
    - Its Codex Entry has been edited accordingly
 
## Compatibility

- All MnA armors now have Temperature Attributes
  - Mage's Robes have Cold Resistance
  - The Council's Armor has Cold Resistance, and Heat Resistance on the helmet
  - The Fey Armor now comes with Thermal Resistance
  - The Witherbone Set now comes with Slight Heat Resistance
  - The Demons' Armor now slightly Warms the User

- Certain Blocks Now affect Temperature
  - Hellfire
  - The Runeforge
  - Mage's Light
  - Warding Candles
  - Runic Torches
  - Braziers
  - The Rain Cloud in a Bottle now Slightly Cools

- Certain Items now affect Temperature when held or worn
  - Living Flames now slightly warm
  - Greater Fire Motes now radiate immense heat
  - Greater Ender Motes now radiate extreme cold
  - Fire motes now slightly warm
  - Ender motes now slightly cool
  - The Emberglow Bracelet now comes with some Heat Resistance when worn
  - The Urn of the Molten core now radiates immense heat when worn

- Mana Tea now restores Hydration and applies the "Hot Drink" effect for a minute

## MagiChem Compatibility
If [MagiChem](https://www.curseforge.com/minecraft/mc-mods/magichem) is installed, a bunch of blocks and items will interact with thirst and temperature, such as:

- Inferno Engines
- Alembics
- Centrifuges
- Distilleries
- Fuseries
- Liquid Light
- Steam
- Smoke
- Liquefacted Metals

All of these will passively radiate varying levels of heat except grand apparatuses, which only do so when powered.  

This is done the way it is due to a limitation between the way MagiChem handles "active" states of its block entities and how Legendary Survival Overhaul's data-driven configs only accept blockstates for conditions.

- Some of MagiChem's items now come with Temperature Attributes such as:
  - Solar Orbs
  - Sunburn
  - Superheated Glass Panes
  - Winter Charges

- MagiChem's Wine Bottles now also restore hydration when consumed and some inflict thirst when drunk.

## Credits / Attributions & Licensing
Thanks to [Mithion](https://www.curseforge.com/members/awildcanadianeh/projects) for certain code snippets such as the current pylon workaround!

All Spell Icons found in `src/main/resources/assets/survivalists_magicks/textures/components/` come from [game-icons.net](https://game-icons.net/),  
were made by [Lorc](https://lorcblog.blogspot.com/) & [Delapouite](https://delapouite.com/), and are licensed under [CC BY 3.0](https://creativecommons.org/licenses/by/3.0/)

Every other texture was made by myself and falls under *ARR* (`© 2026 MageOfGaming All Rights Reserved`).\
The rest of the project is licensed under the MIT License found within the Root directory of the project.
