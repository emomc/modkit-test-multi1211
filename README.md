# EMC Test Multi — 开发说明

本项目由 EMC ModKit 生成，版本已固定，便于以后复现：

- Minecraft：1.21.1
- 加载器：fabric / neoforge
- Java：21
- Gradle：8.12.1
- Fabric Loader：0.20.1
- NeoForge：21.1.267

## 构建

```bat
gradlew.bat build
```

产物在 build/libs/ 下（各加载器模块各自的 build/libs/）.

## 运行

```bat
gradlew.bat runClient
gradlew.bat runServer
```

## 目录

- src/main/java/：源代码
- src/main/resources/：资源与模组元数据
- common/：两个加载器共用的纯 Java 代码
- fabric/、neoforge/：各自的入口与打包

> 本文件由 EMC ModKit 生成，可自由修改。构建失败时日志会保存在 .emcmodkit/last-build.log。

`提示`：命令行构建时可加 `--offline` 使用本地依赖缓存。
