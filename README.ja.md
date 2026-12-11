[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextProject — 組織変革とプロジェクト実施

![利用しやすい公共空間の模型のそばで、人々がプロジェクトの節目を一緒に計画しています。](assets/module-cover.jpg)

[ワークフローとアルゴリズム（英語）](docs/WORKFLOW.md)

> この非公開リポジトリは Framework 仕様を基に作成されています。実装、リリース、運用準備は個別に審査が必要です。Framework の元資料と履歴は保持されています。
>
> [原仕様](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.md) · [計画と分析](https://github.com/human-centered-computing/nextroadmap/tree/main/NextProject)

> **ローカライズ標準:** 英語が正本・既定・フォールバックです。言語選択から 8 種類の文書を開けます。 [HCC ポリシー](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design)

**目的：** 検証された構造的なニーズと関係者からのフィードバックを、説明責任を伴う組織変革プロジェクトへつなげる NextLife の提案アプリです。受付や日常的なタスクの待ち行列ではなく、**プロジェクトのライフサイクル**を担います。

## リポジトリとモジュールの依存関係

- **独立した製品リポジトリ:** [NextProject](https://github.com/human-centered-computing/nextproject)
- [Framework リポジトリ一覧](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md)

**関連するモジュールとリポジトリ（設計上の参照で、実行時の統合を示すものではありません）：**

- [NextVoice](https://github.com/human-centered-computing/nextvoice) · [Framework 仕様](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.md)
- [NextTask](https://github.com/human-centered-computing/nexttask) · [Framework 仕様](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md)
- [NextApproval](https://github.com/human-centered-computing/nextapproval) · [Framework 仕様](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextApproval/README.md)
- [NextResult](https://github.com/human-centered-computing/nextresult) · [Framework 仕様](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.md)

## フィードバックごとの三つの影響

各フィードバックは**三つの評価経路**を持ちます。経路ごとに状態、証拠、理由、担当者、権限を持つ申請者が確認できる結果を記録します。

| 影響 | 対応 | 主担当 | 規則 |
| --- | --- | --- | --- |
| **1. 返答／情報提供** | 受領を確認し、判明事項と今後の対応を説明して最終結果を伝えます。 | 受付／担当部門 | 必ず評価し、意味のある返答と追跡を行います。 |
| **2. 組織内タスク** | 既存の権限と資源で対応できる場合、担当者と期限付きのタスクを作ります。 | [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) | 必要時に作成し、不要なら理由を記録します。 |
| **3. 変革プロジェクト** | 構造的・反復的な原因やプロセス、方針、技術、組織の変更が必要な場合、評価し承認を得て開始します。 | **NextProject** | 妥当かつ承認済みの場合に作成し、それ以外は理由を記録します。 |

**三つとは必須の評価数であり、三件の処置を自動で作ることではありません。** 単純な情報要求から架空のタスクやプロジェクトを作りません。反復する問題には短期の緩和タスクと長期のプロジェクトを併用できます。一つのプロジェクトに複数の関連フィードバックを集約しても、出所と個別の返答は保持します。

### 例

フィードバック：*「雨のたびに建物が浸水します。」*

1. **返答：** 受領を確認し、判明した状況、担当部署、次回の確認、状態を伝えます。
2. **タスク：** 現地調査、排水口の清掃、仮設対策を期限付きで割り当て、実施内容を報告します。
3. **プロジェクト：** 基盤設備が原因なら、恒久的な排水改修の範囲、予算、責任者、工程、リスク、測定可能な結果をまとめて承認を求めます。

## ワークフローとシステム境界

```text
フィードバック（将来の NextVoice、NextForm、その他承認済みの窓口）
   ├── 返答／情報 → 連絡と追跡の記録
   ├── タスク評価 → NextTask → 実施と結果
   └── プロジェクト評価 → NextProject → 承認 → 実施 → 影響評価
         ↘ 三経路とも元のフィードバックに結果を返す
```

- **NextVoice（文書化された提案）：** [NextVoice](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.md) は個人からのフィードバックと**個人単位の人間中心の測定**を文書化しています。運用中の受付、測定、NextProject 連携はありません。集団の調査と承認済み投票は [NextVote](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.md) を参照してください。
- **NextTask：** 小規模で実行可能なタスクと期限を管理します。NextProject からタスクは作れますが、タスクの責任とプロジェクトのガバナンスは別です。
- **NextProject：** プロジェクトの受付、優先度、実現性、後援、予算前提、承認、実施、リスク、変更管理と実施後の測定を担います。
- **NextApproval / NextFlow：** 承認、利益相反確認、振り分け、ワークフローの連携案で、ここでは未接続です。
- **NextLog / NextReport / NextContribution：** 監査記録、結果報告、証拠に基づく貢献認定の提案です。プライバシー対策と帰属の審査を保持します。
- **NextAgora：** [研究用プロジェクト領域](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.md) は草案や探索的提案を扱い、**稼働中の案件台帳ではありません**。成熟した提案は、履歴をコピーせず NextProject から参照できます。

## フィードバックと影響の最小記録

- **フィードバック：** 安定 ID、提出経路、同意／公開範囲、分類、影響を受ける人と組織、緊急度、提出日、担当部門。
- **返答：** 状態、担当者、受領確認、根拠付き返答、通知時刻、市民向け追跡。
- **タスク：** 評価状況、起票または見送りの理由、タスク ID、担当者、期限、完了証拠。
- **プロジェクト：** 評価状況、構造的根因、承認・却下理由、案件 ID、後援者、資金・承認状況、工程、人への測定可能な結果。
- **説明責任：** 各決定、改訂、異議申立ての監査記録。根拠へのリンク、データ最小化、アクセス制御、人間による監督。

三つとも当初は**評価待ち**です。文書化された決定でのみ閉じ、タスクとプロジェクトでは「不要」も有効な結論です。タスク完了だけでは元の問題の解決や構造的改善を証明しません。

## 提案する NextProject のライフサイクル

1. **候補：** 一件以上の元の記録と結び付け、反復・構造的問題を明記します。
2. **評価：** 影響を受ける集団、根因、代替策、実現性、リスク、人権とアクセシビリティへの影響を特定します。
3. **承認・計画：** 説明責任を負う担当者を定め、組織の権限に従って範囲、資源、工程、成功指標を承認します。
4. **実施：** NextTask でマイルストーンと関連タスクを調整し、判断と変更を文書化します。
5. **影響評価：** 当事者と実際の改善を確認し、意図しなかった影響も記録します。
6. **終了または反復：** 元のすべてのフィードバックに報告し、必要なら再開または見直します。

### 初期の測定指標

返答の質と速度、タスク・プロジェクトの評価が文書化された割合、タスク完了と確認済み結果、再発状況、当事者が報告した結果、実施後評価を伴う完了プロジェクト。**活動量を人への利益と同一視しません。**

## 終了前の人間中心の成果レビュー

プロジェクトの納品、内部タスクの完了、予定順守は**アウトプットであり、人への利益の証明ではありません**。開始時の基準、当事者の実体験、アクセシビリティと権利、意図しない害、再発、是正や継続観測の必要性を考慮します。独立した[人間中心の影響評価の議論](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.md)と[評価テンプレート](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/ASSESSMENT_TEMPLATE.md)を使用します。設計要件であり、実装済みの自動制御ではありません。

**NextResult 連携（提案）：** [NextResult](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.md) は実際の成果を権利に配慮して独立に検証する枠組みです。NextProject は実施、範囲、工程、承認済み終了を担い、NextResult は根拠、当事者の体験、有害な影響、追跡を記録します。完了は人への利益の検証とは異なります。連携は未実装です。

## 文書と状態

この README は `NextProject/` の正式な解説です。新しいサブフォルダーには説明用 README と親からのリンクが必要です。英語が正本で、翻訳は上の切替から利用できます。

**設計の状態：** 提案された設計と文書であり、運用中のサービス、データベース、API、認可ルール、NextVoice 連携、フィードバックからの自動起票を保証しません。下記のローカル試験も参照してください。

[NextLife 概要](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md) · [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) · [NextAgora プロジェクト](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.md)

## ソフトウェアプロジェクトとの連携

NextDeveloper の初期段階では GitHub Projects と Issues に開発記録を保持しますが、NextProject の組織変革の全工程を置き換えません。要件、マイルストーン、受け入れ基準、影響証拠には安定した ID とリンクを利用し、独立開発の NextProject 統合時も GitHub の共同作業履歴を保持します。

## 2026-12-01 のローカル試験

変革候補の草案、発生元で確認されたフィードバック参照、認可済みの閲覧を実装しています。予算承認やプロジェクト開始は行いません。NextVoice は同じ権限範囲の利用者識別子で各参照を確認し、必要なソース ID／版のみ返します。作成と関連付けは安全に再試行できます。[実装の境界と Docker コマンド](IMPLEMENTATION.md)を参照してください。以前の計画は歴史的記録で、本番に向けた独立したレビューは未完了です。

### NextDeveloper ファクトリーのエクスポート

認可済みの `GET /api/nextproject/projects/{id}/factory-export` は版管理された安定したスナップショット（`schemaVersion`、`institutionId`、`sourceVersion`、`sourceDigest`、`project`）を返します。NextDeveloper はブラウザーで編集可能なフィールドではなくサーバー側のエクスポートを使います。内容が変わるとダイジェストも変わり、古い状態で承認しないよう再インポートが必要です。案件詳細と同じ組織・閲覧ロールのチェックを実施し、関連するフィードバックは参照のみに絞ります。

手動作成で `feedbackId` を省略できますが、理由と従来の必須項目は必要です。ID を指定した場合はアクセス権と組織の一致を検証します。手動作成で架空の NextVoice リンクを追加しません。既存の画面でのフィードバック選択は変わりません。

手動作成、安定したエクスポート、組織をまたぐアクセスの拒否の API テスト、および NextDeveloper の隔離された PostgreSQL による受付から検証済みコードまでの受け入れテストで確認しました。
