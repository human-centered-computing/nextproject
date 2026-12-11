# NextProject · From candidate to reviewed closure

[English](WORKFLOW.md) · [Türkçe](WORKFLOW.tr.md) · [Module page](../README.md)

Local pilot: draft candidates, scoped source links and versioned export. Budget approval, project launch, and cross-module impact integration are not established by this pilot.

![Workflow and stop condition](../assets/workflow.en.svg)

## Algorithm

1. **Assess the structural need.** Link authorized feedback and record separate response, task and project assessments. A simple request need not create a project.
2. **Bind the project source snapshot.** Use the server-side versioned export and retain its digest; editable browser fields are not a source of truth.
3. **Review and authorize the scope.** Have the responsible human review alternatives, resources, rights, risks and human outcome indicators. Draft work is not a budget or launch decision.
4. **Track delivery and scope changes.** Record milestones, work references and changes against their reviewed versions. Re-evaluate scope changes before acting.
5. **Evaluate impact before closure.** Compare the baseline with outcomes from affected people, report uncertainty and harms, and decide closure or iteration under authority.

## Stop conditions

A changed export digest makes an approval for that revision inapplicable. An implemented task alone must not close the feedback or establish benefit.

## Proposed acceptance checks

- Three assessments do not automatically create three actions.
- Changing the exported project invalidates the previous reviewed factory input.
- A closure note distinguishes delivered work from outcomes supported by evidence.

This documentation change is not evidence of a new runtime test or deployment.

## Sources and scope

- Reviewed `main` commit: `b1b4e646da524af61b1a42469110b974e143cd8c`.
- [IMPLEMENTATION.md](../IMPLEMENTATION.md)
