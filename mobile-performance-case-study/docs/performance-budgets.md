# Performance Budgets (example targets)

| Metric | Budget | Measured by |
|---|---|---|
| App download size | No regression > 1 MB without approval | CI size report on AAB |
| Cold start (P50, mid-range device) | < 2.0 s to first meaningful frame | Macrobenchmark / Firebase Performance |
| Frame rendering | < 1% slow frames, 0 frozen frames in core flows | Perfetto / JankStats |
| Crash-free users | ≥ 99.5% per release | Crashlytics |
| ANR rate | Below Play vitals bad-behaviour threshold | Play Console vitals |
| Memory | No OOM trend growth release-over-release | Profiler + vitals |

Budgets are product decisions: set them with PM/design, automate the checks, review exceptions explicitly.
