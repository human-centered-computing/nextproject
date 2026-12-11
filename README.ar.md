[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextProject — التحول المؤسسي وتسليم المشاريع

![مجموعة تخطط معًا لمراحل مشروع بجوار نموذج لمساحة عامة يسهل الوصول إليها.](assets/module-cover.jpg)

[سير العمل والخوارزمية (بالإنجليزية)](docs/WORKFLOW.md)

> تم إعداد هذا المستودع الخاص استنادًا إلى مواصفات إطار العمل. يتطلب التنفيذ والإصدار والجاهزية التشغيلية مراجعة مستقلة. وتُحفظ المواد الأصلية وسجلها في إطار العمل.
>
> [المواصفات المصدرية](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.ar.md) · [التخطيط والتحليل](https://github.com/human-centered-computing/nextroadmap/tree/main/NextProject)

> **معيار التوطين:** الإنجليزية هي اللغة المرجعية والافتراضية والاحتياطية؛ والألمانية والتركية والعربية ترجمات إلزامية قابلة للاختيار. يجوز الاحتفاظ باللغات الإضافية الموجودة. راجع [سياسة HCC](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design).

**الغرض:** NextProject هو تطبيق NextLife المقترح لتحويل الاحتياجات الهيكلية المتحقق منها وتغذية أصحاب المصلحة الراجعة إلى مشاريع تحول مؤسسي خاضعة للمساءلة. يتولى **دورة حياة المشروع**، لا استقبال المدخلات أو قوائم المهام الاعتيادية.

## المستودع واعتماديات الوحدات

- **مستودع المنتج المستقل:** [NextProject](https://github.com/human-centered-computing/nextproject)
- [دليل مستودعات إطار العمل](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.ar.md)

**الوحدات والمستودعات المرتبطة (مراجع تصميمية وليست دليلًا على تكامل عامل):**

- [NextVoice](https://github.com/human-centered-computing/nextvoice) · [مواصفات إطار العمل](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.ar.md)
- [NextTask](https://github.com/human-centered-computing/nexttask) · [مواصفات إطار العمل](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.ar.md)
- [NextApproval](https://github.com/human-centered-computing/nextapproval) · [مواصفات إطار العمل](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextApproval/README.ar.md)
- [NextResult](https://github.com/human-centered-computing/nextresult) · [مواصفات إطار العمل](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.ar.md)

## الآثار الثلاثة لكل تغذية راجعة

يجب أن يظهر كل سجل تغذية راجعة **ثلاثة مسارات أثر مقيمة**. لكل منها حالته وأدلته ومبرراته ومسؤوليته المعينة ونتيجة ظاهرة لمقدم الطلب المخول:

| الأثر | الإجراء | المسؤولية الرئيسية | القاعدة |
| --- | --- | --- | --- |
| **1. الرد / المعلومات** | تأكيد الاستلام وشرح ما هو معروف وما سيحدث، وإبلاغ النتيجة النهائية. | استقبال التغذية الراجعة / الوحدة المسؤولة | يُقيّم دائمًا مع رد ذي معنى ومتابعة. |
| **2. مهمة مؤسسية** | إذا أمكن حل المسألة بالسلطة والموارد القائمة، أنشئ مهمة أو أكثر بتكليف وزمن محدد. | [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) | تُنشأ عند وجود مبرر؛ وإلا سجّل سبب عدم الحاجة. |
| **3. مشروع تحول** | إذا كان السبب هيكليًا أو متكررًا أو يتطلب تغيير العمليات أو السياسات أو التكنولوجيا أو التنظيم، قيّم وأطلق مشروعًا رهنا بالتفويض. | **NextProject** | يُنشأ عند وجود مبرر وموافقة؛ وإلا سجّل سبب عدم الحاجة. |

**الآثار الثلاثة ثلاثة تقييمات إلزامية وليست ثلاثة إجراءات منشأة تلقائيًا.** لا ينبغي أن يولد طلب معلومات بسيط مهامًا أو مشاريع مصطنعة. قد تولد مسألة متكررة مهامًا للتخفيف الفوري **ومشروع تحول أطول أجلًا**. يمكن لمشروع واحد دمج عدة سجلات تغذية راجعة مرتبطة دون محو مصادرها وردودها الفردية.

### مثال

التغذية الراجعة: *«يتعرض مبنانا للغمر مرارًا عند هطول المطر.»*

1. **الرد:** تأكيد الاستلام وشرح الظروف المعروفة والوحدة المسؤولة والمراجعة التالية والحالة.
2. **المهمة:** تكليف بفحص الموقع أو تنظيف المصارف أو حماية مؤقتة بمواعيد محددة؛ والإبلاغ عما نُفذ فعلًا.
3. **المشروع:** إذا كان السبب الأساسي بنية تحتية غير كافية، إعداد وطلب موافقة على إعادة تصميم دائمة للصرف بنطاق وميزانية ومسؤول ومعالم ومخاطر ونتائج قابلة للقياس.

## سير العمل وحدود النظام

```text
التغذية الراجعة (استقبال NextVoice المستقبلي أو NextForm أو قناة مخولة أخرى)
   ├── الرد / المعلومات ← التواصل المسجل والمتابعة
   ├── تقييم المهمة ← NextTask ← التنفيذ والنتيجة
   └── تقييم المشروع ← NextProject ← الموافقة ← التسليم ← تقييم الأثر
                ↘ تعود تقارير المسارات الثلاثة إلى التغذية الراجعة الأصلية
```

- **NextVoice (مقترح موثق):** يضم [NextVoice](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.md) الآن دليل توثيق للتغذية الفردية **والقياس المتمحور حول الإنسان على مستوى الفرد**. لا استقبال أو قياس تشغيلي أو تكامل NextProject منشور. للاستبيانات الجماعية والتصويت المأذون راجع [NextVote](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.md).
- **NextTask:** يتولى المهام الصغيرة القابلة للتنفيذ والمواعيد. يستطيع مشروع NextProject إنشاء مهام في NextTask، لكن مسؤولية المهام وحوكمة المشاريع تظلان منفصلتين.
- **NextProject:** يتولى استقبال المشاريع وترتيب الأولويات والجدوى والرعاية وافتراضات الميزانية والموافقات والتنفيذ والمخاطر وضبط التغيير والقياس بعد التنفيذ.
- **NextApproval / NextFlow:** تكاملات مقترحة للتفويض وفحص تضارب المصالح والتوجيه وسير العمل؛ ليست موصولة في هذا المستودع.
- **NextLog / NextReport / NextContribution:** مسار تدقيق وإبلاغ عن النتائج والاعتراف بالمساهمات بأدلة، كلها مقترحة. حافظ على ضوابط الخصوصية ومراجعة النسب.
- **NextAgora:** تضم [مساحة المشاريع](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.md) البحثية المسودات والمقترحات الاستكشافية، **لا سجل المشاريع التشغيلي الحي**. يمكن الإشارة إلى مقترح بحث ناضج من مشروع NextProject دون نسخ تاريخه.

## الحد الأدنى لسجل التغذية الراجعة إلى الأثر

- **التغذية الراجعة:** معرّف ثابت وقناة التقديم والموافقة/الظهور والفئة والأشخاص والمؤسسات المتأثرة والإلحاح وتاريخ التقديم والوحدة المعينة.
- **أثر الرد:** الحالة والمجيب وتأكيد الاستلام والرد المعلل وطوابع زمن الإخطارات ومتابعة المواطن.
- **أثر المهمة:** حالة التقييم وسبب إنشاء المهام أو رفضها ومعرفات المهام المرتبطة والمسؤول والموعد ودليل الإتمام.
- **أثر المشروع:** حالة التقييم والسبب الهيكلي الجذري وسبب الموافقة/الرفض ومعرفات المشاريع المرتبطة والراعي وحالة التمويل/الموافقة والمعالم والنتائج الإنسانية القابلة للقياس.
- **المساءلة:** مسار تدقيق لكل قرار ومراجعة واستئناف وروابط الأدلة الداعمة وتقليل البيانات وضبط الوصول والإشراف البشري.

الحالة الأولية للتقييمات الثلاثة **بانتظار التقييم**. لا يُغلق أي منها إلا بقرار موثق؛ «غير مطلوب» نتيجة صالحة لتقييم المهمة أو المشروع. إتمام المهمة لا يحسم وحده التغذية الأصلية ولا يثبت تحسنًا هيكليًا.

## دورة حياة NextProject المقترحة

1. **الترشيح:** اربط سجل تغذية أصليًا أو أكثر؛ صف المشكلة المتكررة/الهيكلية.
2. **التقييم:** حدد الفئات المتأثرة والأسباب الجذرية والبدائل والجدوى والمخاطر وآثار حقوق الإنسان والإتاحة.
3. **الموافقة والتخطيط:** عيّن مسؤولًا خاضعًا للمساءلة؛ اعتمد النطاق والموارد والمعالم ومؤشرات النجاح رهنا بالصلاحية المؤسسية.
4. **التسليم:** نسّق المعالم والمهام المنبثقة عن المشروع عبر NextTask ووثّق القرارات والتغييرات.
5. **تقييم الأثر:** تحقق مع المتأثرين مما إذا كانت المشكلة الأساسية قد تحسنت وسجّل الآثار غير المقصودة.
6. **الإغلاق أو التكرار:** أبلغ النتائج لكل سجل تغذية أصلي؛ أعد الفتح أو المراجعة عند الحاجة.

### المؤشرات الأولى القابلة للقياس

جودة الرد وتوقيته؛ حصة التغذية الراجعة ذات تقييمات المهمة/المشروع الموثقة؛ إكمال المهام ونتائجها المتحقق منها؛ تكرار المشكلة الأصلية؛ النتائج كما يصفها الأشخاص المتأثرون؛ المشاريع المسلمة مع تقييم بعد التنفيذ. **لا تساوِ حجم النشاط بالفائدة الإنسانية.**

## مراجعة النتائج المتمحورة حول الإنسان قبل الإغلاق

تسليم المشروع وإتمام المهام الداخلية والالتزام بجدول زمني **مخرجات لا دليلًا على استفادة الناس**. ينبغي لكل مراجعة إغلاق مقترحة النظر في خط الأساس والنتائج التي عاشها المتأثرون وضمانات الإتاحة والحقوق والأضرار غير المقصودة وتكرار المشكلة والحاجة إلى التصحيح أو المراقبة المستمرة. استخدم [نقاش تقييم الأثر المتمحور حول الإنسان](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.md) المستقل و[قالب التقييم](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/ASSESSMENT_TEMPLATE.md). هذا متطلب تصميم موثق لا بوابة آلية منفذة.

**تكامل NextResult (مقترح):** ينظم [NextResult](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.md) التحقق المستقل المراعي للحقوق من النتائج الفعلية لمبادرات NextProject. يظل NextProject مسؤولًا عن التسليم والنطاق والمعالم والإغلاق المخول؛ ويسجل NextResult الأدلة وتجارب المتأثرين والآثار السلبية والمتابعة. المشروع المكتمل ليس بذاته فائدة إنسانية متحققًا منها. لا تكامل منفذ.

## التوثيق والحالة

هذا README هو الشرح المرجعي لمجلد `NextProject/`. تحتاج كل المجلدات الفرعية المستقبلية إلى README وصفي خاص ورابط من الأب. الإنجليزية هي لغة التوثيق المرجعية وترافقها النسخ الألمانية والتركية والعربية.

**الحالة: هندسة مقترحة وتوثيق فقط.** لم تُنفذ في هذا المستودع خدمة NextProject أو قاعدة بيانات أو API أو قاعدة تفويض أو تكامل NextVoice أو إنشاء تلقائي للمهام/المشاريع من التغذية الراجعة.

[نظرة عامة على NextLife](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md) · [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) · [مشاريع NextAgora](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.md)

## تكامل مشاريع البرمجيات

في المرحلة الأولية لـ NextDeveloper توفر GitHub Projects وIssues سجلات أعمال المشاريع البرمجية. لا يحل ذلك محل دورة حياة التحول المؤسسي الأوسع لـ NextProject. استخدم معرّفات وروابط ثابتة للمتطلبات والمعالم ومعايير القبول وأدلة الأثر؛ وادمج خدمة NextProject المطورة استقلالًا لاحقًا دون فقد تاريخ التعاون في GitHub.

## 2026-12-01 local pilot

Local pilot implements draft transformation candidates, source-verified feedback links and authorized views. It does not approve budgets or launch projects. NextVoice validates each source link using the same scoped user identity; only necessary source IDs/revisions are returned. Creation and linking are retry-safe. See [implementation boundary and Docker commands](IMPLEMENTATION.md). Earlier framework planning remains historical; independent production review is pending.
