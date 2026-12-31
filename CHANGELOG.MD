# Changelog

Satan's Deco: Bars Mayhem - later on - Mod

All notable changes to Mod will be documented in this file.

The format is based on [Low Cortisol Changelog 0.2.0](https://github.com/kittysatanicbelyah/random_bu-shi_go/tree/main/Low%20Cortisol%20Changelog) guideline.

Implements following modifications:
 1) Release entries can be united by usage of `&`. In that case it omitts date of older entry.
 2) United entries are encouraged to misfollow the guideline.
 4) If version has only one commit / whatever else references can be omitted.

Mod adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Planned]
### Added
- [since 0.1.0] Add Polish (pl_pl) translation
- [since 1.0.0] Add French (fr_fr) translation


## [2.0.0] - 2026-12-31
### Added
- **Breaking** Add stainability (windowlogging, glass-pane-logging, etc.) to bars via TemplateStainableBarsBlock, TemplateStainableBarsBlockEntity, TemplateStainableBarsBlockEntityModel and StainableCommon ([b178726](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/b178726ce11fba23c6501407b9e5f4e380024c94), [f300852](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/f300852f5af409a9086e4ab57e8f5a848da0e1d7), [0e17a3b](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/0e17a3b18d71df20a368a02e9a4a9d5c29ae581e), [0c515dc](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/0c515dc94b8e2dfd1798f9da83ac81cf405d3534))
- Add EventListener to make vanilla Iron Bars and copper bars stainable ([b178726](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/b178726ce11fba23c6501407b9e5f4e380024c94), [0e17a3b](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/0e17a3b18d71df20a368a02e9a4a9d5c29ae581e))
- Add tag `panes_to_stain_bars` ([b178726](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/b178726ce11fba23c6501407b9e5f4e380024c94))

