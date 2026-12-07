# DavFoodEffects

<img src="assets/dav-foodeffects-icon.webp" width="96" height="96" alt="DavFoodEffects icon">

Define which potion effects food and other consumable items add, replace, or suppress.

| Build detail | Value |
| --- | --- |
| Release version | `1.2.0` |
| Compile target | Paper / Minecraft Java 26.2 (Paper API build 135), Java 25 |
| Bukkit plugin ID | `AbyssalDominionFoodEffects` |

**DavFoodEffects** is the public display name. The Bukkit plugin ID, data directory, commands, and permission nodes keep their existing names. The compile target is not a claim of runtime coverage on other Paper versions or Folia.

## Install or upgrade

1. Download [`DavFoodEffects-1.2.0.jar`](https://github.com/simpolXD/FoodEffects/releases/latest), or build this source with Maven on JDK 25: `mvn clean verify`. The source build outputs `target/abyssaldominion-foodeffects-1.2.0.jar`.
2. Stop the server, back up the previous JAR and `plugins/AbyssalDominionFoodEffects/`, and replace the old JAR in `plugins/`. Leave the data directory in place; do not leave two copies of the plugin JAR installed.
3. Start Paper, check that the plugin enables, and edit the generated files in `plugins/AbyssalDominionFoodEffects/`. Test in staging before replacing a production copy.

## Create a food rule

Open `config.yml`. Add a rule under `items` keyed by a vanilla material. For example, add Speed I for 10 seconds after eating bread:

```yaml
items:
  BREAD:
    remove-effects: []
    replace-effects: {}
    add-effects:
      SPEED:
        duration: 10
        amplifier: 0
        particles: true
        icon: true
```

Merge the example into the existing `items` section, rather than adding a second YAML `items` key. Durations are seconds and amplifiers start at zero. `remove-effects` lists effects granted by that consume operation; `replace-effects` maps those effect names to new settings. A rule in `custom-items` can identify a vanilla material plus exact string-valued Persistent Data Container keys and takes precedence over the generic material rule when it matches.

Run `/foodfx reload` with `abyssaldominion.foodeffects.reload`, then test the rule in Survival. Invalid reloads retain the last valid configuration. `/foodfx version` uses `abyssaldominion.foodeffects.version`. PlaceholderAPI is optional. Splash and lingering potions are not consumed items; effects granted separately by custom plugins require separate verification.

If you also run DavGodapple, configure only one of the two plugins to control Regeneration from enchanted golden apples.

## Roll back

Stop Paper and restore the previous JAR and matching data-folder backup, then restart and check the console. Keep separate world and economy backups if your test changes those systems.

See [CHANGELOG.md](CHANGELOG.md) for the source-version notes.
