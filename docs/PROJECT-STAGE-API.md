# Project stage API

A project has exactly one saved stage. The phase list (in presentation order) is:

| ID | Türkçe | English |
| --- | --- | --- |
| `REQUEST` | Talep | Request |
| `ANALYSIS` | Analiz | Analysis |
| `DESIGN` | Tasarım | Design |
| `DEVELOPMENT` | Geliştirme | Development |
| `TEST` | Test | Test |
| `HUMAN_REVIEW` | İnsan İncelemesi | Human Review |
| `RELEASE` | Yayın | Release |

New projects and pre-existing rows with no stage are initialized to `REQUEST`,
`stageVersion: 0`. The field is additive on existing project list, detail,
creation/replay and feedback-linked responses. The separate factory export
schema and source digest do not include the stage.

## Explicit save

`PUT /api/nextproject/projects/{projectId}/stage`

Authenticated token with both `nextproject.view` and `nextproject.update` and
the current institution scope is required. The canonical list/detail endpoint
is the source of the expected stage version.

Request:
```json
{
  "stage": "ANALYSIS",
  "expectedVersion": 0
}
```

Successful response, HTTP 200:
```json
{
  "projectId": "3bde786a-67fd-400e-821c-056c61c162a1",
  "stage": "ANALYSIS",
  "stageVersion": 1
}
```

- This is a stage label, not authorization to execute work. An explicit save may
  go backward or forward. Selecting a preview tab alone must not issue a PUT.
  No stage change triggers approvals, sends notifications, starts work,
  publishes or deploys anything; the underlying candidate status remains `DRAFT`.
- Each actual change atomically increments the version and records project,
  institution, actor subject, previous/new stage, timestamp and version in the
  stage audit table. A successful save of the same stage with matching version
  is a no-op and records no new audit event.
- Invalid stage or missing/negative version: 400. Unauthenticated: 401.
  Wrong role or institution claim: 403. Missing project or project outside the
  authenticated institution: 404. Stale expected version: 409 with
  `detail: "project_stage_version_conflict"`; reload rather than overwrite.

No stage audit endpoint or deployment action is introduced.
