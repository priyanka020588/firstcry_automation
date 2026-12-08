# SDET-37 reference breakdown

Canonical example: [SDET-37](https://etltester.atlassian.net/browse/SDET-37) — *[Phase 5] CI pipeline — connect local tests to GitHub Actions*

Use this as the gold standard when applying [SKILL.md](SKILL.md).

## Summary

- Phase tag in title: `[Phase 5]`
- Type: Task, Priority: Medium
- Labels: `github-actions`, `learning`, `phase-5-ci`

## Section map (what good looks like)

| Section | SDET-37 behavior |
|---------|------------------|
| High-level objective | Problem framing (“tests only on laptop…”) + bold one-liner |
| Why this matters | Points at real workflow file (note: ticket text says `regression.yml`; repo may use `ci.yml` — tickets should use **current** paths) |
| Concept in simple terms | Ordered CI pipeline steps + PR vs nightly split |
| Files to read | Ordered list with one-line purpose each |
| Step-by-step tasks | 7 steps, one verb each |
| Acceptance criteria | Bullets map 1:1 to steps |
| Common mistakes | CI speed, artifacts, headless/CI drift |
| Git & PR | Prerequisite link (SDET-39), G1/G2/G3 with real commands, git AC |
| Cursor prompt | Numbered questions + framework name + ticket key |

## PR note from real completion

Assignee may complete learning **without** a PR when there is no diff vs `main` — ticket should still document that path under **PR: Not required** when appropriate. SDET-37 comment: no PR because nothing to compare; work captured in Jira comment.

## Epic context (SDET project)

Known epics (verify in Jira before linking):

| Key | Summary |
|-----|---------|
| SDET-40 | AI Adoption in SDET |
| SDET-18 | SDET Framework Learning — Demo Shop |
| SDET-2 | prog |

New tickets: always set epic per user request, not default to Phase 5 learning epic unless asked.

## Minimal Cursor prompt (style sample)

```text
I'm learning CI/CD for sdet_learning_demo (SDET-37).

1. Walk through .github/workflows/ci.yml step by step
2. What Maven command does CI run? How do I run the same thing locally?
3. What files get uploaded as artifacts and why?
4. How would I split workflow so smoke runs on PR and regression runs nightly?

Help me verify my smoke tests are tagged correctly and open a PR to watch GitHub Actions run.
```

When creating new tickets, swap key, paths, and questions; keep the same density and numbered structure. Always obtain user approval before `jira_create_issue`.