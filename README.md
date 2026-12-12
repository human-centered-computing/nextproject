[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextProject — Institutional Transformation and Project Delivery

![A group plans milestones together beside a model of an accessible public space.](assets/module-cover.jpg)

[Workflow and algorithm](docs/WORKFLOW.md)

> This private repository is initialized from the Framework specification. Implementation, release and operational readiness require separate review. The original Framework material and history are preserved.
>
> [Source specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.md) · [Planning and analysis](https://github.com/human-centered-computing/nextroadmap/tree/main/NextProject)

> **Localization standard:** English is the canonical, default and fallback language; German, Turkish and Arabic are required selectable translations. Existing additional languages may be retained. See [HCC policy](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design).

**Purpose:** NextProject is the proposed NextLife application for turning validated, structural needs and stakeholder feedback into accountable institutional transformation projects. It owns the **project lifecycle**, not the intake or routine task queues.

## Repository and module dependencies

- **Independent product repository:** [NextProject](https://github.com/human-centered-computing/nextproject)
- [Framework repository catalog](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md)

**Related modules and repositories (design references; not proof of runtime integration):**

- [NextVoice](https://github.com/human-centered-computing/nextvoice) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.md)
- [NextTask](https://github.com/human-centered-computing/nexttask) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md)
- [NextApproval](https://github.com/human-centered-computing/nextapproval) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextApproval/README.md)
- [NextResult](https://github.com/human-centered-computing/nextresult) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.md)

## Three impacts of every feedback

Every feedback record must expose **three evaluated impact tracks**. Each track has its own status, evidence, rationale, assigned responsibility, and an outcome visible to the authorized requester:

| Impact | Action | Primary responsibility | Rule |
| --- | --- | --- | --- |
| **1. Response / information** | Acknowledge the feedback, explain what is known and what will happen; communicate the eventual result. | Feedback intake / responsible unit | Always assessed, with a meaningful response and follow-up. |
| **2. Institutional task** | Where the issue is solvable through existing authority and resources, create one or more assigned, time-bound tasks. | [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) | Create when warranted; otherwise record why no task is needed. |
| **3. Transformation project** | Where the cause is structural, recurring or requires process, policy, technology or organizational change, evaluate and launch a project subject to authorization. | **NextProject** | Create when warranted and approved; otherwise record why no project is needed. |

**Three impacts are three required assessments, not three automatically created actions.** A simple information request must not generate artificial tasks or projects. A recurring issue may generate both tasks for immediate mitigation **and** a longer-term transformation project. A single project can consolidate multiple related feedback records, without merging away their sources and individual responses.

### Example

Feedback: *"Our building floods repeatedly during rain."*

1. **Response:** Confirm receipt, explain known conditions, responsible unit, next review and status.
2. **Task:** Assign site inspection, drain cleaning or temporary protection with due dates; report what was actually done.
3. **Project:** If the underlying cause is inadequate infrastructure, prepare and seek approval for a permanent drainage redesign with scope, budget, owner, milestones, risk and measurable results.

## Workflow and system boundaries

```text
Feedback (future NextVoice intake, NextForm or other authorized channel)
   ├── Response / information → recorded communication and follow-up
   ├── Task assessment → NextTask → execution and outcome
   └── Project assessment → NextProject → approval → delivery → impact evaluation
                ↘ all three tracks report back to the original feedback
```

- **NextVoice (documented proposal):** [NextVoice](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.md) now has a documentation folder for individual feedback **and person-level human-centered measurement**. No operational intake, measurement or NextProject integration is deployed. For collective surveys and authorized voting, see [NextVote](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.md).
- **NextTask:** Owns small, actionable assignments and deadlines. A NextProject project can create tasks in NextTask, but task ownership and project governance remain distinct.
- **NextProject:** Owns project intake, prioritization, feasibility, sponsorship, budget assumptions, approvals, implementation, risk, change control and post-implementation measurement.
- **NextApproval / NextFlow:** Proposed integrations for authorization, conflict-of-interest checks, routing and workflow; not wired in this repository.
- **NextLog / NextReport / NextContribution:** Proposed audit trail, outcome reporting and evidenced contribution recognition. Keep privacy controls and attribution review.
- **NextAgora:** The research-oriented [projects workspace](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.md) holds drafts and exploratory proposals, **not** the live operational project register. A mature research proposal may be referenced by a NextProject project without copying its history.

## Minimum feedback-to-impact record

- **Feedback:** Stable identifier, submission channel, consent/visibility, category, affected people and organizations, urgency, submission date, assigned unit.
- **Response impact:** Status, responder, acknowledgment, reasoned response, notification timestamps, citizen follow-up.
- **Task impact:** Assessment status, reason for creating or declining tasks, linked task IDs, owner, due date, completion evidence.
- **Project impact:** Assessment status, structural root cause, reason for approval/rejection, linked project IDs, sponsor, funding/approval status, milestones and measurable human outcomes.
- **Accountability:** Audit trail for each decision, revisions and appeals; links to supporting evidence, data minimization, access control and human oversight.

For all three assessments, initial status is **pending evaluation**. Each is closed only by a documented decision; “not needed” is a valid result for task or project assessment. Completing a task does not, by itself, settle the original feedback or demonstrate structural improvement.

## Proposed NextProject lifecycle

1. **Candidate:** Connect one or more original feedback records; describe the recurring/structural problem.
2. **Assessment:** Identify affected groups, root causes, alternatives, feasibility, risks, human rights and accessibility implications.
3. **Approval and planning:** Designate an accountable owner; approve scope, resources, milestones and success indicators, subject to institutional authority.
4. **Delivery:** Coordinate milestones and project-generated tasks through NextTask; document decisions and changes.
5. **Impact assessment:** Verify with affected people whether the underlying issue improved, and record unintended effects.
6. **Closure or iteration:** Report results back to every originating feedback record; reopen or revise if needed.

### First measurable indicators

Response quality and timeliness; share of feedback with documented task/project assessments; task completion and verified results; recurrence of the original problem; affected people's reported outcomes; projects delivered with post-implementation evaluation. **Do not equate activity volume with human benefit.**

## Human-centered outcome review before closure

Project delivery, completion of internal tasks, and compliance with a timetable are **outputs, not proof of benefit to people**. Every proposed project-closure review should consider the baseline, actual outcomes experienced by affected people, accessibility and rights safeguards, unintended harms, recurrence of the original problem, and whether corrective action or continued observation is necessary. Use the independent [Human-Centered Impact Assessment discussion](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.md) and its [evaluation template](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/ASSESSMENT_TEMPLATE.md). This is a documented design requirement, not an implemented automated gate.

**NextResult integration (proposed):** [NextResult](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.md) will organize independent, rights-aware verification of actual outcomes from NextProject initiatives. NextProject remains responsible for delivery, scope, milestones and authorized closure; NextResult records evidence, affected people's experiences, adverse impacts and follow-up. A completed project is not itself verified human benefit. No integration is implemented.

## Documentation and status

This README is the authoritative explanation of the `NextProject/` folder. All future subfolders need their own descriptive README and a link from their parent. English is the canonical documentation language; German, Turkish and Arabic versions accompany it.

**Status: proposed architecture and documentation only.** No NextProject service, database, API, authorization rule, NextVoice integration, or automatic feedback-to-task/project creation is implemented in this repository.

[NextLife overview](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md) · [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) · [NextAgora projects](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.md)

## Software project integration

For the initial NextDeveloper phase, GitHub Projects and Issues provide the software-project work records. This does not replace NextProject's broader institutional transformation lifecycle. Use stable IDs and links for requirements, milestones, acceptance criteria and impact evidence; integrate the independently developed NextProject service later without losing GitHub collaboration history.

## 2026-12-01 local pilot

Local pilot implements draft transformation candidates, source-verified feedback links and authorized views. It does not approve budgets or launch projects. NextVoice validates each source link using the same scoped user identity; only necessary source IDs/revisions are returned. Creation and linking are retry-safe. See [implementation boundary and Docker commands](IMPLEMENTATION.md). Earlier framework planning remains historical; independent production review is pending.

### NextDeveloper factory export

An authorized `GET /api/nextproject/projects/{id}/factory-export` returns a stable, versioned source snapshot (schemaVersion, institutionId, sourceVersion, sourceDigest, project). NextDeveloper must use its server-side export rather than editable browser project fields. The digest changes when exported project content changes; clients must re-import before approving stale work. The export enforces the same institution and view-role checks as project detail and minimizes linked feedback to references.

Project creation now permits omitting `feedbackId` for a manual project; a reason and the existing required project fields remain mandatory. Supplied feedback IDs still require verified access and matching institution. Manual creation does not invent a NextVoice link. The existing frontend's feedback selection flow remains unchanged.

Validated with backend API tests for manual creation, stable export, and cross-institution denial, and with NextDeveloper's isolated PostgreSQL intake-to-tested-code acceptance harness.

## How a project draft is created

```mermaid
flowchart TD
    A["Receive a draft and a request key"] --> B["Check create and view permissions"]
    B --> C{"Request key already used?"}
    C -->|Yes| D["Return the original draft if inputs match"]
    C -->|No| E{"NextVoice feedback supplied?"}
    E -->|Yes| F["Verify the feedback and its version at the source"]
    E -->|No| G["Save the draft in a transaction"]
    F --> G
    G --> H["Return the draft and any feedback link"]
```

[Implementation](backend/src/main/java/org/hcc/nextproject/ProjectApi.java) · [Tests](backend/src/test/java/org/hcc/nextproject/ApiTests.java)

The diagram describes the current implementation, not deployment or browser acceptance.
