> 机器翻译或AI编写，部分词汇可能不符合游戏内表述。

# Mnohrato 的附加命令 —— 使用方法

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-green)
![Loader](https://img.shields.io/badge/Forge-47.4.20-orange)
![License](https://img.shields.io/badge/License-GPLv3+-yellow)

![KubeJS](https://img.shields.io/badge/KubeJS-2001+-darkblue)
![Rhino](https://img.shields.io/badge/Rhino-2001+-darkgray)

## 命令

> 提示：
> - 有些开发者辅助性的命令不需要实际游玩时快速输入，为了防止根命令重名，这些命令会作为 `cmdex` 的子命令加入。
> - 诸如 `suicide`，`tp2p` 等游戏中需要大量使用的命令则不会放入。
> - 如果无法找到某个命令，可以尝试在 `cmdex` 的子命令中查找。

此模组的所有输出都在此路径下，此路径以版本文件夹的下一级目录为根。

```toml
output_path = "local/cmdextra"
```

> 如此处：
>
> `reglist` 输出的文件在 `local/cmdextra/reglist` 下，
> `orecipes` 输出的文件在 `local/cmdextra/orecipes` 下，以此类推。

### 传送到玩家：`tp2p`

<details>
<summary>点击展开/折叠</summary>

包含 1 个参数，需要权限 0。

此处用法可以通过 `/tp2p help` 输出

- `/tp2p <玩家>`: 传送到指定玩家的位置。
- `/tp2p back`: 回到上次执行`/tp2p <玩家>`或`/tp2p spawnpoint`时的位置。
- `/tp2p help`: 输出用法。
- `/tp2p memorize`: 记住当前位置。
- `/tp2p spawnpoint`: 传送到重生点。
- `/tp2p death`: 传送到上次死亡的位置。注意：致命危险可能仍然存在！

</details>

---

### 传送到维度：`tpdim`

<details>
<summary>点击展开/折叠</summary>

包含 2 个参数，需要权限 2。

- `/tp2p <维度>`: 传送到指定维度，与当前维度同一坐标处。
- `/tp2p <维度> <坐标>`: 传送到指定维度的指定坐标处。

</details>

---

### 自尽：`suicide`

<details>
<summary>点击展开/折叠</summary>

包含 0 个参数，需要权限 0。

- `/suicide`: 杀死自己。注意：如果服务器没有开启保留物品栏，或没有加入诸如墓碑或尸体一类模组，物品可能丢失。

</details>

---

### 列出注册表：`reglist`

<details>
<summary>点击展开/折叠</summary>

包含 2 个参数，需要权限 2。

- `/reglist <命名空间> <类型>`: 将当前游戏注册表中，指定命名空间，指定类型的注册项输出到指定路径。
    - `<命名空间>` 参数可以有特殊值 `all_namespace`，代指所有命名空间
    - `<类型>` 参数可以有特殊值 `all_type`，代指所有类型

输出的目标路径为，`${output_path}/reglist/${<命名空间>}/${<类型>}.csv`

</details>

---

### 输出配方：`orecipes`

<details>
<summary>点击展开/折叠</summary>

包含 1 个参数，需要权限 2。

- `/orecipes <bool>`: 设置输出状态，仅在输出状态为 `true` 时，资源加载过程中会输出配方
- `/orecipes`: 切换输出状态，仅在输出状态为 `true` 时，资源加载过程中会输出配方

如果输出状态为 `true`，则加载资源时，会查询配置项中的正则表达式列表。如果配方的 `ResourceLocation` 符合任一正则，则输出此配方。

状态在游戏每次启动时都是 `false`。

输出的目标路径为，`${output_path}/orecipes/`，输出结构和数据包 `data` 目录下的相同

### 相关配置

`orecipes` 命令使用的正则表达式列表

```toml
output_recipes = ["minecraft:.*"]
```

> 如此处表示输出所有命名空间为 `minecraft` 的配方。


</details>

---

### 输出依赖图：`dependency_graph`

<details>
<summary>点击展开/折叠</summary>

包含 0 个参数，需要权限 2。

- `/dependency_graph`: 将当前运行环境中的模组依赖图输出为 Mermaid 文件。

输出路径为 `${output_path}/dependency_graph/<当前时间>.mmd`。

图中节点表示模组，箭头由模组指向其依赖的模组。实线表示强制依赖，虚线表示可选依赖。节点形状表示运行环境：

- `[...]` 为通用，
- `([...])` 为仅客户端，
- `{{...}}` 为仅服务端。

`forge` 与 `minecraft` 不绘制；通过 Jar-in-Jar 加载的模组会用子图包围。

### 相关配置

`dependency_graph` 命令是否忽略没有任何依赖关系的模组（与 `forge`、`minecraft` 的依赖不计入）

```toml
[dependency_graph]
ignore_isolated_mods = true
```

> 仅在为 `true` 时，只与 `forge` 或 `minecraft` 相连（或完全孤立）的模组不会出现在图中。

</details>

---

<style>
    details {
        background-color: #333333;
        margin: 1em 0.5em;
        padding: 0.3em 1em;
    }
</style>
