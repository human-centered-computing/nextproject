# NextProject → institution-owned software delivery

Selecting a development path records an intention, not permission to create a repository,
run code, spend money, enable a provider, or publish. The project remains a draft and the
private project record remains the source of truth.

## Selecting the module

A project keeps its title, need/problem, baseline, expected human benefit, rationale, and
optional protected feedback reference. Add the following optional property when the
institution wants to develop a module through NextDeveloper:

```json
{"development":{"path":"NEXTDEVELOPER","moduleName":"NextExample"}}
```

The draft UI should check the authorized `GET /api/nextproject/capabilities` route before offering this form. An older server cannot announce `developmentDraftVersion: 1`.

The module name is a stable `Next...` identifier, not a URL, workspace location or repository
permission. Older callers can omit the property: old exports and retries keep their original
shape and hash. In new drafts, the factory export includes the selection in its versioned
digest. Binding NextDeveloper intake to that selection and exposing it in the portal is
follow-up work, not an implicit authorization.

## Intended stage boundaries

| Stage | Owner and output |
|---|---|
| Define | NextProject records the owner, module name, need, baseline, expected benefit and scoped project information. |
| Analyze and approve | NextDeveloper starts analysis and links its evidence to NextRoadmap. NextHumanAI supports the human roles defined by the institution. The authorized human chooses scope, resources and what may proceed. |
| Develop and verify | NextCode owns source branches, reviewed revisions and test evidence. NextDeveloper coordinates analysis, architecture, development, test, independent review and remediation without granting approval authority to AI. |
| Maintain and publish | The authorized institution owner decides what can be publicly released on the institution's GitHub, after independent review. Maintainership, license, reproducible setup, tests and rollback/version notes travel with the approved module. The act of publishing is a separately authorized step. |
| Attribute | NextContribution runs in each institution deploying NextLife. It records human and AI contributions, supporting evidence, attribution reviews and corrections across every stage; views and exports respect the institution's approved roles and visibility rules. A public module does not make private contribution records public. Sharing between institutions requires a separate explicit scope and approved information. |

This change implements the draft selection contract only. It does not enable any downstream
stage, publication, repository action, or publication of contributions.
