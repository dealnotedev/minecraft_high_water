# Changelog

## 1.2.0 - Minecraft 26.4

- Updated the English and Ukrainian builds to data pack format 129.0.
- Matched the 26.4 Overworld settings, including the new debug labels. The vanilla material rule now supplies stone. Sea level remains at Y=256 with aquifers disabled.
- Preserved the 20 advancements, grass-block trade and structure settings.
- Updated the integration checks to use the 26.4 generator and verify function tags, trader offers and the water column above the seafloor.

## 1.2.0 - Minecraft 26.4 (українською)

- Оновлено англійську й українську збірки до формату наборів даних 129.0.
- Оновлено налаштування генерації та назви показників налагодження для 26.4. Камінь тепер визначає ванільне правило матеріалів. Рівень моря залишається на Y=256, водоносні шари вимкнено.
- Збережено 20 досягнень, торгівлю дерном і налаштування структур.
- Тести використовують генератор 26.4 і перевіряють теги функцій, пропозиції торговця та шар води над дном.

## 1.1.0 - Minecraft 26.3

- Target data pack format 121.0 in both language builds.
- Rebase Overworld noise settings on the official 26.3 definitions, retaining sea level 256 and disabled aquifers. Use the new vanilla material rules, density functions, and spawn targets to preserve ores and terrain behavior.
- Convert advancement predicates from condition lists to typed predicates and rename the buried-treasure trigger field to `loot_tables`.
- Disable the newly added abandoned camps alongside the existing disabled surface structures.
- Keep all 20 advancements, the grass-block trade, and both language translations.
- Add repeatable ZIP builds and integration checks using the official 26.3 game code.
- Keep v1.0.0 archives for Minecraft 26.2; v1.1.0 requires 26.3.

## 1.1.0 - Minecraft 26.3 (українською)

- Оновлено обидві мовні збірки до формату наборів даних 121.0.
- Параметри генерації взято з офіційної версії 26.3 зі збереженням рівня моря 256 та вимкнених водоносних шарів.
- Оновлено предикати досягнень і поле `loot_tables` для закопаних скарбів.
- Вимкнено нові покинуті табори разом з іншими наземними структурами.
- Збережено всі 20 досягнень, торгівлю дерном та обидва переклади.
- Архіви v1.0.0 для 26.2 залишено; v1.1.0 потребує 26.3.

## 1.0.0 — Initial release

First release for Minecraft 26.2.

- 🌊 Floods the Overworld: sea level raised to y=256, aquifers disabled — the whole world becomes one ocean.
- 🏝️ Vanilla terrain and biomes are kept, just submerged.
- 🚫 Disabled floating land structures: villages, pillager outposts, witch huts, igloos, desert pyramids, jungle temples, woodland mansions, ruined portals.
- 🚢 Kept underwater/buried/underground structures: shipwrecks, ocean ruins, trail ruins, ocean monuments, buried treasure, mineshafts, strongholds, ancient cities, trial chambers.
- 🟩 Wandering Trader now sells grass blocks (1 emerald → 4).
- 🏆 "High Water" advancement tab with 20 themed advancements. The "100 Days" advancement grants when the world reaches in-game day 100 (counts day/night cycles, including nights skipped by sleeping).
- 🌐 Available in two builds: English (`en`) and Ukrainian (`ua`).

---

## 1.0.0 — Перший реліз

Перший випуск для Minecraft 26.2.

- 🌊 Затоплює Звичайний світ: рівень моря піднято до y=256, водоносні шари вимкнено — увесь світ стає океаном.
- 🏝️ Ванільний рельєф і біоми збережені, просто під водою.
- 🚫 Вимкнено наземні структури, що спливають: села, застави розбійників, хатинки відьом, іглу, пустельні храми, храми в джунглях, особняки, зруйновані портали.
- 🚢 Збережено підводні/закопані/підземні структури: затонулі кораблі, океанські руїни, стежкові руїни, океанські монументи, закопані скарби, шахти, фортеці, прадавні міста, випробувальні камери.
- 🟩 Мандрівний торговець тепер продає дерен (1 смарагд → 4).
- 🏆 Вкладка досягнень «Велика вода» з 20 тематичними досягненнями. Досягнення «100 днів» видається, коли світ досягає 100-го дня (рахуються цикли день/ніч, зокрема ночі, пропущені сном).
- 🌐 Доступно у двох збірках: англійська (`en`) та українська (`ua`).
