إليك خطة هندسية (Architecture Plan) لتطبيق **"أذكار ومؤقت مهام"** باتباع أفضل الممارسات الحديثة (Clean Architecture + Jetpack Compose).

---

### 1. هيكلية المشروع (Project Structure)
سنعتمد على **Modularization** (Feature-based) لتسهيل الصيانة والتوسع:
*   `:app` (تطبيق)
*   `:core:database` (Room + DAOs)
*   `:core:ui` (مكونات الواجهة المشتركة)
*   `:feature:dhikr` (شاشة الأذكار)
*   `:feature:timer` (شاشة مؤقت المهام)
*   `:feature:widget` (ودجت الشاشة الرئيسية)

---

### 2. طبقة البيانات (Data Layer)
يجب أن يكون التطبيق **Offline-First** بالكامل باستخدام `Room` كقاعدة بيانات محلية.

*   **Database:**
    *   `DhikrEntity`: (id, text, count, category).
    *   `TaskEntity`: (id, title, duration, isCompleted).
*   **Repository Pattern:**
    *   `DhikrRepository`: جلب الأذكار، تحديث العداد.
    *   `TaskRepository`: CRUD للمهام.
*   **Preferences:** استخدام `DataStore` لحفظ إعدادات المستخدم (مثل نغمة التنبيه، العداد الأخير).

---

### 3. إدارة الحالة (State Management)
استخدام `MVI` أو `MVVM` مع `StateFlow` لضمان تدفق بيانات أحادي الاتجاه (Unidirectional Data Flow).

*   **ViewModel:**
    *   `DhikrViewModel`: يعالج منطق العداد، يطلق أحداث (Events) مثل "اهتزاز عند الوصول للرقم المحدد".
    *   `TimerViewModel`: يعالج الـ `Countdown Timer` باستخدام `Flow` أو `Kotlin Coroutines` بـ `delay()`.
*   **UI (Compose):**
    *   تجنب تمرير الـ `ViewModel` للـ `Composables` الفرعية.
    *   استخدام **State Hoisting** لتمرير الحالة كـ `State<T>` والـ `Callbacks`.

---

### 4. الودجت (Home Screen Widget)
استخدام **Jetpack Glance** (المكتبة الرسمية لبناء الودجت باستخدام Compose).

*   **Widgets:**
    *   `DhikrWidget`: ودجت بسيط يعرض ذكر اليوم مع زر للعداد (Increment).
    *   `TimerWidget`: يعرض المهام الجارية (لا يدعم التحديث اللحظي للثواني للحفاظ على البطارية، يُفضل تحديثه كل دقيقة أو عند حدوث حدث).

---

### 5. الصلاحيات (Permissions)
لضمان عمل التطبيق بسلاسة:

*   `POST_NOTIFICATIONS`: لإرسال تنبيهات عند انتهاء مؤقت المهام (Android 13+).
*   `SCHEDULE_EXACT_ALARM`: إذا كنت تحتاج مؤقت دقيق جداً للمهام (يُفضل استخدام `WorkManager` للمهام طويلة الأمد بدلاً من المنبهات الدقيقة لتقليل استهلاك البطارية).
*   `VIBRATE`: للاهتزاز عند إنهاء الذكر أو المؤقت.

---

### 6. خارطة الطريق التقنية (Tech Stack)

| المكون | التقنية المستخدمة |
| :--- | :--- |
| **Language** | Kotlin |
| **UI** | Jetpack Compose |
| **Database** | Room |
| **DI** | Hilt (للحقن التبادلي) |
| **Async** | Kotlin Coroutines & Flow |
| **Widget** | Jetpack Glance |
| **Scheduling** | WorkManager (للمهام الخلفية/التنبيهات) |

---

### نصيحة معمارية (Senior Tip):
بما أن التطبيق "أذكار ومؤقت مهام"، فإن **الأداء والبطارية** هما المعيار الحقيقي.
*   استخدم `WorkManager` لإدارة دورة حياة الـ "تذكيرات" بدلاً من `AlarmManager` المباشر لضمان التوافق مع أنظمة توفير الطاقة في أجهزة Xiaomi/Samsung/Oppo.
*   اجعل قاعدة البيانات جاهزة (Pre-populated) بوضع ملف `.db` في مجلد `assets` لتشغيل التطبيق فوراً بدون تحميل أولي. 