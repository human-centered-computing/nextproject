[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextProject — Institutionelle Transformation und Projektsteuerung

![Eine Gruppe plant gemeinsam Meilensteine neben einem Modell eines barrierefreien öffentlichen Raums.](assets/module-cover.jpg)

[Ablauf und Algorithmus (Englisch)](docs/WORKFLOW.md)

> Dieses private Repository wurde anhand der Framework-Spezifikation eingerichtet. Implementierung, Veröffentlichung und Betriebsreife erfordern eine gesonderte Prüfung. Originalmaterial und Historie bleiben im Framework erhalten.
>
> [Quellspezifikation](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.de.md) · [Planung und Analyse](https://github.com/human-centered-computing/nextroadmap/tree/main/NextProject)

> **Lokalisierungsstandard:** Englisch ist die maßgebliche Standard- und Ausweichsprache; Deutsch, Türkisch und Arabisch sind obligatorische auswählbare Übersetzungen. Bestehende zusätzliche Sprachen können beibehalten werden. Siehe [HCC-Richtlinie](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design).

**Zweck:** NextProject ist ein geplantes NextLife-Modul, das begründete strukturelle Bedürfnisse und Rückmeldungen in verantwortungsvoll gesteuerte **institutionelle Transformationsprojekte** überführt und deren Wirkung bewertet. Es verwaltet den **Projektlebenszyklus**, nicht die Sammlung von Rückmeldungen oder gewöhnliche Aufgabenlisten.

## Repository und Modulabhängigkeiten

- **Eigenständiges Produkt-Repository:** [NextProject](https://github.com/human-centered-computing/nextproject)
- [Framework-Repository-Katalog](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.de.md)

**Verbundene Module und Repositories (Entwurfsreferenzen, kein Nachweis laufender Integrationen):**

- [NextVoice](https://github.com/human-centered-computing/nextvoice) · [Framework-Spezifikation](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.de.md)
- [NextTask](https://github.com/human-centered-computing/nexttask) · [Framework-Spezifikation](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.de.md)
- [NextApproval](https://github.com/human-centered-computing/nextapproval) · [Framework-Spezifikation](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextApproval/README.de.md)
- [NextResult](https://github.com/human-centered-computing/nextresult) · [Framework-Spezifikation](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.de.md)

## Drei Wirkungsdimensionen jeder Rückmeldung

**Jede Rückmeldung wird in drei getrennten Wirkungsdimensionen beurteilt.** Die Entscheidung und ihre Begründung werden jeweils dokumentiert.

| Dimension | Maßnahme | Zuständiger Bereich | Regel |
| --- | --- | --- | --- |
| **1. Antwort / Information** | Eingang bestätigen, verständlich antworten und über Bearbeitung sowie Ergebnis informieren. | Zuständige Stelle für Rückmeldungen | Jede Rückmeldung erhält eine dokumentierte Antwort und Nachverfolgung. |
| **2. Interne Aufgabe** | Für Probleme, die mit vorhandenen Befugnissen und Mitteln gelöst werden können, verantwortliche und terminierte Aufgaben anlegen. | [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) | Bei Bedarf Aufgaben anlegen; sonst begründete Entscheidung erfassen. |
| **3. Transformationsprojekt** | Wiederkehrende oder strukturelle Ursachen prüfen und nach zuständiger Genehmigung ein längerfristiges Projekt starten. | **NextProject** | Bei Bedarf und Genehmigung starten; sonst begründete Entscheidung erfassen. |

**Drei Dimensionen bedeuten drei verpflichtende Bewertungen, nicht drei automatisch ausgelöste Maßnahmen.** Eine einfache Auskunft darf keine künstlichen Aufgaben und Projekte erzeugen. Eine dringliche Maßnahme und ein längerfristiges Transformationsprojekt können gleichzeitig aus einer Rückmeldung entstehen. Ein Projekt kann mehrere Rückmeldungen bündeln; die ursprünglichen Datensätze und individuellen Antworten bleiben erhalten.

### Beispiel

Rückmeldung: *„Unser Gebäude wird bei jedem Regen überflutet.“*

1. **Antwort:** Eingang, zuständige Stelle, bekannte Ursachen und nächste Schritte mitteilen.
2. **Aufgabe:** Untersuchung vor Ort, Reinigung oder vorläufige Sicherung mit Verantwortlichen und Frist in NextTask planen.
3. **Projekt:** Bei struktureller Ursache eine dauerhafte Entwässerungslösung mit Umfang, Budget, Genehmigung, Zeitplan und Wirkungsbewertung in NextProject vorbereiten.

## Arbeitsablauf und Systemgrenzen

```text
Rückmeldung (künftig NextVoice, NextForm oder autorisierte Kanäle)
   ├── 1. Antwort / Information → Kommunikation und Rückmeldung
   ├── 2. Aufgabenbewertung → NextTask → Durchführung und Ergebnis
   └── 3. Projektbewertung → NextProject → Genehmigung → Umsetzung → Wirkung
               ↘ Alle drei Dimensionen bleiben mit der Rückmeldung verknüpft.
```

- **NextVoice (dokumentiertes Konzept):** [NextVoice](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.de.md) verfügt jetzt über Dokumentation für individuelle Rückmeldungen **und menschenzentrierte Messdaten**. Eine laufende Integration besteht noch nicht. Gruppenbefragungen und zulässige Abstimmungen gehören zu [NextVote](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.de.md).
- **NextTask:** Einzelaufgaben, Zuständigkeiten und Fristen; auch Projektaufgaben können verknüpft werden.
- **NextProject:** Struktureller Bedarf, Projektkandidaten, Priorisierung, Machbarkeit, Finanzierung, Genehmigung, Umsetzung, Risiken und Wirkung.
- **NextApproval / NextFlow:** Vorgesehene Freigabe- und Prozesssteuerung; noch keine technische Anbindung.
- **NextLog / NextReport / NextContribution:** Zukünftige Nachvollziehbarkeit, Berichte und evidenzbasierte Anerkennung tatsächlicher Beiträge.
- **NextAgora:** Unter [NextAgora/projects](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.de.md) entstehen Forschungs- und Konzeptentwürfe. **NextProject** ist dagegen der künftige operative Bereich für genehmigte oder zu prüfende institutionelle Projekte. Beide Bereiche werden verlinkt, nicht vermischt.

## Mindestdaten für die drei Wirkungen

- **Rückmeldung:** Eindeutige Kennung, Eingangskanal, Datum, Kategorie, zuständige Organisation, Dringlichkeit und Datenschutzeinstellungen.
- **Antwort:** Status, zuständige Person, begründete Antwort, Benachrichtigungen und Rückfragen.
- **Aufgabenbewertung:** Status, Begründung, verknüpfte Aufgabenkennungen, Zuständigkeiten, Fristen und Ergebnisse.
- **Projektbewertung:** Status, Ursachenanalyse, Begründung, verknüpfte Projektkennungen, Sponsor, Genehmigung, Meilensteine und menschliche Wirkungsindikatoren.
- **Rechenschaft:** Dokumentierte Entscheidungen, Korrekturen, Einsprüche, Zugriffsrechte und menschliche Aufsicht.

Alle drei Bewertungen beginnen mit dem Status **Prüfung ausstehend**. Für Aufgabe und Projekt ist auch „nicht erforderlich“ eine gültige Entscheidung, wenn sie begründet ist. Eine erledigte Aufgabe beweist noch keine dauerhafte Lösung des ursprünglichen Problems.

## Vorgeschlagener Projektlebenszyklus

1. **Kandidat:** Strukturelles Problem und Quellen aus einer oder mehreren Rückmeldungen erfassen.
2. **Bewertung:** Ursachen, Betroffene, Alternativen, Machbarkeit, Menschenrechte, Barrierefreiheit und Risiken prüfen.
3. **Freigabe und Planung:** Verantwortliche, Umfang, Ressourcen, Zeitplan und Erfolgskriterien genehmigen lassen.
4. **Umsetzung:** Meilensteine und NextTask-Aufgaben steuern; Entscheidungen nachvollziehbar dokumentieren.
5. **Wirkungsprüfung:** Gemeinsam mit Betroffenen prüfen, ob sich die Situation messbar verbessert hat.
6. **Abschluss oder Anpassung:** Ergebnisse an alle ursprünglichen Rückmeldungen zurückmelden; bei Bedarf überarbeiten.

**Metriken:** Antwortqualität, dokumentierte Bewertungen, tatsächlich abgeschlossene Maßnahmen, Wiederauftreten des Problems, Rückmeldungen Betroffener und nachgewiesene Projektwirkung. Aktivität ist nicht mit menschlichem Nutzen gleichzusetzen.

## Menschenzentrierte Prüfung vor Projektabschluss

Die Fertigstellung von Projekten, Aufgaben oder Meilensteinen ist **kein Beweis für den tatsächlichen Nutzen für Menschen**. Vor einem vorgeschlagenen Projektabschluss sind Ausgangslage, von Betroffenen bestätigte Ergebnisse, Teilhaberechte, Barrierefreiheit, unbeabsichtigte Schäden, mögliche Wiederholung des Problems und Korrekturmaßnahmen zu prüfen. Dafür dienen das eigenständige Thema [Menschenzentrierte Wirkungsbewertung](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.de.md) und die [Fallvorlage](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/ASSESSMENT_TEMPLATE.de.md). Dies ist eine geplante Anforderung, keine bereits implementierte automatische Prüfung.

**Geplante NextResult-Anbindung:** [NextResult](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.de.md) soll die tatsächlichen menschlichen Auswirkungen von NextProject-Projekten einschließlich Grundrechtsschutz, möglicher Schäden, unabhängiger Bewertung und erneuter Kontrolle erfassen. NextProject steuert die Umsetzung und den rechtmäßigen Abschluss; NextResult unterstützt die Überprüfung der Resultate. Ein fertiggestelltes Projekt ist noch kein belegter menschlicher Nutzen. Die Integration ist nicht implementiert.

## Dokumentation und aktueller Stand

Diese README erklärt den Zweck von `NextProject/`. Jeder künftige Unterordner erhält eine eigene erklärende README sowie einen Link aus der übergeordneten README. Englisch ist die maßgebliche Dokumentationssprache; deutsche, türkische und arabische Fassungen werden hier gepflegt.

**Status: Nur Konzept und Dokumentation.** Es gibt in diesem Repository noch keinen NextProject-Dienst, keine Datenbank, keine API, keine Live-Integration zu NextVoice und keine automatische Erzeugung von Aufgaben oder Projekten.

[NextLife](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.de.md) · [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) · [NextAgora-Projekte](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.de.md)

## 2026-12-01 local pilot

Local pilot implements draft transformation candidates, source-verified feedback links and authorized views. It does not approve budgets or launch projects. NextVoice validates each source link using the same scoped user identity; only necessary source IDs/revisions are returned. Creation and linking are retry-safe. See [implementation boundary and Docker commands](IMPLEMENTATION.md). Earlier framework planning remains historical; independent production review is pending.
