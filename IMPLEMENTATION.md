# Local implementation pilot — 2026-12-01

Local pilot implements draft transformation candidates, source-verified feedback links and authorized views. It does not approve budgets or launch projects. NextVoice validates each source link using the same scoped user identity; only necessary source IDs/revisions are returned. Creation and linking are retry-safe.

Java 21 / Spring Boot uses the same pinned build/security foundation as NextVoice. Core license text and framework specification remain unchanged. NextID issuer, audience and institution are mandatory. API paths are `/api/nextproject/`; health is `/actuator/health`. Private credentials and generated runtime files stay outside Git.

Institution deployment from NextConfig:
```sh
bash harran.edu.tr/NextProject/run.sh up -d --build
```
Independent product build is `docker build -t hcc/nextproject:local .`; `bash run.sh up -d --build` uses compose.yaml with explicit private database/issuer/institution/network variables. API ports are loopback-bound and NextLife provides the common menu at `/nextproject`. Do not remove volumes during upgrades. See NextRoadmap NextVoice/LIFECYCLE-IMPLEMENTATION.md for final source/test evidence.

### Analysis source card

`GET /api/nextproject/projects/{projectId}/analysis-sources/{feedbackId}` reads one stored link. It checks the project view permission and institution, then rechecks NextVoice with the viewer's token. It never fetches an arbitrary unlinked record. `VERIFIED` means the current source version equals the linked version. `CHANGED` returns both versions for review without changing the saved link. `RESTRICTED` and `UNAVAILABLE` return no source ID, version or rationale. Responses are not cacheable. The card neither copies feedback content nor changes existing project or factory-export contracts. Clients must not substitute unverified reference metadata from those older contracts for this card.
