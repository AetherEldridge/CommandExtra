> Machine-translated or AI-written, some words might not match the in-game terminology.

# Mnohrato's Command Extra — Usage

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-green)
![Loader](https://img.shields.io/badge/Forge-47.4.20-orange)
![License](https://img.shields.io/badge/License-GPLv3+-yellow)

![KubeJS](https://img.shields.io/badge/KubeJS-2001+-darkblue)
![Rhino](https://img.shields.io/badge/Rhino-2001+-darkgray)

## Commands

> Tip:
> - Some developer helper commands don’t need to be typed quickly during actual gameplay. To avoid conflicts with main
    commands, these commands are added as subcommands under `cmdex`.
> - Commands that are used frequently in the game, like `suicide` or `tp2p`, are not included.
> - If you can’t find a certain command, try looking for it among the `cmdex` subcommands.

All outputs of this mod are under this path, with the next-level folder under the version folder as the root.

```toml
output_path = "local/cmdextra"
```

> For example:
>
> Files output by `reglist` are under `local/cmdextra/reglist`,
> files output by `orecipes` are under `local/cmdextra/orecipes`, and so on.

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

#### Related Config(s)

`orecipes` command uses the following list of regular expressions

```toml
output_recipes = ["minecraft:.*"]
```

> E.g. This means it outputs all recipes with the `minecraft` namespace.


</details>

---

### Output Dependency Graph: `dependency_graph`

<details>
<summary>Click to expand/collapse</summary>

Contains 0 parameters, requires permission level 2.

- `/dependency_graph`: Outputs the mod dependency graph of the current runtime as a Mermaid file.

The output path is `${output_path}/dependency_graph/<current time>.mmd`.

Nodes represent mods, and arrows point from a mod to the mods it depends on. Solid arrows mean mandatory
dependencies, dashed arrows mean optional ones. Node shapes indicate the runtime environment:

- `[...]` for both sides,
- `([...])` for client only,
- `{{...}}` for server only.

`forge` and `minecraft` are not drawn; mods loaded through
Jar-in-Jar are grouped in subgraphs.

#### Related config(s)

Whether the `dependency_graph` command omits mods without any dependency relationship

```toml
ignore_isolated_mods = true
```

> When `true`, mods that are only connected to `forge` or `minecraft` (or not connected at all) are left out of the
> graph.

</details>

---

<style>
    details {
        background-color: #333333;
        margin: 1em 0.5em;
        padding: 0.3em 1em;
    }
</style>
