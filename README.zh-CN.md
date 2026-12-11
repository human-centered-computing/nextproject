[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextProject — 机构转型与项目交付

![一组人在无障碍公共空间模型旁共同规划项目里程碑。](assets/module-cover.jpg)

[工作流程与算法（英文）](docs/WORKFLOW.md)

> 本私有仓库以 Framework 规范为基础。实现、发布和运行就绪情况需要分别审查。Framework 的原始材料和历史记录均予保留。
>
> [原始规范](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.md) · [规划与分析](https://github.com/human-centered-computing/nextroadmap/tree/main/NextProject)

> **本地化标准:** 英文是权威版本、默认语言和回退语言。语言选择器提供八种文档版本。 [HCC 政策](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design)

**用途：** NextLife 拟议的应用，将已核实的结构性需求和利益相关方反馈转化为可问责的机构转型项目。它负责**项目生命周期**，不负责反馈接收或常规任务队列。

## 仓库与模块依赖

- **独立产品仓库:** [NextProject](https://github.com/human-centered-computing/nextproject)
- [Framework 仓库目录](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md)

**相关模块与仓库（仅供设计参考，不代表已完成运行时集成）：**

- [NextVoice](https://github.com/human-centered-computing/nextvoice) · [Framework 规范](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.md)
- [NextTask](https://github.com/human-centered-computing/nexttask) · [Framework 规范](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md)
- [NextApproval](https://github.com/human-centered-computing/nextapproval) · [Framework 规范](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextApproval/README.md)
- [NextResult](https://github.com/human-centered-computing/nextresult) · [Framework 规范](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.md)

## 每项反馈的三种影响

每条反馈都必须显示**三项影响评估**。各项都有自己的状态、证据、理由、指定负责人及获授权的请求者可见的结果。

| 影响 | 操作 | 主要责任方 | 规则 |
| --- | --- | --- | --- |
| **1. 答复／信息** | 确认收到反馈，说明已知情况、后续行动并告知最终结果。 | 反馈接收方／责任单位 | 一律评估，提供有意义的回复与跟进。 |
| **2. 机构任务** | 如现有职权和资源足以解决问题，则创建一个或多个明确负责人和期限的任务。 | [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) | 有必要则创建，否则记录无需任务的理由。 |
| **3. 转型项目** | 如根因具有结构性、反复出现，或涉及流程、政策、技术或组织变革，评估项目并在获批后启动。 | **NextProject** | 有必要且获批才创建，否则记录理由。 |

**三种影响指三项必做的评估，并非自动创建三项行动。** 单纯的信息询问不能产生虚假的任务或项目。反复的问题可同时要求即时缓解任务和长期转型项目。多个相关反馈可以归于同一项目，但保留各自的来源和回复。

### 示例

反馈：*“下雨时，我们的大楼经常进水。”*

1. **答复：** 确认收到，说明已知情况、责任单位、下一次检查和当前状态。
2. **任务：** 限时安排现场检查、疏通排水设施或临时防护，报告实际执行内容。
3. **项目：** 若根因是基础设施不足，制定永久的排水改造方案，就范围、预算、负责人、里程碑、风险和可测量结果争取批准。

## 工作流与系统边界

```text
反馈（未来由 NextVoice、NextForm 或其他授权渠道接收）
   ├── 答复／信息 → 记录沟通与跟进
   ├── 任务评估 → NextTask → 执行与结果
   └── 项目评估 → NextProject → 批准 → 交付 → 影响评估
              ↘ 三条路径都向原始反馈报告结果
```

- **NextVoice（已记录的提案）：** [NextVoice](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.md) 的文档涵盖个人反馈及**以个人为单位、以人为本的衡量**。反馈接收、衡量和 NextProject 集成尚未部署。集体调查和获授权的投票见 [NextVote](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.md)。
- **NextTask：** 负责小型可执行任务及其截止期限。NextProject 可创建 NextTask 任务，但任务归属与项目治理不同。
- **NextProject：** 负责项目接收、优先级、可行性、发起方、预算假设、审批、实施、风险、变更控制和实施后衡量。
- **NextApproval / NextFlow：** 拟用于授权、利益冲突检查、路由和工作流，本仓库尚未接通。
- **NextLog / NextReport / NextContribution：** 拟用于审计记录、结果报告及有证据的贡献认可。保留隐私控制和归属审查。
- **NextAgora：** [项目研究工作区](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.md) 保存草案和探索性建议，**不是**实时运营项目登记簿。NextProject 可引用成熟的研究提案，不复制其历史。

## 从反馈到影响的最小记录

- **反馈：** 稳定 ID、提交渠道、同意／可见性、分类、受影响人员和组织、紧急程度、提交日期及指定单位。
- **答复：** 状态、回复人、接收确认、说明理由的答复、通知时间和公民跟进记录。
- **任务：** 评估状态、创建或不创建的理由、关联任务 ID、负责人、期限和完成证据。
- **项目：** 评估状态、结构性根因、批准或拒绝理由、关联项目 ID、发起人、资金与审批状态、里程碑和可测量的人本结果。
- **问责：** 记录决策、修订和申诉；链接支持证据，落实数据最小化、访问控制及人工监督。

三项都从**待评估**开始，只能凭已记录的决定关闭。任务及项目可判定为“不需要”。完成任务本身既不解决原始反馈，也不证明结构性改善。

## 拟议的 NextProject 生命周期

1. **候选：** 关联一条或多条原始反馈，说明反复或结构性问题。
2. **评估：** 明确受影响群体、根因、替代方案、可行性、风险、人权和无障碍影响。
3. **批准和规划：** 指定问责负责人；在机构权限内审批范围、资源、里程碑和成功指标。
4. **交付：** 通过 NextTask 协调里程碑和项目衍生任务，记录决定和变更。
5. **影响评估：** 与受影响者确认问题是否改善，并记录意外影响。
6. **关闭或迭代：** 将结果反馈至每条原始记录；必要时重新打开或修订。

### 首批可测量指标

答复质量和及时性、已记录任务／项目评估的反馈占比、任务完成和经核实的结果、原问题复发情况、受影响者报告的结果以及经过实施后评估的已交付项目。**不能将活动数量等同于人本收益。**

## 关闭前的人本结果审查

项目交付、内部任务完成及遵守进度是**产出，不是让人受益的证据**。关闭审查应考虑基线、受影响者实际经历、无障碍和权利保障、意外伤害、复发，以及是否需要补救或继续观察。参见独立的[人本影响评估讨论](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.md)及[评估模板](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/ASSESSMENT_TEMPLATE.md)。这是文档化的设计要求，不是已实现的自动门控。

**与 NextResult 集成（拟议）：** [NextResult](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.md) 将组织独立、权利敏感的实际成果核验。NextProject 仍负责交付、范围、里程碑和授权关闭；NextResult 记录证据、当事人经历、不利影响和跟进行动。项目完成不等于证实人本收益。尚未实现集成。

## 文档和状态

本 README 是 `NextProject/` 的权威说明。将来每个子目录都需要自己的说明及父目录链接。英文是文档正本，其他版本可从顶部选择。

**设计状态：** 仅为拟议的架构和文档，不能证明生产运行的 NextProject 服务、数据库、API、授权规则、NextVoice 集成或自动创建反馈任务／项目。另见后面的本地试点。

[NextLife 概览](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md) · [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) · [NextAgora 项目](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.md)

## 软件项目集成

在 NextDeveloper 初期，GitHub Projects 与 Issues 保存软件工作记录，但不替代机构转型生命周期。需求、里程碑、验收标准和影响证据都要使用稳定 ID 和链接。以后接入独立开发的 NextProject 服务时要保留 GitHub 协作历史。

## 2026-12-01 本地试点

本地试点实现转型候选草案、经源端核验的反馈链接和获授权视图，不批准预算或启动项目。NextVoice 以同一限定范围的用户身份核验每项来源链接，只返回所需的来源 ID／修订版本。创建和关联支持安全重试。参见[实现边界和 Docker 命令](IMPLEMENTATION.md)。先前规划是历史记录；独立的生产审查仍待进行。

### NextDeveloper 工厂导出

获授权的 `GET /api/nextproject/projects/{id}/factory-export` 返回稳定、有版本的源快照（`schemaVersion`、`institutionId`、`sourceVersion`、`sourceDigest`、`project`）。NextDeveloper 必须使用服务器导出，不得使用浏览器中的可编辑项目字段。导出内容变更会更新摘要；客户端在批准前需重新导入，避免使用过时数据。导出执行与项目详情相同的机构和查看角色检查，仅以引用表示所链接反馈。

手动创建项目可省略 `feedbackId`；说明理由及原有必填字段仍是强制的。提供的反馈 ID 仍须验证访问权且机构匹配。手动创建不会虚构 NextVoice 链接，前端现有反馈选择流程不变。

已通过后端 API 的手动创建、稳定导出和跨机构拒绝测试，以及 NextDeveloper 隔离 PostgreSQL 的从接收到可测试代码的验收测试。
