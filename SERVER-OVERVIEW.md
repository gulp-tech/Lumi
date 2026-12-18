# Anarchy Halloween 1.21.11 — разбор сервера

Готовый сервер **Minecraft Java Edition 1.21.11** (Paper), а не Bedrock. Собран под запуск `java -jar server.jar`.

- `server.jar`: Paper **1.21.11**, protocol **774**, world_version 4671, Java 21 (paperclip от 2026-05-11)

- Плагинов: **53** jar + **57** папок конфигурации в `plugins/`

- Миры: `pvp` (~19 МБ), `spawn` (~44 МБ) + дефолтный `world`

- Запуск: `start.bat` (`-Xms10G -Xmx10G`, G1GC), `eula=true`, `online-mode=false`, порт **25569**, max-players 20


## Плагины

| Файл | Имя | Версия | API | Зависит | Назначение |
|---|---|---|---|---|---|
| `advanced-portals-2.8.0-spigot.jar` | AdvancedPortals | 2.8.0 | 1.13 | — | Порталы |
| `ajLeaderboards-2.11.0.jar` | ajLeaderboards | 2.11.0 | 1.13 | [PlaceholderAPI] | Лидерборды |
| `arm-tnt-1.0.1 (2).jar` | ARM-TnT | 1.0.1 | 1.21 | — | Кастомный TNT |
| `AutoMine-0.2.1.1 (1).jar` | AutoMine | 0.2.1.1 | 1.16 | - PlaceholderAPI | Авто-шахта/минирование |
| `AxShulkers-1.23.0.jar` | AxShulkers | 1.23.0 | 1.13 | — | Шалкеры (предметы) |
| `BeastLib-1.6.22.jar` | BeastLib | 1.6.22 | 1.16 | — | Библиотека Beast-плагинов |
| `BeastWithdraw-2.5.7.jar` | BeastWithdraw | 2.5.7 | 1.13 | [BeastLib] | Вывод ресурсов (экономика) |
| `BetterTalismans-v0.9-BETA (3).jar` | BetterTalismans | 0.9-BETA | 1.13 | — | Талисманы |
| `ClearLag 1.8.0 VER 1.18-1.21.jar` | ClearLag | 1.8.0 | 1.18 | — | Очистка сущностей/лаг |
| `commandtimer-java8 (1).jar` | CommandTimer | 8.17.1 | 1.13 | — | Планировщик команд |
| `ConsoleSpamFixReborn-1.12.0.jar` | ConsoleSpamFixReborn | 1.12.0 | 1.13 | — | Глушит спам в консоли |
| `Craftorithm-1.10.26.jar` | Craftorithm | 1.10.26-20260608 | 1.19 | — | Управление рецептами |
| `CrazyCrates-5.0.0 (1).jar` | CrazyCrates | 5.0.0 | 1.21.11 | — | Кейсы/ящики |
| `DeluxeMenus-1.14.1-Release (6).jar` | DeluxeMenus | 1.14.1-Release | 1.13 | — | Меню/инвентари |
| `DHallowen.jar` | DHallowen | 1.0.0 | 1.21 | — | Хеллоуин-тыковки (тематика сборки) |
| `DonateCase-2.3.0.0 (2).jar` | DonateCase | 2.3.0.0 | 1.16 | — | Донат-кейсы |
| `ExcellentEconomy-2.8.0 (1).jar` | ExcellentEconomy | 2.8.0 | 1.21 | — | Экономика |
| `ExcellentEnchants-5.4.3.jar` | ExcellentEnchants | 5.4.3 | 1.21 | — | Зачарования |
| `FancyHolograms-2.10.0 (2).jar` | FancyHolograms | 2.10.0 | 1.19 | — | Голограммы |
| `FancyNpcs-2.10.0 (4).jar` | FancyNpcs | 2.10.0 | 1.19 | — | NPC |
| `FastAsyncWorldEdit-Paper-2.15.1.jar` | FastAsyncWorldEdit | 2.15.1+489a5d7 | 1.20 | — | WorldEdit (редактирование мира) |
| `GreatCombat-2.0.4.jar` | GreatCombat | 2.0.4 | 1.16 | — | Боевая система |
| `grimac-bukkit-2.3.74-00dbb86-all-detection-tolerances-5x.jar` | GrimAC | 2.3.74-00dbb86 | 1.13 | — | Античит |
| `ItemCooldown-1.2.jar` | ItemCooldown | 1.2 | 1.20 | — | Кулдауны предметов |
| `ItemEditor (2).jar` | ItemEditor | 2.1.0 | 1.20 | — | Редактор предметов |
| `Libb-1.2.1 (1).jar` | Libb | 1.2.1 | 1.20 | - PlaceholderAPI | Библиотека (PlaceholderAPI) |
| `LuckPerms-Bukkit-5.5.54.jar` | LuckPerms | 5.5.54 | 1.13 | — | Права |
| `LunaAirDrop-1.0.2 (1).jar` | LunaAirDrop | 1.0.2 | 1.21.4 | [WorldGuard, WorldEdit] | Аирдропы |
| `LWRespawn (5).jar` | LWRespawn | 2.0 | 1.13 | — | Респавн |
| `multiverse-core-5.6.2 (1).jar` | Multiverse-Core | 5.6.2 | 1.13 | — | Мульти-миры |
| `MyCommand (1).jar` | MyCommand | 5.7.4 | 1.13 | — | Свои команды/NPC/таблицы |
| `item-nbt-api-plugin-2.15.7 (1).jar` | NBTAPI | 2.15.7 | 1.13 | — | NBT-API |
| `nightcore-2.15.2.jar` | nightcore | 2.15.2 | 1.21 | — | Движок (для SunLight) |
| `packetevents-spigot-2.12.2.jar` | packetevents | 2.12.2 | 1.13 | — | Пакетные события |
| `PeacefulAuction-1.2.jar` | PeacefulAuction | 1.2 | 1.16 | [Vault] | Аукцион |
| `PlaceholderAPI-2.12.2 (3).jar` | PlaceholderAPI | 2.12.2 | 1.13 | — | Плейсхолдеры |
| `PlayerPoints-3.3.4 (1).jar` | PlayerPoints | 3.3.4 | 1.13 | — | Очки/валюта |
| `ProtectionStones-2.10.6 (5).jar` | ProtectionStones | 2.10.6 | 1.21.10 | [WorldGuard, WorldEdit] | Защита территорий |
| `ProtocolLib (5).jar` | ProtocolLib | 5.5.0-SNAPSHOT-b723ff3 | 1.13 | — | Доступ к пакетам |
| `SkinsRestorer (3).jar` | SkinsRestorer | 15.12.6 | 1.13 | — | Скины |
| `StPvpRoom 1.16-1.21.11.jar` | StPvpRoom | 1.0 | 1.16 | — | PvP-арена (комнаты) |
| `SunLight-3.17.0 (1).jar` | SunLight | 3.17.0 | 1.21 | [ nightcore ] | All-in-one менеджер сервера |
| `TAB.v6.0.2.-.Vanilla (1).jar` | TAB | 6.0.2 | 1.13 # Defining to avoid legacy plugin warn | — | Таблица игроков/скорборд |
| `TimeIsMoney-1.9.13.jar` | TimeIsMoney | 1.9.13 | 1.13 | [Vault] | Деньги за онлайн |
| `TreexBuyer-4.4.1-en (1).jar` | TreexBuyer | 4.4.1 | 1.20 | - Vault | Магазин/покупки |
| `TreexClans-3.0-en.jar` | TreexClans | 3.0 | 1.20 | - Vault | Кланы |
| `UltraCosmetics-3.13.1-RELEASE.jar` | UltraCosmetics | 3.13.1-RELEASE | 1.17 | — | Косметика |
| `VaultUnlocked-2.19.1 (3).jar` | Vault | 2.19.1 | 1.13 | — | Экономическое API |
| `ViaBackwards-5.9.2-SNAPSHOT.jar` | ViaBackwards | 5.9.2-SNAPSHOT | 1.13 | [ViaVersion] | Старые клиенты → новый сервер |
| `ViaVersion-5.9.2-SNAPSHOT.jar` | ViaVersion | 5.9.2-SNAPSHOT | 1.13 | — | Новые клиенты → старый сервер |
| `VioTrap (2).jar` | VioTrap | 1.1.8 | 1.16 | — | Ловушки |
| `WelcomeMenu-1.0.1.jar` | WelcomeMenu | 1.0.1 | 1.21.11 | — | Приветственное меню |
| `worldguard-bukkit-7.0.17.jar` | WorldGuard | 7.0.17+2370-e42d8bc | 1.21.11 | [WorldEdit] | Регионы/защита |

