# ⚡ Mekanism: Elements — Changelog

## 🚀 [3.0.32-26.4.1] 29/12/2026

### Fixes
- Machines no longer lose their data when broken or dismantled with the Configurator: upgrades, energy, chemicals, fluids, items, owner and security, side configuration, redstone control and custom name are kept on the dropped item and restored when placed again, like Mekanism machines.
- The Infinity Ore Reprocessor can now be mined with a pickaxe; it was missing from the mineable and tool tier tags, so breaking it dropped nothing.
- Machines need an iron pickaxe or better to be mined (diamond is no longer needed).

## 🚀 [3.0.31-26.4.1] 29/12/2026

### Changes
- Ported to Minecraft 26.4.1 (NeoForge 26.4.1.7-beta) with the official Mekanism 10.8.0.
- Patchouli has no 26.4.1 release, so the in-game guide book is not included in this version.
- The ammonia filled jetpacks are added to the Mekanism creative tab.
- The recipes of this mod do not appear in the vanilla recipe book (use JEI or REI).
- The Gas-Burning Generator tweak and its debug config option are not available in this version.

## 🚀 [3.0.31-26.2] 29/12/2026

### Changes
- Ported to Minecraft 26.2 (NeoForge 26.2.0.95, Modern Mekanism 10.8.8).
- Patchouli is now optional: it has no 26.2 release yet, so the guide book, its recipe and its creative tab entry only appear when it is installed.

## 🚀 [3.0.30-26.1.2] 10/12/2026 19:12

### Additions
- Seawater Pump: new config (`MekanismElements-General.toml`) to blacklist or whitelist biomes and dimensions, for example to let it work in rivers or in a dimension without oceans.
- New tags `mekanismelements:biomes/blacklist`, `mekanismelements:biomes/whitelist`, `mekanismelements:dimensions/blacklist` and `mekanismelements:dimensions/whitelist` for modpacks.
- Nitrogen is now part of the common `c:nitrogen` chemical tag, which improves compatibility with Evolved Mekanism.

### Fixes
- The Chemical Infuser now accepts radioactive inputs such as Spent Nuclear Waste, so Nitric Acid can be made.
- The Seawater Pump now follows its side configuration for energy, items and fluids instead of only accepting energy from one fixed side.

### Changes
- Config files moved to `config/MekanismElements/`. Your existing settings are moved there automatically.
- Check the side configuration of already placed Seawater Pumps: cables and pipes must be on a configured side.
- The Ammonia recipe accepts any nitrogen from the `c:nitrogen` chemical tag.

### Lineas de codigo cambiadas
+207 −25

## 🚀 [3.0.23-26.1.2] 07/12/2026 16:12

### Additions
-

### Fixes
- Modern Mekanism: Generators is now listed as a required dependency.

### Changes
- Now requires Modern Mekanism 10.8.2 or newer.

### Lineas de codigo cambiadas
+4 −3

## 🚀 [3.0.22-26.1.2] 06/12/2026 17:52

### Additions
-

### Fixes
-

### Changes
- Built for Modern Mekanism 10.8.1.

### Lineas de codigo cambiadas
+71 −82

## 🚀 [3.0.21-26.1.2] 04/12/2026 17:44

### Additions
- Air Compressor and Seawater Pump now update their comparator output.

### Fixes
- Opening the creative inventory no longer crashes when Patchouli is missing, because Patchouli is now required.

### Changes
- Now built for the Modern Mekanism 26.1.2 port instead of Mekanism: Version Locked.
- Requires NeoForge 26.1.2.130 or newer.
- Patchouli is now required.
- The minimum JEI version is now 29.54.0.123.

### Lineas de codigo cambiadas
+2472 −2150

🚀 [3.0.20]

Additions & Changes
1) Dependencies

The minimum JEI version is now 29.47.0.111.

🚀 [3.0.19]

Additions & Changes
1) Minecraft 26.1.2 port

Mekanism: Elements now runs on Minecraft 26.1.2 with NeoForge 26.1.2.99 or newer and Java 25.
It requires Mekanism: Version Locked and Mekanism: Generators Version Locked (Mekanism 10.8.0).
JEI shows all six machines. The REI integration is ported too, but it has not been tested in game. EMI is not supported because it has no 26.1.2 build.
The Patchouli guide works with the Patchouli 26.1 beta. It is optional.
2) Internal

The recipes, mixins and data generators were rewritten for the Mekanism 10.8.0 API. The recipes, loot tables, tags, data maps, item models and block states were regenerated for 26.1.2.
The Chemical Infuser tank mixin and the player tick mixin were removed: the first one is now done by Mekanism itself and the second one did nothing.
The Infinity Ore Reprocessor now drops itself when broken.

🚀 [3.0.19 · 1.21.1]

Additions & Changes
1) EMI and REI support

All six machines (Adsorption Separator, Chemical Demolition Machine, Radiation Irradiator, Infinity Ore Reprocessor, Air Compressor and Seawater Pump) now have their own recipe categories in EMI and in REI, drawn with the same layout as in JEI.
In REI the chemicals are drawn in their gauge and can be hovered for their name, but they cannot be looked up, because REI has no entry type for them.
With EMI installed, JEI no longer registers these categories, so they do not show up twice.
2) Internal

New runtime_itemlist_mod property in gradle.properties to pick which recipe viewer (jei, emi, rei or none) runs in the dev client.

