# Mobile Performance Case Study — APK Size Optimisation


![UI look](docs/ui-look.png)

A documented case study based on a result from my résumé: **APK size reduced by 50%, from 60 MB to 30 MB**. This repository contains the method, budgets and checklists — not employer code or assets.

## Why size matters
Smaller APK/AAB means faster downloads on constrained networks, higher install conversion, less device storage pressure and quicker updates.

## Method
```mermaid
flowchart TD
  A[Measure: APK Analyzer + bundletool] --> B[Find: largest dex, resources, native libs, assets]
  B --> C[Remove: unused code/resources, duplicate libs]
  C --> D[Optimise: R8 shrinking/obfuscation, resource shrinking]
  D --> E[Split: App Bundle, ABI/density/language splits, dynamic delivery]
  E --> F[Compress: WebP/AVIF, vector drawables, asset compression]
  F --> G[Verify: size budget in CI, smoke + regression tests]
  G --> A
```

## Typical wins (illustrative breakdown)
| Area | Technique |
|---|---|
| Code | R8 full mode, remove unused dependencies, modularise features |
| Resources | `shrinkResources`, remove unused locales/densities, vector drawables |
| Images | WebP conversion, right-size assets, no duplicate resolutions |
| Native libs | ABI splits via App Bundle, strip symbols, audit `.so` size |
| Delivery | Play App Bundle + dynamic feature modules for rarely-used flows |

## Performance budgets
- Download size budget enforced in CI; PRs that grow size beyond threshold need justification.
- Cold start, frame time (jank), memory and crash-free rate tracked per release.
- See [docs/performance-budgets.md](./docs/performance-budgets.md) and [docs/monitoring-checklist.md](./docs/monitoring-checklist.md).

## Experience mapping
Android platform work, APK optimisation (60 MB → 30 MB), CI/CD and release management across 8+ squads, crash/performance monitoring discipline.
