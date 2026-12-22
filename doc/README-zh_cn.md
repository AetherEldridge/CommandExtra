> 机器翻译或AI编写，部分词汇可能不符合游戏内表述。

# Mnohrato 的附加命令

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-green)
![Loader](https://img.shields.io/badge/Forge-47.4.20-orange)
![License](https://img.shields.io/badge/License-GPLv3+-yellow)

![KubeJS](https://img.shields.io/badge/KubeJS-2001+-darkblue)
![Rhino](https://img.shields.io/badge/Rhino-2001+-darkgray)

## 简介

随手写的命令模组，想到什么写什么，纯粹为了自己的 Minecraft 圈子方便而写，维护能力有限。

如果觉得好用或觉得可能会好用，那么非常感谢您的赏识，
但可惜代码能力一般，这个项目不会发 release，
还麻烦自行把这个 clone 到本地编译获取模组 JAR。

## [使用方法](usage-zh_cn.md)

## 兼容性

- 此模组使用 Forge 47.4.20 与 Minecraft 1.20.1 编写
- 同时，以下依赖是可选的
  - KubeJS 版本 2001 或更高。
  - Rhino 版本 2001 或更高。
- 版本相近的相关依赖项虽然理应能够正常运行，但不保证能避免一切严重问题。
- 暂时没有发现不兼容模组（正如我刚才所说，这个模组是随手写的，能跑起来就是能兼容）

## 构建

1. 使用 Git 克隆此仓库或下载源代码解压
2. 使用 IntelliJ IDEA 打开
3. 导入完成后，运行

```bash
gradlew build
```

4. 项目生成的 `build` 目录下，可以找到生成的 Jar

## 版权

- 本项目使用 GNU 通用公共许可证第三版及更高版本开源，详情请阅读 [LICENSE](../LICENSE) 文件。
- 对于整合包作者，您可以自由地将此模组放入您的整合包中，亦可以用于辅助整合包或模组的设计，除许可证规定的行为外，无需将整合包以相同许可证开源。
