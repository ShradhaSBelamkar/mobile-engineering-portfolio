# Mobile Release Checklist & Playbook


![UI look](docs/ui-look.png)

A practical release playbook based on mobile release-management experience:
predictable trains, staged rollout, observable health and a rehearsed rollback.

> Portfolio sample only — generic examples, no employer or client process details.

## Release flow

```mermaid
flowchart LR
    Freeze[Code Freeze] --> CI[CI: lint, test, build]
    CI --> QA[QA Sign-off]
    QA --> Internal[Internal Track]
    Internal --> Staged[Staged Rollout]
    Staged --> Monitor[Crash / ANR / KPI Watch]
    Monitor -->|Healthy| Full[100% Rollout]
    Monitor -->|Regression| Halt[Halt & Hotfix]
```

## Before release

- [ ] Version name/code bumped; changelog written for users and support.
- [ ] Feature flags default safely; remote config values verified.
- [ ] Database migrations tested from the previous two production versions.
- [ ] Deep links, push notifications and payments/chat critical paths smoke-tested.
- [ ] ProGuard/R8 mapping and native symbols archived for crash de-obfuscation.
- [ ] Privacy declarations, permissions and store listing screenshots current.

## During rollout

- [ ] Start at 1–5% for high-risk releases; expand only on healthy signals.
- [ ] Watch crash-free users, ANRs, startup time, API error rate and key funnel.
- [ ] Named release owner, on-call engineer and rollback decision-maker online.
- [ ] Halt criteria agreed before rollout begins, not during an incident.

## After release

- [ ] Confirm 100% rollout and store availability in all target regions.
- [ ] Tag the release, archive artefacts and publish internal release notes.
- [ ] Review escaped defects; add regression tests and checklist items.
