# Tangyuan Public API (`tangyuan-api` · `API_VERSION = "1.3"`)

> **MIT-licensed `compileOnly` SPI for building external adapters against [Tangyuan（汤圆）](https://github.com/wenhaokevin39-dot/tangyuan)**  
> **用于为 [汤圆（Tangyuan）](https://github.com/wenhaokevin39-dot/tangyuan) 开发外部模组适配器的 MIT 协议独立公共 API（`compileOnly` 存根）**

---

## Overview / 简介

This repository exposes **only** the `tangyuan.api.*` public Service Provider Interface (`API_VERSION = "1.3"`) under the **MIT License**. It contains zero Tangyuan core implementation, zero GL/shader code, and zero internal dependencies — allowing both **open-source** (e.g. LGPL/MIT/Apache) and **closed-source** mods to compile external adapters cleanly against `tangyuan-api-1.3.jar` with 100% binary compatibility against the runtime Tangyuan mod jar.

本仓库仅以 **MIT 协议** 公开 `tangyuan.api.*` 公共渲染接口（`API_VERSION = "1.3"`）。其中不包含任何汤圆核心实现、GL 着色器或内部包引用，开源与闭源模组均可将 `tangyuan-api-1.3.jar` 作为 `compileOnly` 编译依赖，在运行时与官方汤圆 `.jar` 保持 100% 二进制兼容。

> **Official Live Example / 官方参考实现**：  
> **[`shanhaiscroll`](https://github.com/wenhaokevin39-dot/shanhaiscroll)** (`LGPL-3.0-only`) — production adapters for MTS, TACZ, GeckoLib, SuperbWarfare (SimpleBedrockModel v2), TouhouLittleMaid, and OpenYSM.

---

## Core Types / 核心接口概览

| Class / Interface | Role / 职责 |
| --- | --- |
| `TangyuanEngine` | Adapter registry (`registerAdapter`, `unregisterAdapter`, `findAdapter`), queue creation (`createQueue`), shader/entity hooks (`registerShaderPrefix`, `registerExcludedEntityNamespace`, `registerBlockEntitySkipFilter`), engine/GPU capability status (`isEngineEnabled`, `isGpuSupported`, `unsupportedReason`), `API_VERSION = "1.3"`. |
| `TangyuanAdapter` | Lifecycle SPI implemented by external adapters (`onConfigSync`, `onWorldFrameBegin`, `onShadowPassBegin`, `onFlushStage`, `onWorldFrameEnd`, `onResourceReset`, `onBeginWindow`, `snapshot`). |
| `TangyuanQueue` | Shader-agnostic draw submission queue (`submitMeshFast`, `submitMeshFastUv`, `submitRiggedFast`, `submitKineticGroup`, `submitDynamicBuffer`, `flush`, `fail`). |
| `TangyuanMesh` | Immutable static mesh handle & builder (`fromTriangles`, `fromColoredTriangles`, `fromLitTriangles`, `builder(quadCapacity)`, `packRgba`, `packLight8`). |
| `TangyuanRiggedMesh` | Immutable rigid-bone-palette skinned mesh handle & builder (`writeHiddenBone`, `markBoneIlluminated`, `clearBoneIlluminated`). |
| `TangyuanKineticGroup` | GPU-evaluated parametric kinetic instance group (`MODE_SKIP`, `MODE_ROTATING`, `MODE_SCROLLING`, `FLOATS_PER_INSTANCE = 20`). |
| `TangyuanWorldContext` | Shared world render context, pass state (`PassKind`), camera/frustum queries, `RenderType` resolution/unwrapping, and shadow pass scope hooks. |
| `HudApi` | Public 2D HUD batch facade (`isHudPipelineActive`, `submitFillFloat`). |
| `DynamicGeometryKey`, `DrawOrder`, `FlushStage`, `FlushResult`, `PassKind`, `AdapterStats`, `BlockEntitySkipFilter` | Supporting value types, enums, and functional filter interfaces. |

---

## Usage (`compileOnly`) / 使用方式

- Compile your adapter against `tangyuan-api-1.3.jar` (**never** shade or bundle the stubs into your jar!).
- At runtime, require the **Tangyuan** mod jar (`tangyuan` `0.28.1` or compatible `API_VERSION` `1.3` release) in `mods/`.
- **Zero-internal-dependency contract**: Adapters must only import `tangyuan.api.*` (never `tangyuan.gl.*`, `tangyuan.vanilla.*`, `tangyuan.core.*`, etc.).

---

## Building & Binary Parity Verification / 构建与二进制兼容校验

```powershell
$env:PATH = "C:\Program Files\Java\jdk-17\bin;$env:PATH"
powershell -ExecutionPolicy Bypass -File .\build.ps1 -Game "<path-to-.minecraft>"
```

Pass `-TangyuanJar <path-to-tangyuan-0.28.1.jar>` to also run `ApiStubParityCheck`, which verifies via ASM:
1. 100% public class, field, constant, constructor, and method descriptor parity against the runtime Tangyuan jar's `tangyuan/api/*.class`;
2. Zero references to any internal non-`tangyuan.api` package inside `tangyuan-api-1.3.jar`.

---

## License / 授权协议

Copyright (c) 2026 `Wenhao_Kevin39`.  
Licensed under the **MIT License** — see [`LICENSE`](./LICENSE) (packaged as `META-INF/LICENSE` inside `tangyuan-api-1.3.jar`).

Note: The runtime **Tangyuan** core engine is separately licensed under **All Rights Reserved + Custom Exceptions** at [`wenhaokevin39-dot/tangyuan`](https://github.com/wenhaokevin39-dot/tangyuan).
