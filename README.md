<div align="center">

<img src="pack.png" width="128" alt="High Water icon" />

# High Water

**Floods the entire Overworld up to y=256 — survive an endless ocean with no dry land.**

![Minecraft](https://img.shields.io/badge/Minecraft-26.4-brightgreen)
![Type](https://img.shields.io/badge/type-Data%20Pack-blue)
![Pack format](https://img.shields.io/badge/pack__format-129.0-orange)

</div>

---

## English

A data pack that turns the Overworld into one giant ocean. Sea level is raised to **y=256** and aquifers are disabled, so water fills everything below it. Vanilla terrain and biomes still generate — they're just submerged. Mountains become rare underwater ridges; dry land is gone.

Built for boat survival, "ocean only" challenges, and hardcore runs where every block of dirt is precious.

### Features
- 🌊 **Flooded world** — sea level 63 → 256, aquifers off, one uniform ocean.
- 🏝️ **Vanilla terrain & biomes**, fully submerged.
- 🚫 **No floating land structures** — villages, pillager outposts, witch huts, igloos, desert pyramids, jungle temples, woodland mansions, ruined portals and abandoned camps are disabled.
- 🚢 **Underwater & buried structures still spawn** — shipwrecks, ocean ruins, trail ruins, ocean monuments, buried treasure, and all underground structures.
- 🟩 **Wandering Trader sells grass blocks** (1 emerald → 4), so dirt isn't impossible in a world with no land.
- 🏆 **Custom advancement tab "High Water"** — 20 themed advancements.

### Downloads
Download one ZIP for Minecraft 26.4 from [`dist/`](dist).
- [`HighWater-v1.2.0-mc26.4.zip`](dist/HighWater-v1.2.0-mc26.4.zip) (English)
- [`HighWater-v1.2.0-mc26.4-uk.zip`](dist/HighWater-v1.2.0-mc26.4-uk.zip) (Ukrainian)

For Minecraft 26.3, use v1.1.0. For Minecraft 26.2, use v1.0.0. Both earlier releases are in `dist/`.

The unpacked sources live in [`en/`](en) and [`uk/`](uk). Pick **one** build — don't load both in the same world.

### Installation (apply when CREATING the world)
World-generation settings are locked in at world creation — adding the pack to an existing world will **not** flood it.
1. **Singleplayer → Create New World → More → Data Packs**.
2. Drag the chosen ZIP onto the screen and move it to the **Selected** column.
3. Create the world — you'll spawn underwater.

> The advancements and the trade also work on an existing world via `/reload`; only the flooding and structure changes require a fresh world.

### Recommended seed
Seed **`-322026680007972738`** had a shipwreck near spawn in 26.2. Its shipwreck location has not been rechecked in 26.4.

### Tips
- **Lava & obsidian:** with aquifers off, caves are water-filled from y=-54 up to y=256. Natural lava only exists **below y=-54** (just above bedrock). Dig down to ~y=-55, then pour water on the lava to make obsidian.

### Compatibility
- Minecraft Java Edition **26.4** (data pack format **129.0**).
- Server-side / world-gen only — no client mod required. Works in vanilla and with Fabric / Sodium / Iris.

Before upgrading an existing High Water world, back it up and close it. Replace the old ZIP with the 26.4 build in the same language, then reopen the world in Minecraft 26.4. Existing chunks keep their blocks. New chunks use 26.4 generation and can differ at chunk borders.

This pack preserves vanilla biome diversity, including land biomes beneath the water; it does not restrict the biome source to ocean biomes.

### Localization
Advancement strings live in [`translations/`](translations) (`en_us.json`, `uk_ua.json`). Contributions for more languages are welcome.

---

## Українською

Датапак, що перетворює Звичайний світ на один величезний океан. Рівень моря піднято до **y=256**, вода заповнює все нижче. Ванільний рельєф і біоми генеруються як завжди — просто затоплені. Гори стають рідкісними підводними хребтами; суші немає.

Створено для виживання на човні, челенджів «лише океан» і хардкорних проходжень, де кожен блок землі — на вагу золота.

### Можливості
- 🌊 **Затоплений світ** — рівень моря 63 → 256, суцільний океан.
- 🏝️ **Ванільний рельєф і біоми**, повністю під водою.
- 🚫 **Жодних наземних структур, що спливають** — села, застави розбійників, хатинки відьом, іглу, пустельні храми, храми в джунглях, особняки, зруйновані портали та покинуті табори вимкнено.
- 🚢 **Підводні та закопані структури генеруються** — затонулі кораблі, океанські руїни, стежкові руїни, океанські монументи, закопані скарби й усі підземні структури.
- 🟩 **Мандрівний торговець продає дерен** (1 смарагд → 4), щоб землю можна було дістати у світі без суші.
- 🏆 **Власна вкладка досягнень «Велика вода»** — 20 тематичних досягнень.

### Завантаження
Завантаж один ZIP для Minecraft 26.4 з теки [`dist/`](dist).
- [`HighWater-v1.2.0-mc26.4.zip`](dist/HighWater-v1.2.0-mc26.4.zip) (англійською)
- [`HighWater-v1.2.0-mc26.4-uk.zip`](dist/HighWater-v1.2.0-mc26.4-uk.zip) (українською)

Для Minecraft 26.3 використовуй v1.1.0, а для Minecraft 26.2 підійде v1.0.0. Обидві попередні версії є в `dist/`.

Розпаковані джерела — у [`en/`](en) та [`uk/`](uk). Обери **одну** збірку — не вмикай обидві в одному світі.

### Встановлення (під час СТВОРЕННЯ світу)
Параметри генерації світу фіксуються при створенні — додавання набору до наявного світу його **не** затопить.
1. **Одиночна гра → Створити світ → Ще → Набори даних**.
2. Перетягни обраний ZIP у вікно та перенеси праворуч у «Вибрані».
3. Створи світ — ти з'явишся під водою.

> Досягнення й торгівля працюють і в наявному світі через `/reload`; затоплення та зміни структур потребують нового світу.

### Рекомендований сід
У версії 26.2 сід **`-322026680007972738`** мав затонулий корабель біля точки появи. Розташування корабля у 26.4 ще не перевірено.

### Поради
- **Лава та обсидіан:** з вимкненими водоносними шарами печери залиті водою від y=-54 до y=256. Природна лава є лише **нижче y=-54** (одразу над корінною породою). Копай до ~y=-55, потім вилий воду на лаву, щоб отримати обсидіан.

### Сумісність
- Minecraft Java Edition **26.4** (формат набору даних **129.0**).
- Лише серверна частина / генерація світу — клієнтський мод не потрібен. Працює у ванілі та з Fabric / Sodium / Iris.

Перед оновленням наявного світу High Water зроби резервну копію та закрий світ. Заміни старий ZIP збіркою для 26.4 тією самою мовою й відкрий світ у Minecraft 26.4. Згенеровані чанки зберігають свої блоки. Нові чанки використовують генерацію 26.4 і можуть відрізнятися на межах.

Набір зберігає різноманіття ванільних біомів, зокрема наземні біоми під водою; він не обмежує генерацію лише океанськими біомами.

### Локалізація
Тексти досягнень — у теці [`translations/`](translations) (`en_us.json`, `uk_ua.json`). Переклади іншими мовами вітаються.

---

<div align="center">
Made for Minecraft 26.4 · License: MIT
</div>

## Development

Build both ZIPs with `powershell -File scripts/build.ps1`.

Run the integration checks with JDK 25 and the official Minecraft 26.4 server JAR.

```powershell
powershell -File tests/validate.ps1 -JavaHome "C:\path\to\jdk-25" -ServerJar "C:\path\to\server-26.4.jar"
```

The checks load each ZIP through Minecraft's registry and resource loaders. They verify that all 20 advancements load, the setup and tick functions are registered, the grass trade is in the wandering trader's common pool, and the expected structure sets are active or disabled. They sample the seafloor, water and air in 147 base terrain columns across three seeds. The checks run locally without a network server or graphical client. Runtime files and logs stay in `.validation/`.

See the [official Minecraft Java 26.4 release notes](https://www.minecraft.net/en-us/article/minecraft-java-edition-26-4) for the data pack changes.