### Changed
- **Breaking** Add stainability to panels via TemplatePanelBlock ([0c515dc](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/0c515dc94b8e2dfd1798f9da83ac81cf405d3534))
- Rework BMBlocks and datagen inputs. (([4ff7530](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/4ff7530c72a5c1acb150110fc0d26496766e56d7)), [728f02f](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/728f02f835ea7275db6107dd169a3016b60570e0), [b178726](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/b178726ce11fba23c6501407b9e5f4e380024c94), [0c515dc](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/0c515dc94b8e2dfd1798f9da83ac81cf405d3534))
- Rename AXIS property of panels to HORIZONTAL_AXIS to match vanilla ([0c515dc](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/0c515dc94b8e2dfd1798f9da83ac81cf405d3534))
- Rename sounds: vitrage_import and vitrage_export -> glass_pane_import and glass_pane_export ([f3a90ba](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/f3a90babef8e8cbc42f26a436f15b235e628d6c6)
- Modify subtitles for sounds ([f3a90ba](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/f3a90babef8e8cbc42f26a436f15b235e628d6c6)
- Rework oxidizing so it doesn't need additional classes ([728f02f](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/728f02f835ea7275db6107dd169a3016b60570e0))
- Stop using new ResourceLocation entirely (([4ff7530](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/4ff7530c72a5c1acb150110fc0d26496766e56d7)), [728f02f](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/728f02f835ea7275db6107dd169a3016b60570e0))

### Removed
- **Breaking** Remove everything vitrage related: VitrageDye, VitragePane, VitragePanel classes, vitrage models, etc. ([f3a90ba](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/f3a90babef8e8cbc42f26a436f15b235e628d6c6)
- Remove `walls` tag ([4ff7530](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/4ff7530c72a5c1acb150110fc0d26496766e56d7))

### Fixed
- Fix connection logic for Panels. Now they connect only on appropriate sides ([4ff7530](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/4ff7530c72a5c1acb150110fc0d26496766e56d7))
- Add `satans_deco_bm:bars` to `pickaxe` ([b178726](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/b178726ce11fba23c6501407b9e5f4e380024c94))
- Change outdated item name in `copper_panel` recipe ([b178726](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/b178726ce11fba23c6501407b9e5f4e380024c94))
- Fix typo in tags that made oxidized_copper bars and panels don't craft properly ([728f02f](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/728f02f835ea7275db6107dd169a3016b60570e0))


## [1.0.0] - 2026-07-17
### Added
- Add German (de_de) translation ([6ca7620](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/6ca762009c2a6f2fe7feb635278bbdfbc3ab37c8))
- Add Russian (ru_ru) translation ([6ca7620](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/6ca762009c2a6f2fe7feb635278bbdfbc3ab37c8))
- Add Spanish (es_es) translation ([6ca7620](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/6ca762009c2a6f2fe7feb635278bbdfbc3ab37c8))
- Add Ukrainian (uk_ua) translation ([6ca7620](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/6ca762009c2a6f2fe7feb635278bbdfbc3ab37c8))
- Add more banners ([71fe8a5](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/71fe8a5453083a3f54c5701c5c500e6c26b19449)))

### Changed
- Change class naming from DecoName to BMName ([0d8ca8e](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/0d8ca8ed7a84cfd65d27b01894464b71b437bec4), [1c5e716](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/1c5e716257c4db65cad02e5bb8cea116c96c89b9#diff-679c1f87c8de87017cc426b06f53be2ec03202451e56537fe2392d219f5783f1))
- Optimize datagen ([1c5e716](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/1c5e716257c4db65cad02e5bb8cea116c96c89b9#diff-679c1f87c8de87017cc426b06f53be2ec03202451e56537fe2392d219f5783f1)
- Remake logo ([71fe8a5](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/71fe8a5453083a3f54c5701c5c500e6c26b19449)))
- Remake banner and move all banners to another repo ([71fe8a5](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/71fe8a5453083a3f54c5701c5c500e6c26b19449)))
- Revamp README.md ([71fe8a5](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/71fe8a5453083a3f54c5701c5c500e6c26b19449)))


## [0.3.2] - 2026-07-03
### Added
- Add custom collision boxes for variations under numbers 3, 4, 7, 8, 21
- Add connected glass models for vitrages

## Removed
- Remove Vitrages models other than panel_pane, panel_bars, side and side_alt


## [0.3.1] - 2026-06-20
### Changed
- Undo changes to `vitrageDye`


## [0.3.0] - 2026-06-19
### Added
- Add sound events for Panels and Vitrages

### Removed
- Remove unused code and imports

### Fixed
- Fix redstone power not working properly for mod blocks
- Fix mineable and c/bars tags



## [0.2.0] - 2026-06-15
### Added
- Publish mod on Curseforge

### Changed
- **Breaking:** Move Vitrages into new project: Satan's deco: Bars Mayhem Vitrage Pack 1 ([dcfdc04](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/dcfdc04ce279e3785da0b9e7375df3372084762b))
- **Breaking:** Move Curtains into new project: Satan's deco: Curtainsanity ([fc0f7e1](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/fc0f7e1635f18994f9d9e582f50247388843285e))
- Change mod description to address breaking changes ([dcfdc04](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/dcfdc04ce279e3785da0b9e7375df3372084762b))

### Removed
- Remove Curtains class, tag, models, textures, datagen ([fc0f7e1](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/fc0f7e1635f18994f9d9e582f50247388843285e))
- Remove Vitrages tags, datagen ([dcfdc04](https://github.com/kittysatanicbelyah/satans_deco_bm/commit/dcfdc04ce279e3785da0b9e7375df3372084762b))


 ## [0.1.0] - 2026-06-14
 ### Added
- Implement data generation of .json files in .../net/satan/deco_bm/datagen (Workflow improvement)
- Develop Curtains functionality
- Develop Vitrages functionality, implementing `VitrageDye` class
- Implement `DecoWeatheringCopper` for copper oxidation and waxing of Barses and Panels
- Add following creative tabs: "Satan's Deco barses", "Satan's Deco Panels & Curtains", "Satan's Deco Vitrages" (Change of mod concept)
- Add dyed curtains
- Add Emerald, gold, dark metal, cloud, copper with oxidation stages and waxed barses and panels
- Add iron, emerald, gold, dark metal, cloud, copper and waxed vitrages
- Add curtain_rod model
- Add curtain_cap and curtain_cap_alt models
- Add vitrage_panel_bars and vitrage_panel_pane, vitrage_side and vitrage_side_alt and some other vitrage models
- Draw Curtain textures

### Changed
- **Breaking:** Switch mod name: Old: Satan's deco (`satans_deco`); New: Satan's deco: Bars Mayhem (`satans_deco_bm`) (Change of mod concept)
- **Breaking:** Switch Panels functionality from Mcreator procedure-based to java class integer based (.../java/net/satan/deco_bm/block/TemplatePanelBlock)
- **Breaking:** Overhaul Panels block rotation: Old: Y rotation; New: Horizontal Axis rotation (.../java/net/satan/deco_bm/block/TemplatePanelBlock)
- Overhaul english (en.us) translation ([0.1.0] / Changed / Blocks & Items / Change Bars registry naming...)
- Change Bars registry naming convention: Old: [material]_bars_[shape]; New: [material]_bars[texture number] (inadequate convention)
- Rename Pane into Panel (panes already exist in Minecraft)
- Change Panel naming convention: Old: [material]_pane_[shape]; New: [material (without L for textures)]_panel(without L for textures)[texture number] (inadequate convention)
- Change Bars custom models naming convention: Old: cloud, cloud_rev_u, cloud_rev_v, cloud_u, cloud_v; New: nonstraight, reverse_u, reverse_v, u, v (inadequate convention)

### Removed
- Scrapped Connector Block (Change of mod concept)
- Scrapped Barses variations under numbers 25, 29, 31, 32 (Native memory allocation (mmap) failed to map 1038090240 bytes. Error detail: G1 virtual space)
- Removed older creative tab ([0.1.0] / Added / Game Mechanics / Add 3 creative tabs...)

### Fixed
- Removed Mcreator generated java classes bloat (.../java/net/satan/deco_bm/block)
- Minor fix wrongly cut textures of copper panels 12 and 9 (.../resources/assets/satans_deco_bm/textures/block)
- Fix misnaming of weathered copper panels 6, 10, 11, 12 (.../resources/assets/satans_deco_bm/textures/block)


## [00.01] & [0.2 Mcreator-2026.1] - 2026-05-05 [YANKED]
   _Scrapped versions due to optimization and workflow issues_
### Added
- Add mod folder structure
- Add english (en.us) translation
- Add Creative Tab for mod elements
- Add 34 Iron Barses
- Add Emerald Bars
- Add Connector Block
- Add Cloud and Dark metal material Items
- Add Modified barses _side and _side_alt variations (technically they came from older scrapped project)
- Add Template pane model and pane with hole visual shape
- Draw Barses textures
- Draw Logo

[0.1.0]: https://github.com/kittysatanicbelyah/satans_deco_bm/releases/tag/0.1.0
[0.2.0]: https://github.com/kittysatanicbelyah/satans_deco_bm/releases/tag/0.2.0
[0.3.0]: https://github.com/kittysatanicbelyah/satans_deco_bm/releases/tag/0.3.0
[0.3.1]: https://github.com/kittysatanicbelyah/satans_deco_bm/releases/tag/0.3.1
[0.3.2]: https://github.com/kittysatanicbelyah/satans_deco_bm/releases/tag/0.3.2
[1.0.0]: https://github.com/kittysatanicbelyah/satans_deco_bm/releases/tag/1.0.0
