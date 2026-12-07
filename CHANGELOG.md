# DavFoodEffects changelog

## 1.2.0

- Ignore canceled or air-item consumes, including cave air and void air.
- Track delayed effect application per player; cancel superseded tasks, and clear pending work at disconnect and disable.
- Preserve consumption-transaction checks and apply configurable rules to material- and PDC-matched items.

## Verification

The exact release JAR enabled and handled console version and reload operations on isolated Paper 26.2 build 134 / Java 25, alongside PlaceholderAPI, Vault and LuckPerms. Unit regressions passed; this was a bounded check, not a production-load guarantee.
