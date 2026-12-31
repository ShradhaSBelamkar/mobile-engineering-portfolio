# Startup & Crash Monitoring Checklist

## Before release
- [ ] Size diff report reviewed; budget exceptions approved
- [ ] Macrobenchmark startup test green on a mid-range device profile
- [ ] R8 mapping file uploaded for deobfuscation
- [ ] Feature flags default to safe values; kill switches tested

## Staged rollout
- [ ] 1% → 5% → 20% → 50% → 100% with crash/ANR gates at each step
- [ ] Crash-free rate and top new crashes reviewed daily during rollout
- [ ] Startup time and slow-frame rate compared with previous release

## After release
- [ ] Post-release review: size, startup, crashes, ANRs, user reviews
- [ ] File follow-ups for the top 3 performance regressions
- [ ] Update budgets if product scope changed