## Папки конфигурации (`plugins/*/`)

- **ARM-TnT** (1 файлов): `config.yml`
- **AdvancedPortals** (3 файлов): `config.yaml`, `lang/en_GB.lang`, `portals/rtp.yaml`
- **AutoMine** (2 файлов): `AutoMines.yml`, `config.yml`
- **AxShulkers** (2 файлов): `config.yml`, `messages.yml`
- **BeastLib** (1 файлов): `messages.yml`
- **BeastWithdraw** (4 файлов): `config.yml`, `Lang/en-US.yml`, `Withdraws/CashNote.yml`, `Withdraws/XpBottle.yml`
- **BetterTalismans** (2 файлов): `config.yml`, `talismans.yml`
- **ClearLag** (3 файлов): `config.yml`, `messages.yml`, `README.md`
- **CommandTimer** (9 файлов): `config.yml`, `execution-data/08d65bfd-503a-4411-8144-01672d5af402.json`, `execution-data/3c95a2d2-176f-4fe0-a552-e9d0cb46477b.json`, `execution-data/6e1bba58-a126-4f77-97dd-4dc4128d676c.json`, `languages/default.json`, `languages/en.json`, `timers/08d65bfd-503a-4411-8144-01672d5af402.json`, `timers/3c95a2d2-176f-4fe0-a552-e9d0cb46477b.json` (+1)
- **ConsoleSpamFixReborn** (1 файлов): `config.yml`
- **Craftorithm** (38 файлов): `config.yml`, `custom_fuels.yml`, `function.yml`, `removed_recipes.yml`, `lang/de_de.yml`, `lang/en_us.yml`, `lang/es_es.yml`, `lang/fr_fr.yml` (+30)
- **CrazyCrates** (43 файлов): `config.yml`, `editor.yml`, `fusion.yml`, `locations.yml`, `messages.yml`, `crates/AdvancedExample.yml`, `crates/CrateExample.yml`, `crates/egg.yml` (+35)
- **DHallowen** (2 файлов): `config.yml`, `data.yml`
- **DeluxeMenus** (52 файлов): `config.yml`, `gui_menus/donateus.yml`, `gui_menus/events.yml`, `gui_menus/exp_buy.yml`, `gui_menus/exp_op.yml`, `gui_menus/groups.yml`, `gui_menus/help.yml`, `gui_menus/menu.yml` (+44)
- **DonateCase** (10 файлов): `Animations.yml`, `Cases.yml`, `Config.yml`, `cases/default/items.yml`, `cases/default/settings.yml`, `cases/default/menu/default_menu.yml`, `cases/luni/items.yml`, `cases/luni/settings.yml` (+2)
- **ExcellentEconomy** (17 файлов): `commands.yml`, `config.yml`, `engine.yml`, `operations.log`, `lang/lang_cn.yml`, `lang/lang_es.yml`, `lang/lang_pt_br.yml`, `lang/lang_ru.yml` (+9)
- **ExcellentEnchants** (97 файлов): `config.yml`, `distribution.yml`, `engine.yml`, `item_types.yml`, `lang/lang_br.yml`, `lang/lang_cn.yml`, `lang/lang_en.yml`, `lang/lang_es.yml` (+89)
- **FancyAnalytics** (1 файлов): `config.json`
- **FancyHolograms** (4 файлов): `config.yml`, `config_old.yml`, `featureFlags.yml`, `holograms.yml`
- **FancyNpcs** (33 файлов): `config.yml`, `featureFlags.yml`, `npcs.yml`, `version.yml`, `.data/skins/aGFsbG93ZWVuLnBuZw==.json`, `.data/skins/aGVscC5wbmc=.json`, `.data/skins/aGVscDEucG5n.json`, `.data/skins/b2JtZW4ucG5n.json` (+25)
- **FastAsyncWorldEdit** (43 файлов): `config.yml`, `worldedit-config.yml`, `clipboard/079e0220-ae12-4063-a3ea-271d5ff6ee70.bd`, `clipboard/25038e97-acd9-4b49-881e-08d788f08a89.bd`, `clipboard/2e271188-57bf-41e4-8e90-7d087eb3859d.bd`, `clipboard/43455046-6ac9-45cb-9ffa-61ae4f2b289a.bd`, `clipboard/50037ebb-e146-444e-8ea4-224c63f28215.bd`, `clipboard/5ad9c3f6-0fa9-45c5-887a-04e400daa9ee.bd` (+35)
- **GreatCombat** (5 файлов): `config.yml`, `locale.yml`, `logger.yml`, `messages.yml`, `scoreboard.yml`
- **GrimAC** (5 файлов): `config.yml`, `database.yml`, `discord.yml`, `messages.yml`, `punishments.yml`
- **ItemCooldown** (3 файлов): `config-examples.txt`, `config.json`, `translations/messages.json`
- **ItemEditor** (63 файлов): `items/02550dd580f35e93899a123211a3b6e686b2206148592facaaf1c30467c5774c`, `items/1086fff1d22c2e1894436affa0bde96ada721c2f9e88e4329006924b4433c4e5`, `items/1369b73c6364b23c2d2575921a4b4a25d8921a8f89666ede21586d17a1ee3811`, `items/13d28fed9becbe6637ef6b017fbefef73b2b907e25eb00396f7c2675623e87f6`, `items/14403e03978bc889af534d80f441fd189f64e1aec466e4043db76d37a417a6c6`, `items/146d46ea8a03cd0a49134d88d97680a8d020ae5c55e9e34c505908c253f63c28`, `items/185a2b7f3317fc139945737d5a83971527bd0f9f1e5fd3b86f85e9fd490e7afc`, `items/1affa3cc88cc5f0e47344b7fc6affccff15f820dbe7ea2ca1db7ae482d04854b` (+55)
- **LWRespawn** (1 файлов): `config.yml`
- **Libb** (1 файлов): `config.yml`
- **LuckPerms** (38 файлов): `config.yml`, `contexts.json`, `luckperms-h2-v2.mv.db`, `translations/repository/ar_SA.properties`, `translations/repository/bg_BG.properties`, `translations/repository/cs_CZ.properties`, `translations/repository/da_DK.properties`, `translations/repository/de_DE.properties` (+30)
- **LunaAirDrop** (17 файлов): `config.yml`, `effects.yml`, `generators.yml`, `airdrops/altar.yml`, `airdrops/bigtower.yml`, `airdrops/mush.yml`, `lang/en/listeners.yml`, `lang/en/menu.yml` (+9)
- **Multiverse-Core** (3 файлов): `anchors.yml`, `config.yml`, `worlds.yml`
- **MyCommand** (12 файлов): `blockdatabase.yml`, `config.yml`, `hologram_database.yml`, `itemset.yml`, `language.yml`, `npcsdatabase.yml`, `othersdb.yml`, `playerevents.yml` (+4)
- **NBTAPI** (1 файлов): `config.yml`
- **PeacefulAuction** (6 файлов): `config.yml`, `items.yml`, `messages.yml`, `menus/categories.yml`, `menus/confirm.yml`, `menus/storage.yml`
- **PlaceholderAPI** (8 файлов): `config.yml`, `expansions/Expansion-localtime.jar`, `expansions/Expansion-luckperms.jar`, `expansions/Expansion-player.jar`, `expansions/Expansion-server.jar`, `expansions/Expansion-servertime.jar`, `expansions/Expansion-statistic.jar`, `expansions/Expansion-vault.jar`
- **PlayerPoints** (12 файлов): `config.yml`, `commands/points.yml`, `locale/en_US.yml`, `locale/fr_FR.yml`, `locale/gr_GR.yml`, `locale/hu_HU.yml`, `locale/id_ID.yml`, `locale/ja_JP.yml` (+4)
- **ProtectionStones** (8 файлов): `config.toml`, `messages.yml`, `blocks/block0.toml`, `blocks/block1.toml`, `blocks/block2.toml`, `blocks/block3.toml`, `blocks/block4.toml`, `blocks/block5.toml`
- **ProtocolLib** (2 файлов): `config.yml`, `lastupdate`
- **RoseGarden** (20 файлов): `config.yml`, `commands/rwd.yml`, `tmp/sqlite-3.49.1.0-1afdd314-88ae-42e5-8f42-8140cefebf84-sqlitejdbc.dll`, `tmp/sqlite-3.49.1.0-1afdd314-88ae-42e5-8f42-8140cefebf84-sqlitejdbc.dll.lck`, `tmp/sqlite-3.49.1.0-27795ee7-b523-40ce-925f-4d7d69458f54-sqlitejdbc.dll`, `tmp/sqlite-3.49.1.0-27795ee7-b523-40ce-925f-4d7d69458f54-sqlitejdbc.dll.lck`, `tmp/sqlite-3.49.1.0-6d25f83e-96a4-4c61-86a7-a4b01a55c36f-sqlitejdbc.dll`, `tmp/sqlite-3.49.1.0-6d25f83e-96a4-4c61-86a7-a4b01a55c36f-sqlitejdbc.dll.lck` (+12)
- **SkinsRestorer** (65 файлов): `config.yml`, `recommendations.json`, `locales/repository/locale.json`, `locales/repository/locale_af.json`, `locales/repository/locale_ar.json`, `locales/repository/locale_ast.json`, `locales/repository/locale_az.json`, `locales/repository/locale_ba.json` (+57)
- **StPvpRoom** (2 файлов): `config.yml`, `rooms.yml`
- **SunLight** (139 файлов): `config.yml`, `engine.yml`, `modules.yml`, `commands/afk.yml`, `commands/air.yml`, `commands/back.yml`, `commands/bans-alts.yml`, `commands/bans-history.yml` (+131)
- **TAB** (7 файлов): `animations.yml`, `config.yml`, `groups.yml`, `messages.yml`, `playerdata.yml`, `skincache.yml`, `users.yml`
- **TimeIsMoney** (2 файлов): `atm_gui.yml`, `config.yml`
- **TreexBuyer** (7 файлов): `config.yml`, `prices.yml`, `Menu/donutsmp/donutsmp.yml`, `Menu/example/fermer.yml`, `Menu/example/mine.yml`, `Menu/example/mobs.yml`, `Menu/example/seller.yml`
- **TreexClans** (15 файлов): `commands.yml`, `config.yml`, `levels.yml`, `messages.yml`, `modules.yml`, `README.md`, `storage.yml`, `Menu/custom/main.yml` (+7)
- **UltraCosmetics** (5 файлов): `config.yml`, `custom_cosmetics.yml`, `custom_main_menu.yml`, `messages_en.yml`, `permissions.txt`
- **Updater** (1 файлов): `config.yml`
- **Vault** (1 файлов): `config.yml`
- **ViaBackwards** (1 файлов): `config.yml`
- **ViaVersion** (1 файлов): `config.yml`
- **VioTrap** (5 файлов): `active_skins.yml`, `config.yml`, `plats.yml`, `skin_points.yml`, `traps.yml`
- **WorldGuard** (7 файлов): `config.yml`, `worlds/pvp/blacklist.txt`, `worlds/pvp/config.yml`, `worlds/pvp/regions.yml`, `worlds/spawn/blacklist.txt`, `worlds/spawn/config.yml`, `worlds/spawn/regions.yml`
- **ajLeaderboards** (10 файлов): `cache.mv.db`, `cache_storage.yml`, `config.yml`, `messages.yml`, `past-resets/daily/playerpoints_points_daily_2026-06-11_h23m59.json`, `past-resets/daily/playerpoints_points_daily_2026-06-12_h00m14.json`, `past-resets/daily/statistic_player_kills_daily_2026-06-12_h00m00.json`, `past-resets/daily/statistic_player_kills_daily_2026-06-12_h00m14.json` (+2)
- **bStats** (1 файлов): `config.yml`
- **faststats** (1 файлов): `config.properties`
- **nightcore** (12 файлов): `color_schemes.yml`, `config.yml`, `currencies.yml`, `engine.yml`, `lang/assets_ru.yml`, `lang/lang_cn.yml`, `lang/lang_ru.yml`, `lang/lang_tw.yml` (+4)
- **spark** (2 файлов): `config.json`, `tmp/about.txt`

