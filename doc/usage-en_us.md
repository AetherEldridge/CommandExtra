> Machine-translated or AI-written, some words might not match the in-game terminology.

# Mnohrato's Command Extra — Usage

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-green)
![Loader](https://img.shields.io/badge/Forge-47.4.20-orange)
![License](https://img.shields.io/badge/License-GPLv3+-yellow)

## Commands

### Teleport to Player: `tp2p`

<details>
<summary>Click to expand/collapse</summary>

Contains 1 parameter, requires permission level 0.

You can view usage here with `/tp2p help`.

- `/tp2p <player>`: Teleport to the specified player's location.
- `/tp2p back`: Return to the location where the last `/tp2p <player>` or `/tp2p spawnpoint` command was run.
- `/tp2p help`: Show usage instructions.
- `/tp2p memorize`: Remember your current location.
- `/tp2p spawnpoint`: Teleport to your spawn point.
- `/tp2p death`: Teleport to your last death location. Warning: deadly dangers might still be there!

</details>

---

### Teleport to Dimension: `tpdim`

<details>
<summary>Click to expand/collapse</summary>

Contains 2 parameters, requires permission level 2.

- `/tp2p <dimension>`: Teleport to the specified dimension at the same coordinates as your current dimension.
- `/tp2p <dimension> <coordinates>`: Teleport to the specified coordinates in the specified dimension.

</details>

---

### Suicide: `suicide`

<details>
<summary>Click to expand/collapse</summary>

Contains 0 parameters, requires permission level 0.

- `/suicide`: Kill yourself. Note: If keep-inventory is disabled in the server, or you haven't added mods like
  tombstones or corpses, you might lose your items.

</details>

---

### List Registry: `reglist`

<details>
<summary>Click to expand/collapse</summary>

Contains 2 parameters, requires permission level 2.

- `/reglist <namespace> <type>`: Outputs the registry entries of the specified namespace and type from the current game
  registry to the specified path.
  - The `<namespace>` parameter can have the special value `all_namespace`, which means all namespaces.
  - The `<type>` parameter can have the special value `all_type`, which means all types.

The output path is `${output_path}/reglist/${<namespace>}/${<type>}.csv`

</details>

---

### Output Recipes: `orecipes`

<details>
<summary>Click to expand/collapse</summary>

Contains 1 parameter, requires permission level 2.

- `/orecipes <bool>`: Set the output status; recipes will only be output during resource loading if the status is set to
  `true`.
- `/orecipes`: Toggle the output status; recipes will only be output during resource loading if the status is `true`.

If the output status is `true`, when loading resources, it will check the list of regular expressions in the
configuration.
If a recipe's `ResourceLocation` matches any of the regexes, that recipe will be output.

The state is `false` every time the game starts.

The output path is `${output_path}/orecipes/`, with a structure identical to the `data` folder in the datapack.

</details>

---

## Config

All outputs of this mod are under this path, with the next-level folder under the version folder as the root.

```toml
output_path = "local/cmdextra"
```

> For example:
>
> Files output by `reglist` are under `local/cmdextra/reglist`,
> files output by `orecipes` are under `local/cmdextra/orecipes`, and so on.

---

`orecipes` command uses the following list of regular expressions

```toml
output_recipes = ["minecraft:.*"]
```

> E.g. This means it outputs all recipes with the `minecraft` namespace.

---
