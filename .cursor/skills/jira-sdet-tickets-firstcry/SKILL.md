---
name: jira-sdet-tickets-firstcry
description: >-
  Create standardized SDET project Jira Tasks on etltester.atlassian.net for
  Firstcry automation work, with learning-style descriptions (objective, files,
  steps, acceptance criteria, PR workflow, Cursor prompt). Links issues to a
  user-chosen Epic under project SDET. Requires explicit human approval before
  jira_create_issue. Use when creating Jira tickets, SDET tasks, or copying the
  SDET-37 ticket pattern for a new epic.
---

# SDET Jira ticket creation (Firstcry)

Create **Task** issues in project **SDET** (`https://etltester.atlassian.net`) with descriptions that match the team standard. **Reference ticket:** [SDET-37](https://etltester.atlassian.net/browse/SDET-37).

**Framework repo** (paths in tickets are relative to this root unless the user names another repo):

`/Users/karanagarwal/projects/sdet_learning_demo`

## When to use

- User asks to create one or more SDET Jira tickets
- User wants tickets under **SDET** but linked to a **different Epic** than existing learning tickets
- User wants ticket bodies that double as Cursor prompts for implementers

## Prerequisites

- **Jira MCP** (`user-jira`) connected
- **Epic issue key** from the user (e.g. `SDET-40` — AI Adoption, `SDET-18` — Demo Shop learning). Validate with `jira_get_issue` (must be type Epic, project SDET)
- Enough context to name the ticket and list real framework files (scan repo or ask)

## Human approval required (non-negotiable)

**Every** Jira ticket MUST be approved by the user **before** it is created in Jira.

| Rule | Detail |
|------|--------|
| **No silent creates** | Never call `jira_create_issue` or `jira_batch_create_issues` on the first draft |
| **Preview first** | Present **summary**, **epic link**, **labels**, and **full description** (or a clear per-ticket preview for batches) |
| **Wait for explicit OK** | Proceed only after the user clearly approves (e.g. "approved", "create it", "LGTM", "go ahead") |
| **Edits reset approval** | If the user changes summary, epic, scope, or description after preview, show the updated draft and **get approval again** |
| **One approval per ticket** | In a batch, each ticket gets its own preview and its own approval (or one message listing each ticket with user approving all listed) |
| **No exceptions** | "Create tickets for X" is **not** approval — still show draft(s) and wait |

If the user has not approved, **stop** after the preview step.

## Creation rules (non-negotiable)

Every ticket description MUST include all sections below, in this order. Wording must be **clear** (what the ticket is about, who it is for, what “done” means).

| Section | Rule |
|--------|------|
| **High-level objective** | 2–4 sentences + one memorable one-liner in bold |
| **Why this matters** | Tie to framework, CI, or SDET career skill |
| **Concept in simple terms** | Short bullets; no jargon without definition |
| **Files to read** | Ordered list of **actual paths** under the framework repo involved in the work |
| **Step-by-step tasks** | **One action per step**; numbered; imperative verbs (Read, Run, Verify, Write, Open) |
| **Acceptance criteria** | Definition of done — each item is **observable** (checked off or demonstrable) |
| **Common mistakes to avoid** | 3–5 bullets |
| **Git & Pull Request workflow** | Required block — see **PR policy** |
| **Cursor prompt** | Copy-paste block in a fenced code block for the assignee |

### PR policy

| Situation | PR |
|-----------|-----|
| Any change to framework code, tests, workflows, `pom.xml`, Jenkins/CI config, or repo docs that reflects completed work | **Mandatory** — **one PR per ticket** |
| Read-only learning (review only, no repo changes) | **Optional** — say so explicitly; assignee may document in a Jira comment instead |

In the **Git & Pull Request workflow** section, always state **Required** or **Not required** and why.

### Summary line convention

Match SDET-37 style when the epic uses phases:

`[Phase N] <short title>` or `[<Epic theme>] <short title>`

Ask the user for phase/epic label if unknown.

### Labels

Add 1–3 labels: epic theme (e.g. `phase-5-ci`, `learning`), technology (`github-actions`, `jenkins`, `selenium`), plus `cursor-ready` when the Cursor block is complete.

## Workflow

```
Task progress:
- [ ] Step 1: Confirm epic key and fetch epic summary (Jira MCP)
- [ ] Step 2: Draft summary + scan framework for "Files to read"
- [ ] Step 3: Write all description sections (template below)
- [ ] Step 4: Decide PR required vs not; fill Git section + naming
- [ ] Step 5: Write Cursor prompt (aligned with steps + AC)
- [ ] Step 6: Show user preview (summary + epic + labels + full description)
- [ ] Step 7: STOP — obtain explicit user approval (see Human approval required)
- [ ] Step 8: Only after approval — jira_create_issue (project SDET, type Task, epic link)
- [ ] Step 9: Return browse URL and remind assignee of branch/PR pattern if applicable
```

## Jira MCP — create issue

**Only after Step 7 approval.**

```text
jira_create_issue
  project_key: SDET
  issue_type: Task
  summary: <title per conventions>
  description: <full markdown body from template>
  additional_fields: JSON with labels and epic link
```

**Epic link** (use one that works for your site; prefer what MCP documents):

```json
{
  "labels": ["learning", "cursor-ready"],
  "parent": "SDET-40"
}
```

If parent fails for Tasks, retry with:

```json
{ "epicKey": "SDET-40" }
```

Set **priority** to `Medium` unless the user specifies otherwise (SDET-37 used Medium).

## Description template

Use this skeleton; replace placeholders; keep `----` dividers like SDET-37.

```markdown
## High-level objective (keep this in mind)

<What the assignee will achieve.>

One line to remember: **"<single sentence mantra>"**

----
## Why this matters

<Connect to team, CI, framework maintainability, or interview narrative.>

----
## Concept in simple terms

1. <fact or flow step>
2. <fact or flow step>

----
## Files to read (in this order)

1. `path/from/repo/root` — <why read this file>
2. ...

----
## Step-by-step tasks

1. <One action only>
2. <One action only>
...

----
## Acceptance criteria

- <Observable done condition>
- ...

----
## Common mistakes to avoid

- <mistake>
- ...

----
## Git & Pull Request workflow

**PR:** Required | Not required — <one-line reason>

> **Prerequisite:** <optional linked ticket keys>

### G1 — Branch

\`\`\`bash
git checkout main && git pull origin main
git checkout -b <branch per naming convention>
\`\`\`

### G2 — Verify locally

\`\`\`bash
<exact commands from framework README or workflow>
\`\`\`

### G3 — Commit & PR

\`\`\`bash
git add <paths>
git commit -m "SDET-XXX: <imperative summary>"
git push -u origin <branch>
gh pr create --title "SDET-XXX: <title>" --body "$(cat <<'EOF'
## Summary
- ...

## Jira
https://etltester.atlassian.net/browse/SDET-XXX

## Test plan
- [ ] ...
EOF
)"
\`\`\`

### Git acceptance criteria

- <PR-specific done items, or "N/A — no PR">

----
## Cursor prompt (copy-paste when you need help)

\`\`\`
I'm working on <framework> (SDET-XXX).

Context: <one sentence from objective>

1. <question tied to step 1>
2. <question tied to files to read>
3. <how to verify acceptance criteria>

Constraints: follow acceptance criteria in the Jira ticket; one PR for SDET-XXX if code changes.
\`\`\`
```

If **PR not required**, replace G1–G3 with:

```markdown
No PR required for this ticket. Record learnings in a Jira comment with commands run and outcomes.
```

## Naming conventions (keep constant)

| Artifact | Pattern | Example (SDET-37) |
|----------|---------|-------------------|
| **Branch** | `learning/SDET-<num>-<kebab-slug>` | `learning/SDET-37-ci-review` |
| **Commit** | `SDET-<num>: <imperative lowercase tail>` | `SDET-37: document CI pipeline and local vs CI commands` |
| **PR title** | `SDET-<num>: <short outcome>` | `SDET-37: CI pipeline review and smoke test verification` |

Variants:

- `feature/SDET-<num>-<slug>` — production framework changes
- `fix/SDET-<num>-<slug>` — defect fixes

Always include the Jira key in branch slug or commit first line so PRs stay traceable (**one PR ↔ one ticket**).

## Framework file discovery

Before listing **Files to read**, search the framework repo for real paths:

- CI: `.github/workflows/ci.yml`, `Jenkinsfile`, `ci/jenkins/`
- Tests: `src/test/java/...`, `src/test/resources/suites/*.xml`
- Framework: `src/main/java/...`, `pom.xml`, `README.md`, `docs/*.md`

Do not invent paths. If the ticket topic is new, grep or list the repo first.

## Quality checklist (before create)

- [ ] Description states **what** the ticket is about without reading the summary only
- [ ] Every step is **one action**; no compound steps
- [ ] Acceptance criteria match steps and are verifiable
- [ ] PR section matches whether framework files change
- [ ] Cursor prompt mentions **SDET-XXX** and lists concrete questions
- [ ] Epic key confirmed and linked
- [ ] Pattern aligned with [SDET-37](https://etltester.atlassian.net/browse/SDET-37)
- [ ] **User explicitly approved this ticket** (required before Jira create)

## Additional resources

- Annotated breakdown of SDET-37: [examples.md](examples.md)
- Pull AC from existing tickets: skill `story-to-testcase` in `sdet_learning_demo` (read only; different purpose)

## Error handling

| Situation | Action |
|-----------|--------|
| User asks to create without reviewing draft | Still show preview; do not create until they approve |
| Epic link fails on create | Try `parent` then `epicKey`; ask user for correct epic relationship in their Jira config |
| Wrong project | Only **SDET** unless user overrides |
| User gives epic theme but no key | `jira_search`: `project = SDET AND issuetype = Epic` |