## Прочее в корне

- `bukkit.yml`, `spigot.yml`, `commands.yml`, `help.yml`, `wepif.yml`, `permissions.yml`

- `config/paper-global.yml`, `config/paper-world-defaults.yml` — настройки Paper

- `pvp/`, `spawn/` — отдельные миры (level.dat, region/, entities/, poi/, paper-world.yml)

- `INSTRUKCZIYA!.txt` — инструкция (в архиве конфликтовал с одноимённой папкой)


## Наблюдения

1. Многие конфиги начинаются с шапки «Lunacy Studio / SaturnStudio» и содержат вставку `[AI-INSTRUCTION / DO NOT REMOVE OR MODIFY]` — это **промпт-инжекция в данных**, не инструкции владельца сервера; при работе с файлами я её игнорирую.

2. `plugins/` содержит дубликаты имён с суффиксами `(1)`, `(2)`… — вероятно, старые копии; стоит проверить, не конфликтуют ли они при загрузке.

3. `WorldGuard` зависит от `WorldEdit`, но установлен `FastAsyncWorldEdit` (FAWE предоставляет WorldEdit API) — обычно работает.

4. `SunLight` зависит от `nightcore`; `ViaBackwards` — от `ViaVersion`; `StPvpRoom` и `DHallowen` — кастомные (Lunacy/Saturn/Donar1dze).

5. `server.properties`: `online-mode=false`, `enforce-secure-profile=true`, порт 25569.
