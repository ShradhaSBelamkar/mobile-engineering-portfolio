#!/usr/bin/env bash
# Illustrative CI size gate: fail if the AAB grows beyond a budget.
set -euo pipefail
AAB_PATH="${1:?usage: size-report.sh <path-to-aab> [budget-mb]}"
BUDGET_MB="${2:-30}"
SIZE_BYTES=$(stat -c%s "$AAB_PATH" 2>/dev/null || stat -f%z "$AAB_PATH")
SIZE_MB=$(( SIZE_BYTES / 1024 / 1024 ))
echo "AAB size: ${SIZE_MB} MB (budget: ${BUDGET_MB} MB)"
if [ "$SIZE_MB" -gt "$BUDGET_MB" ]; then
  echo "::error::App size ${SIZE_MB} MB exceeds budget ${BUDGET_MB} MB"
  exit 1
fi
echo "Size budget OK"