Bug Fixes
1) Crash with EMI and JEI

Opening a Mekanism: Elements recipe category in JEI while EMI was installed broke every recipe of the machines that use chemicals ("Unknown ingredient type: ChemicalStack"). JEI now only registers them when it actually knows the chemical ingredient type.
2) Cut off descriptions

The text of the Air Compressor and the Seawater Pump was cut off at both sides in the recipe viewer. It is now wrapped to the width of the screen.

🚀 [3.0.18]

Bug Fixes
1) Missing recipes and data

3.0.17 was published without part of the generated data, so recipes, loot tables, chemical attribute data maps, tags and advancements were missing from the jar. Among them was the Pressurized Reaction Chamber recipe for Yttrium.
All of them are restored and match 3.0.16 again.

Additions & Changes
1) Internal

Updated JEI to 19.57.0.451.

🚀 [3.0.17]

Required patchouli 1.21.1-93-NEOFORGE or newer

🚀 [3.0.16]

Additions & Changes
1) Guide Book

Patchouli is now a required dependency and the mod ships a full in game guide, generated by datagen.
The book has five categories (Machines, Materials, Chemicals, Medicine, Building) and a page for every single machine, block and item the mod registers, built by walking the item registry so nothing can be missed.
Machine entries carry their in game description plus a crafting page; item pages are spotlights linked to their recipe.
The book has its own artwork rather than a recoloured Patchouli skin: an industrial steel shell with hazard banding, technical grid pages with a radiation trefoil watermark, and a green lit spine. The book item is a steel bound logbook with a radioactive badge.
It is craftable, and also sits at the end of the Mekanism: Elements creative tab.
Translated into all eight languages the mod supports.
2) Internal

Updated to NeoForge 21.1.240.
Migrated the build from NeoGradle to ModDevGradle 2.0.146.

🚀 [3.0.15]

Additions & Changes
1) Chemical Demolition Machine

New texture, redrawn in the Mekanism style instead of reusing the Adsorption Separator's one.
Steel casing with beveled panels, chemical sight glasses on both tanks, hazard striping on the adsorbent core and a status light on the front panel. The I/O ports keep Mekanism's own port sprites.
2) Infinity Ore Reprocessing

Rebuilt as a normal single block machine. The old 3x3x3 Blockbench structure and the baked model that repositioned it are gone; the block is now a plain cube model with its own front, back, side, top and bottom faces, plus a lit front for the active state.
New textures drawn from a neutral steel palette blended from the Enrichment Chamber (light top plate), the Crusher (dark recesses) and the Seawater Pump / Adsorption Separator (mid body tones), with a seawater coloured viewport and status LEDs that light up while the machine runs.
3) Internal

Every blockstate, model, tag and data file is now produced by datagen. src/main/resources holds only textures, sounds and mod metadata.
New providers: MSBlockStateProvider, MSItemModelProvider, MSMachineModels, MSFluidTagsProvider, MSItemTagsProvider and ChemLibRecipeProvider.
The hand made Blockbench machine models were converted to the model builder API and verified to round trip identically (89 elements and 502 faces, matching UVs, rotations, cullfaces and emissivity).
The Blockbench source file was moved out of the resources folder so it no longer ships inside the jar.
4) Fixes that came out of the datagen migration

The c:potassium_hydroxide fluid tag listed mekanismelements:potassium_chloride instead of the hydroxide.
The c fluid tags, the create no_infinite_draining tag and the ChemLib crystallizing recipes sat in pre 1.21 folder names (tags/fluids and recipes instead of tags/fluid and recipe), so none of those 32 files were being loaded at all. Datagen now writes them to the 1.21 paths.
The ChemLib recipes are now guarded by a neoforge:mod_loaded condition so they no longer error when ChemLib is absent.
Aqua High-Quality Concrete Slab used minecraft:block/slab as its top model parent instead of minecraft:block/slab_top, so the top slab rendered in the bottom half.
White High-Quality Concrete Stairs pointed at the plain (gray) stairs model in the facing=south, shape=outer_right variant.

🚀 [3.0.14]

Bug Fixes
1) Chemical Demolition Machine

The second output slot was never registered in the item side configuration, so pipes, Logistical Sorters and auto-eject could only ever pull from the first one and the second output had to be taken out by hand.
Both output slots are now part of the OUTPUT and INPUT_OUTPUT side configuration, so automation can extract both results.

🚀 [3.0.13]

Additions & Changes
1) Infinity Ore Reprocessing

Added the crafting recipe for the machine. It had none, so it could not be obtained in survival.
Crafted from Atomic Alloy, an Ultimate Control Circuit, two Seawater Pumps, an Adsorption Separator and an Ultimate Chemical Tank.

🚀 [3.0.12]

Additions & Changes
1) Localization

Added Russian (ru_ru).
Added pre-reform Russian (rpr).

Translator: M998__

🚀 [3.0.11]

Additions & Changes
1) Infinite Ores

Seawater Pump can extract Seawater from ocean biome water.
High-Performance Adsorbents can be used to extract trace metals present in Seawater.
Added the Infinity Ore Reprocessing machine, which reprocesses items using Seawater to produce additional resources.
2) Internal

Renamed base package from com.fxd927.mekanismelements to fixdol.mekanismelements.
