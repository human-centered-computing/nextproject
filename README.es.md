[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextProject — Transformación institucional y ejecución de proyectos

![Un grupo planifica juntos los hitos del proyecto junto a una maqueta de un espacio público accesible.](assets/module-cover.jpg)

[Flujo de trabajo y algoritmo (inglés)](docs/WORKFLOW.md)

> Este repositorio privado parte de la especificación del Framework. La implementación, la publicación y la preparación operativa requieren una revisión por separado. Se conservan el material y el historial originales del Framework.
>
> [Especificación original](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.md) · [Planificación y análisis](https://github.com/human-centered-computing/nextroadmap/tree/main/NextProject)

> **Estándar de localización:** El inglés es el idioma canónico, predeterminado y de respaldo. El selector ofrece las ocho versiones de la documentación. [Política de HCC](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design)

**Propósito:** aplicación propuesta de NextLife para convertir necesidades estructurales validadas y comentarios de las partes interesadas en proyectos de transformación institucional sujetos a rendición de cuentas. Es responsable del **ciclo del proyecto**, no de la recepción ni de las colas rutinarias de tareas.

## Dependencias del repositorio y del módulo

- **Repositorio de producto independiente:** [NextProject](https://github.com/human-centered-computing/nextproject)
- [Catálogo de repositorios del Framework](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md)

**Módulos y repositorios relacionados (referencias de diseño, no pruebas de integración en funcionamiento):**

- [NextVoice](https://github.com/human-centered-computing/nextvoice) · [Especificación del Framework](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.md)
- [NextTask](https://github.com/human-centered-computing/nexttask) · [Especificación del Framework](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md)
- [NextApproval](https://github.com/human-centered-computing/nextapproval) · [Especificación del Framework](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextApproval/README.md)
- [NextResult](https://github.com/human-centered-computing/nextresult) · [Especificación del Framework](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.md)

## Tres impactos de cada comentario

Cada comentario debe mostrar **tres líneas de impacto evaluadas**. Cada una tiene estado, pruebas, justificación, responsable y resultado visible para el solicitante autorizado.

| Impacto | Acción | Responsabilidad principal | Regla |
| --- | --- | --- | --- |
| **1. Respuesta / información** | Acusar recibo, explicar lo que se sabe y qué se hará, y comunicar el resultado final. | Recepción / unidad responsable | Se evalúa siempre, con respuesta útil y seguimiento. |
| **2. Tarea institucional** | Si puede resolverse con las competencias y recursos existentes, crea tareas asignadas con plazo. | [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) | Cuando proceda; de lo contrario, registra por qué no es necesario. |
| **3. Proyecto de transformación** | Una causa estructural o recurrente, o un cambio de proceso, política, tecnología u organización, requiere evaluar un proyecto y obtener autorización para iniciarlo. | **NextProject** | Crear si procede y se aprueba; de lo contrario, documentar el motivo. |

**Son tres evaluaciones obligatorias, no tres acciones automáticas.** Una consulta sencilla no genera tareas o proyectos ficticios. Un problema recurrente puede requerir tanto mitigación inmediata como transformación a largo plazo. Un proyecto puede reunir comentarios relacionados sin perder sus orígenes ni sus respuestas individuales.

### Ejemplo

Comentario: *«Nuestro edificio se inunda cada vez que llueve».*

1. **Respuesta:** confirma la recepción, informa sobre las condiciones conocidas, la unidad responsable, la próxima revisión y el estado.
2. **Tarea:** asigna una inspección, limpieza de desagües o medidas temporales con plazos; informa de lo que se hizo.
3. **Proyecto:** si la causa es infraestructural, prepara un rediseño permanente del drenaje y solicita aprobación para su alcance, presupuesto, responsable, hitos, riesgos y resultados medibles.

## Flujo de trabajo y límites del sistema

```text
Comentario (futura recepción en NextVoice, NextForm u otro canal autorizado)
   ├── Respuesta → comunicación y seguimiento registrados
   ├── Evaluación de tarea → NextTask → ejecución y resultado
   └── Evaluación de proyecto → NextProject → aprobación → ejecución → impacto
          ↘ las tres líneas informan al comentario original
```

- **NextVoice (propuesta documentada):** [NextVoice](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.md) documenta comentarios individuales y **medición centrada en las personas**. No se han desplegado la recepción, la medición ni la integración con NextProject. Para encuestas colectivas y votación autorizada: [NextVote](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.md).
- **NextTask:** gestiona encargos pequeños, ejecutables y con plazo. NextProject puede crear tareas en NextTask, con responsabilidades distintas.
- **NextProject:** gestiona recepción de proyectos, prioridades, viabilidad, patrocinio, supuestos presupuestarios, aprobación, ejecución, riesgos, cambios y medición posterior.
- **NextApproval / NextFlow:** integraciones propuestas para autorización, conflictos de interés, encaminamiento y flujo; no conectadas aquí.
- **NextLog / NextReport / NextContribution:** se proponen para auditoría, informes de resultados y reconocimiento respaldado por pruebas. Conserva los controles de privacidad y de atribución.
- **NextAgora:** el [espacio de proyectos](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.md) alberga borradores y propuestas, **no** el registro operativo. NextProject puede referenciar propuestas maduras sin duplicar su historial.

## Registro mínimo del comentario al impacto

- **Comentario:** ID estable, canal, consentimiento/visibilidad, categoría, personas y organizaciones afectadas, urgencia, fecha y unidad asignada.
- **Respuesta:** estado, responsable, acuse de recibo, respuesta motivada, fechas de notificaciones y seguimiento ciudadano.
- **Tarea:** estado de evaluación, razón de aceptación o descarte, ID de tareas, responsable, plazo y evidencia de finalización.
- **Proyecto:** estado de evaluación, causa estructural, motivo de aprobación/rechazo, ID, patrocinador, estado de financiación/aprobación, hitos y resultados humanos medibles.
- **Rendición de cuentas:** historial de decisiones, revisiones y recursos; pruebas, minimización de datos, controles de acceso y supervisión humana.

Las tres evaluaciones empiezan **pendientes de evaluación** y solo se cierran mediante decisión documentada. «No necesario» es válido para tareas y proyectos. Completar una tarea no resuelve por sí solo el comentario original ni demuestra una mejora estructural.

## Ciclo de NextProject propuesto

1. **Candidato:** vincula uno o más comentarios originales y describe el problema recurrente o estructural.
2. **Evaluación:** identifica población afectada, causas, alternativas, viabilidad, riesgos, derechos y accesibilidad.
3. **Aprobación y planificación:** asigna un responsable y aprueba alcance, recursos, hitos e indicadores según la autoridad.
4. **Ejecución:** coordina hitos y tareas del proyecto con NextTask; documenta decisiones y cambios.
5. **Impacto:** verifica con las personas afectadas si hubo mejora y registra efectos no deseados.
6. **Cierre o iteración:** informa a todos los comentarios de origen; reabre o revisa si hace falta.

### Primeros indicadores medibles

Calidad y oportunidad de la respuesta, proporción de evaluaciones documentadas, tareas completadas y resultados verificados, recurrencia, resultados declarados por las personas y proyectos con evaluación posterior. **El volumen de actividad no equivale al beneficio humano.**

## Revisión centrada en las personas antes del cierre

La entrega, las tareas terminadas y el cumplimiento de plazos son **productos, no pruebas de beneficio**. Examina la línea de base, los resultados vividos, la accesibilidad y los derechos, daños imprevistos, recurrencia y necesidad de corrección o seguimiento. Usa el [debate de evaluación del impacto](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.md) y su [plantilla](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/ASSESSMENT_TEMPLATE.md). Es un requisito de diseño, no un control automatizado implementado.

**NextResult (propuesta):** [NextResult](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.md) aportaría verificación independiente y respetuosa de derechos de los efectos reales. NextProject mantiene entrega, alcance, hitos y cierre autorizado; NextResult registra evidencias, experiencias, efectos adversos y seguimiento. Completar el proyecto no verifica beneficio humano. La integración no está implementada.

## Documentación y estado

Este README es la explicación de referencia para `NextProject/`. Los subdirectorios nuevos requieren README propio y enlace desde el padre. La documentación canónica es inglesa y tiene las traducciones disponibles en el selector.

**Estado del diseño:** arquitectura y documentación propuesta. La especificación no demuestra un servicio, base de datos, API, regla de autorización, integración con NextVoice ni creación automática de tareas o proyectos en producción. Véase el piloto local descrito más abajo.

[Resumen de NextLife](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md) · [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) · [Proyectos de NextAgora](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.md)

## Integración de proyectos de software

En la fase inicial de NextDeveloper, GitHub Projects e Issues registran el trabajo de software, sin sustituir el ciclo institucional de NextProject. Mantén IDs y links estables de requisitos, hitos, criterios y evidencia. Integra más adelante el servicio independiente NextProject conservando el historial de colaboración.

## Piloto local del 2026-12-01

Implementa borradores de iniciativas, enlaces de comentarios comprobados por el origen y vistas autorizadas. No aprueba presupuestos ni inicia proyectos. NextVoice valida cada enlace con la misma identidad de usuario acotada; solo devuelve los ID/versiones necesarios. Crear y enlazar admite reintentos. Véanse [límites del piloto y comandos Docker](IMPLEMENTATION.md). La planificación anterior es histórica; falta la revisión independiente para producción.

### Exportación a NextDeveloper

La llamada autorizada `GET /api/nextproject/projects/{id}/factory-export` devuelve una instantánea estable y versionada (`schemaVersion`, `institutionId`, `sourceVersion`, `sourceDigest`, `project`). NextDeveloper usa la exportación del servidor, no campos editables del navegador. Si cambian datos exportados, cambia el resumen y hay que reimportar antes de aprobar trabajo obsoleto. La exportación aplica las mismas comprobaciones institucionales y de rol que el detalle; minimiza los comentarios vinculados a referencias.

Los proyectos manuales pueden omitir `feedbackId`, pero conservan el motivo y los campos obligatorios. Los ID aportados requieren acceso comprobado y la misma institución. La creación manual no inventa un enlace a NextVoice. El selector de comentarios existente no cambia.

Se validó mediante pruebas de API: creación manual, estabilidad de exportación, denegación entre instituciones y el banco aislado PostgreSQL de NextDeveloper, desde la entrada hasta código probado.
