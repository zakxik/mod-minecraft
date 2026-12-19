# GemCraft (Fabric, Minecraft 1.21)

Dodaje **rubin** i **szafir**:
- rudy (zwykła i głębinowa) generują się w Overworldzie (rubin: y -64..16, szafir: y -32..48),
- ruda wymaga kilofa co najmniej żelaznego, daje klejnot (działa Fortuna i Silk Touch),
- z klejnotów craftujesz miecz, kilof, siekierę, łopatę, motykę oraz hełm, napierśnik, nogawice i buty (przepisy jak z diamentów),
- własna zakładka w trybie kreatywnym.

## Budowanie
Wymagane: JDK 21.
    ./gradlew build        (Windows: gradlew.bat build)
Gotowy mod: build/libs/gemcraft-1.0.0.jar -> wrzuć do folderu mods razem z Fabric API.
Do testów: ./gradlew runClient

## Gdzie co zmieniać
- statystyki narzędzi: item/GemTier.java, zbroi: item/GemArmor.java
- ilość i wysokość rud: data/gemcraft/worldgen/placed_feature/*.json
- tekstury: assets/gemcraft/textures (zastąp własnymi, np. z Blockbench/Aseprite)
