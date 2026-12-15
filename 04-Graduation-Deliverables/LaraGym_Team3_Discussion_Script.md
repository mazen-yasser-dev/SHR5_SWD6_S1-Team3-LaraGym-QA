# LaraGym — Team 3 Graduation Discussion Script & Cheat Sheet
**Group:** `SHR5_SWD6_S1` — **Team 3** | **Program:** DEPI Software Tester Track (ITC) | **Supervisor:** Eng. Basil Abdelsalam  
**Format (per `Meeting.md`):** 30–35 minutes total (**Round-by-Round:** Intro → All 5 Manual → All 5 Automation → All 5 API → Q&A), ~5–6 minutes per member.

---

## Live Windows to Keep Open Before Entering the Room
1. **Browser Tab 1:** [Presentation PDF / PPTX](LaraGym_Team3_Graduation_Presentation.pdf) (15 Slides)
2. **Browser Tab 2:** **Master QA Google Sheet** (`Final_Execution` + `Bug_Reports` + `US-001..025` + `API_Bug_Reports` + `API - <Name>`)
3. **Browser Tab 3:** **ExtentReport** (`test-output/ResultsReport.html` — showing **9 PASS + 1 FAIL Real Bug** with screenshot)
4. **IntelliJ IDEA:** Project `SHR5_SWD6_S1-Team3-LaraGym-Automation` open on `testng.xml` (ready for quick live demo if asked)
5. **Postman:** Collections & Staging Environment open (ready to show Runner results & test scripts)

---

## OPENING (1.5 Minutes) — Mazen Yasser (Team Leader)
> **Display:** Slides 1–5 (Cover → Team → Problem → Infographic → SUT Architecture)

**الكلام المقترح:**
- *"السلام عليكم يا باشمهندسين، أنا مازن ياسر Team Leader لتيم 3 (`SHR5_SWD6_S1`)، ومعايا سلمى عبد اللطيف، إبراهيم أسعد، محمد هاني، ومحمد سامح، تحت إشراف الباشمهندس باسل عبدالسلام."*
- *"المشروع بتاعنا هو **LaraGym** — نظام إدارة جيم كامل مكوّن من 3 أجزاء شغالة لايف على الـ Staging: **Admin Panel** (`admin.mazenyasser.me`)، **Member PWA** (`member.mazenyasser.me`)، و **Laravel 9 REST API** بـ Sanctum Authentication."*
- *"إحنا عملنا Full Testing Cycle كاملة على الـ 20 User Story المطلوبة وقسمنا شغلنا على 3 مراحل: **Manual Testing (213 TC + 40 Bug Report)**، وبعده **Web Automation Framework موحد بـ Selenium/Java/POM (10 E2E Flows)**، وبعده **REST API Testing بـ Postman (107 Requests / 242 Assertions / 24 Backend Bugs)**."*
- *"وهنمشي مع حضراتكم Round-by-Round زي ما اتفقنا: كلنا Manual الأول، بعدين كلنا Automation، بعدين كلنا API."*

---

## ROUND 1: MANUAL TESTING (~10 Minutes Total | ~2 Min Each)
> **Display:** Slides 6–9 (Test Design Techniques → Manual Summary → Severity Table → Bug Report) + Live Google Sheet (`US-xxx` & `Bug_Reports`)

### 1) Mazen Yasser — Subscriptions & Front-Desk Kiosk (`US-007, US-019, US-020, US-021`)
- **Intro:** *"في الـ Manual Testing بنمسك كل User Story، نطلع منها كل الـ Conditions (Valid, Invalid, Boundary, Negative, Security)، وبعدين نجمعهم في Test Cases منطقية تدينا أعلى Coverage بأقل عدد حالات باستخدام ISTQB techniques (EP, BVA, Decision Table, State Transition). وبالمناسبة إحنا طبّقنا **Peer / Independent Testing** — كل عضو صمّم 4 User Stories وزميل تاني نفّذها عشان نتفادى الـ Author Bias."*
- **My Scope:** *"أنا صممت 4 User Stories (47 TC): Front-Desk Kiosk (`US-007`)، إنشاء وتعديل الاشتراكات (`US-019`, `US-020`)، والـ Activity Audit Trail (`US-021`)."*
- **Star Story to Open:** افتح تاب **`US-020`** أو **`US-007`** (مثال: `TC_US019_01` حساب تاريخ الانتهاء = `Today + num_days * interval`، و`TC_US007_11` مزامنة حضور الكيوسك مع تطبيق العضو).
- **Bug Report to Open:** افتح تاب **`Bug_Reports`** على **`BUG-012` (Critical / P1)**: *"الكايوسك في الأدمن بيسجل الحضور في جدول `activities` بينما تطبيق الـ Member بيقرأ من جدول `attendances` الفاضي! اخترت Severity = Critical و Priority = P1 لأن ميزة الـ Attendance عند العميل مش شغالة أصلاً رغم إن الموظف عمله Check-in."* (ويمكن ذكر **`BUG-029`** تعليق الاشتراك `Suspended` اللي عمل Block لـ 4 حالات).

### 2) Salma Abd El-Latif — Authentication & Password Recovery (`US-001, US-002, US-004, US-005`)
- **My Scope:** *"أنا اشتغلت على 4 User Stories خاصة بالـ Authentication والأمان (40 TC: `31 Pass | 9 Fail`): Admin Login (`US-001`)، Member Registration (`US-002`)، Forgot Password (`US-004`)، وReset Password (`US-005`)."*
- **Star Story to Open:** افتح تاب **`US-001`** أو **`US-002`**: *"طلّعت كل الـ Conditions بتاعة الباسورد بـ Boundary Value Analysis (أقل من 5، 5، 20، أكبر من 20 حرف) والـ Negative Cases زي دخول Member عادي على Admin Panel وإيميل غير مسجل."*
- **Bug Report to Open:** افتح **`Bug_Reports`** على **`BUG-003` (Critical / P1)** أو **`BUG-004` (Critical / P1)**:
  - `BUG-003`: الضغط المتكرر السريع على زرار Login في الأدمن بيعدّي التحقق من الباسورد!
  - `BUG-004`: التسجيل بيرجع `HTTP 500` بسبب SMTP 530 Authentication Required رغم إن الحساب بيتكريت في الداتابيز! *(Severity Critical / Priority P1 لأن أي عميل جديد بيفكر التسجيل فشل)*.

### 3) Ibrahim Asad — Catalog: Billing Cycles, Services & Packages (`US-008, US-009, US-010, US-012`)
- **My Scope:** *"أنا اشتغلت على 4 User Stories خاصة بالكتالوج والتسعير (52 TC — أكبر عدد حالات في التيم: `38 Pass | 8 Fail | 6 Blocked`): Billing Cycles Listing & CRUD (`US-008, US-009`)، Services (`US-010`)، وPackages Bundling (`US-012`)."*
- **Star Story to Open:** افتح تاب **`US-012`** (Packages): *"ركزت على ربط الباكدج بالـ Billing Cycle وأكتر من Service، مع Boundary testing على حقل السعر `Amount` (أرقام عشرية زي `599.99`، حروف، وأرقام سالبة `-40`)."*
- **Bug Report to Open:** افتح **`Bug_Reports`** على **`BUG-020` (High / P1)** و **`BUG-014` (Medium / P2)**:
  - `BUG-020`: السيستم قبل سعر سالب `-40` في إنشاء Package بدون أي Validation! *(High / P1 عشان ده تأثير مالي مباشر)*.
  - `BUG-014`: مفيش Search Bar أصلاً في صفحة Cycles وده اللي عمل **Blocked** لـ 5 حالات بحث (`TC_US008_03..10`).

### 4) Mohamed Hany — Members & Branches Lifecycle (`US-013, US-014, US-017, US-018`)
- **My Scope:** *"أنا اشتغلت على 4 User Stories خاصة بإدارة الأعضاء والفروع (39 TC: `30 Pass | 9 Fail`): Create Walk-in Member (`US-013`)، Edit Member Profile & Status (`US-014`)، Branch Assignment (`US-017`)، وDelete Member Guards (`US-018`)."*
- **Star Story to Open:** افتح تاب **`US-014`** أو **`US-018`**: *"اختبرت تعديل حالة العضو (`Active / Suspended / In-Active`) والـ Boundary بتاع رقم التليفون (>20 حرف) وحماية الأدمن من حذف نفسه (`BR-039`)."*
- **Bug Report to Open:** افتح **`Bug_Reports`** على **`BUG-023` (High / P1)** أو **`BUG-026` (High / P2)**:
  - `BUG-023`: تعديل حالة العضو لـ `Suspended` أو `In-Active` بيرجع `Active` تاني بعد الـ Refresh لأن `PUT /api/users/{id}` مبيحفظش `status`.
  - `BUG-026`: محاولة حذف الأدمن الباك-إند رفضها بـ `401` صح، بس الـ Frontend عمل Optimistic Delete ومسح صف الأدمن من الجدول بدون Toast خطأ لحد ما تعمل Refresh!

### 5) Mohamed Sameh — Member PWA Self-Service Portal (`US-003, US-022, US-024, US-025`)
- **My Scope:** *"أنا اشتغلت على 4 User Stories خاصة بتطبيق الـ Member PWA (35 TC: `28 Pass | 3 Fail | 4 Blocked`): Member Login & Logout (`US-003`)، Self-Service Profile (`US-022`)، Subscriptions & History (`US-024`)، وAttendance History (`US-025`)."*
- **Star Story to Open:** افتح تاب **`US-003`** أو **`US-022`**: *"ركزت على تجربة العضو نفسه، أمان الـ Logout Token، وبقاء البيانات بعد الـ Refresh."*
- **Bug Report to Open:** افتح **`Bug_Reports`** على **`BUG-007` (Critical / P1)** و **`BUG-039` (High / P1)**:
  - `BUG-007`: بعد Sign Out في الـ Member PWA، التوكن بتاع Sanctum بيفضل شغال في الباك-إند ومبيتعملوش Revoke!
  - `BUG-039`: لما العضو يعدّل بياناته في `/profile` ويعمل Refresh، كل الخانات بتفضى رغم إن `PUT /api/me` نجح — وهنشوف الباج دي بتتقفش لايف كمان شوية في الـ Automation!

---

## ROUND 2: WEB AUTOMATION TESTING (~8 Minutes Total | ~1.5 Min Each)
> **Display:** Slides 10–11 (POM Architecture + 10 E2E Flows & Live ExtentReport) + `ResultsReport.html` + IntelliJ (if asked)

### 1) Mazen Yasser — Framework Architecture + Flows 3 & 4
- **Framework Intro (30 sec):** *"عملنا Automation عشان نوفر وقت الـ Regression Testing مع كل Release. بدل ما نكتب 213 Script منفصل، صممنا **10 End-to-End Flows** (2 لكل عضو) بتغطي السيستم كله في **3 دقايق ونص** في Repo موحد (`SHR5_SWD6_S1-Team3-LaraGym-Automation`) بـ **Java 17 + Selenium 4.54 + TestNG 7.12 + POM (20 Page Objects) + ExtentReports 5.1.2**، وبيشتغل Cross-Browser على **Chrome و Edge** (Headed و Headless) مع Auto-Cleanup في `finally` عشان ميسيبش بواقي بيانات."*
- **My 2 Flows (`MazenE2ETests`):**
  1. `adminCreateSubscriptionAndVerifyInMemberPwa` — **Tricky Highlight (Window/Tab Switching!):** *"السيناريو ده فيه Two Users في نفس التست: بدخل Admin أعمل Subscription جديدة لـ Member 4، وبعدين بستخدم `driver.switchTo().newWindow(WindowType.TAB)` أفتح Member PWA في تاب تاني، أعمل Login كـ Member 4 وأتأكد إن الاشتراك ظهر Active بنفس الباكدج وتاريخ الانتهاء، وأرجع لتاب الأدمن أعمل Cleanup وأضغط Confirm على مودال Skeleton UI."*
  2. `frontDeskKioskCheckInAndCheckOutFlow` — Check-in و Check-out من الـ Dashboard Kiosk والتحقق من ظهورهم فوراً في جدول Latest Attendance.

### 2) Salma Abd El-Latif — Flows 1 & 2 (`SalmaAuthGuardTest`)
- **My 2 Flows:**
  1. `adminAuthAndGuard`: Admin Login → التحقق من الـ 4 KPI Cards → Logout → محاولة الدخول المباشر على `/subscriptions` والتأكد من الـ Redirect لـ `/login`.
  2. `memberAuthAndGuard`: Member Login → Dashboard → Profile → Sign Out → محاولة الدخول المباشر على `/subscription` والتأكد من الـ Route Guard.
- **Tricky Highlight:** *"اتعاملنا مع مشكلة **SvelteKit SSR Hydration Race** في صفحة الـ Login والـ Profile، ومشكلة **Chrome 159 Password Breach Popup** اللي كانت بتمنع الكليك على Sign Out، وحليناها بـ Clean `--incognito` prefs وExplicit Wait على العناصر بعد الـ Hydration."*

### 3) Ibrahim Asad — Flows 5 & 6 (`IbrahimCatalogTests`)
- **My 2 Flows:**
  1. `billingCyclesCreateEditDeleteFlow`: CRUD كامل على Billing Cycles (إنشاء → بحث عبر الصفحات → تعديل → حذف + تأكيد الاختفاء).
  2. `servicesAndPackagesBundlingFlow`: إنشاء Service جديدة → ربطها مع Monthly Cycle في Package جديدة بسعر `150.00` → التحقق من تفاصيل الكارت → تعديل الـ Service → تنظيف كامل في `finally`.
- **Tricky Highlight:** *"جداول SvelteKit فيها Pagination ومفيش Search bar، وكمان الـ `{#each}` unkeyed فكان `stalenessOf` بيعلّق. عملنا `showAllTableRows()` بتختار 100 Items أوتوماتيك مع dynamic XPath و`BasePage.clickable(By)` اللي بتمنع الـ `StaleElementReferenceException`."*

### 4) Mohamed Hany — Flows 7 & 8 (`HanyMembersBranchesTests`)
- **My 2 Flows:**
  1. `memberProfileAndNewsletterUpdatePersists`: تعديل بيانات عضو وToggle الـ Newsletter → Refresh → التحقق من الـ Persistence → إرجاع البيانات لأصلها.
  2. `branchLifecycleAcrossAdminAndMemberApp` — **Tricky Highlight (Cross-App Tab Switching!):** *"بنشئ فرع جديد في Admin Panel وأربطه بـ Member 7، وبعدين بعمل **Switch Tab** للـ Member PWA أتأكد إن الفرع ظهر بـ `'Your Branch'` badge، وأرجع للأدمن أحذف الفرع وأرجع للـ Member PWA أتأكد إنه اختفى — واتعاملنا مع الـ Optimistic Delete في Svelte بـ retry refresh."*

### 5) Mohamed Sameh — Flows 9 & 10 (`SamehMemberPortalTests`)
- **My 2 Flows:**
  1. `memberSelfServiceProfileUpdate` — **THE STAR DEMO (Live Real Bug Caught!):** *"التست ده بيعدّل رقم التليفون والمدينة في `/profile` ويدوس Save ويتأكد من ظهور Toast النجاح، وبعدين يعمل **Refresh** ويتأكد إن الرقم فضل مكتوب — فبيعمل **FAIL حقيقي** (`expected [01012345678] but found []`)! والـ Root Cause إن `GET /api/me` بيرجع البيانات جوه `user.profile.contact_number` بينما صفحة الـ Frontend (`profile/+page.svelte`) بتقرأ `user.contact_number` مباشرة فبتطلع فاضية! وزي ما حضراتكم شايفين في **ExtentReport**، التقرير لقط الباج أوتوماتيك ومعاها Base64 Screenshot."*
  2. `memberPortalFullTour`: جولة كاملة على Branches وAttendance (بالفلتر الشهري `2026-12`) وSubscriptions وHistory وSign Out (`PASS`).

---

## ROUND 3: REST API TESTING (~8 Minutes Total | ~1.5 Min Each)
> **Display:** Slides 12–13 (API Strategy + Postman Runner Evidence & Defects) + Live Google Sheet (`API - <Name>` & `API_Bug_Reports`) + Postman

### 1) Mazen Yasser — Why API Testing + `POST & PUT /api/subscriptions`
- **API Intro (30 sec):** *"مكتفيناش بالـ UI Testing لأن ده Web App والـ Endpoints بتاعته Exposed؛ لازم نتأكد إن الـ **Business Rules والـ Token Security (`401` / `403`)** متطبقة على الـ **Server Side** حتى لو حد بعت Request مباشر من Postman أو cURL. قسّمنا 10 Endpoints حساسة على الـ 5 أعضاء: **107 Postman Requests | 242 Automated Assertions | 0 Runner Errors | 24 Real Backend Bugs** متجمعين في تاب `API_Bug_Reports`."*
- **My Scope (`API - Mazen` — 20 TCs / 26 Reqs / 43 Tests / 7 Bugs):** `POST /api/subscriptions` و `PUT /api/subscriptions/{id}` — اختبرت No Token (`401`), Member Token على Admin Endpoint (`403`), Invalid/Decimal/Zero Interval, وState Transitions.
- **Standout Bugs:** **`BUG-API-002`** (بيقبل `interval = 1.5` عشري بـ `200 OK` بدل `422`), **`BUG-API-005` & `BUG-API-007`** (تاريخ غلط أو `user_id=99999` بيعملوا `500 Internal Server Error` بدل `422`!).

### 2) Salma Abd El-Latif — `POST /api/auth/register` & `POST /api/auth/login`
- **My Scope (`API - Salma` — 19 TCs / 17 Reqs / 58 Tests / 4 Bugs):** اختبرت التسجيل وتكرار الإيميل وحدود الباسورد (`4 / 5 / 20 / 21` حرف) والـ Login بأدمن وميمبر وإيميل غلط.
- **Standout Bugs:** **`BUG-API-008`** (`POST /auth/register` بيرجع `500` بسبب الـ SMTP) و **`BUG-API-009` (Security — High):** استجابة الـ 500 بتسرّب Stack Trace ومسارات السيرفر والـ Exception Class بدل رسالة خطأ عامة!

### 3) Mohamed Hany — `PUT /api/users/{id}` & `POST /api/users/{id}/branches`
- **My Scope (`API - Hany` — 22 TCs / 22 Reqs / 59 Assertions — 59/59 Pass, 0 Errors, 8 Bugs documented):** اختبرت Admin & Member Token Chaining (`401` بدون توكن و`403` لما Member يحاول يعدّل عضو تاني)، تعديل البيانات والـ Newsletter، وتعيين/مسح الفروع.
- **Standout Bugs:** **`BUG-API-015`** (`PUT /api/users/{id}` بيرجع `200 OK` لكن مبيحفظش `status = suspended`), **`BUG-API-013`** (تكرار الإيميل في الـ Update بيرجع `400` بدل `422`), **`BUG-API-016`** (إرسال `branches: []` لمسح كل الفروع مرفوض بـ `422`).

### 4) Ibrahim Asad — `POST /api/cycles` & `POST /api/packages`
- **My Scope (`API - Ibrahim` — 20 TCs / 20 Reqs / 20 Assertions — 17 Pass, 3 Real Bugs, 0 Errors):** ركزت على RBAC (`401` No Auth و `403` Member Token)، Missing Fields (`422`), Invalid Data Types (`422`), والـ Boundary Values (`num_days = 0`, `amount = -50`).
- **Standout Bugs:** **`BUG-API-022` (High):** `POST /api/packages` بيقبل سعر سالب `-50` ويرجع `200 OK` ويسجله في الداتابيز! و **`BUG-API-020`/`021`**: الـ Create endpoints بترجع `200` بدل `201 Created`.

### 5) Mohamed Sameh — `PUT /api/me` & `GET /api/me/attendance`
- **My Scope (`API - Sameh` — 21 TCs / 22 Reqs / 62 Assertions — 57 Pass, 1 Fail Bug, 4 Blocked, 0 Errors):** ركزت على Self-Service Security (`401` بدون توكن، وتوكن منتهي/غلط، وحماية إن العضو ميقدرش يغيّر `email` أو `is_admin`)، وحدود الحقول (`contact_number > 20`, `address > 255`), والـ Pagination والـ Month filter.
- **Standout Bugs:** **`BUG-API-023` (High):** `GET /api/me/attendance` دايماً فاضي لأنه بيقرأ من جدول `attendances` بينما الكيوسك بيكتب في `activities` (وده سبب الـ 4 Skipped/Blocked في الـ Runner). و **`BUG-API-024`**: فلتر شهر غلط (`?month=invalid`) بيرجع `200 OK` بدل `422`.

---

## CLOSING (1 Minute) — Mazen Yasser
> **Display:** Slides 14–15 (Challenges & Future Roadmap → Thank You & Q&A)

- *"من أكتر التحديات الهندسية اللي واجهتنا وحليناها: عزل بياناتنا على Staging مشترك، حل SvelteKit Hydration & Stale DOM بـ Smart Waits في `BasePage`، الـ Cross-App Window Switching بين Admin و Member، وتعطيل Chrome 159 Password Breach Popup."*
- *"قرارنا النهائي (Release Verdict): **Conditional Go** — لازم إصلاح باجات الـ P1 الأول (Profile Persistence `BUG-039`, Attendance Sync `BUG-012`, Logout Token Revocation `BUG-007`, Negative Package Price `BUG-020/BUG-API-022`, وStaging SMTP `BUG-004`). شكراً لحضراتكم وجاهزين لأي سؤال أو Live Demo!"*

---

## Top 10 Expected Committee Questions & Sharp Answers

1. **ليه تست رقم 9 (`SamehMemberPortalTests.memberSelfServiceProfileUpdate`) عامل FAIL في الـ Automation؟**  
   → ده **عن قصد** لأنه بيثبت باج حقيقية في الـ SUT (`BUG-039` في `profile/+page.svelte`: بيقرأ `user.contact_number` بدل `user.profile.contact_number`). هدف الـ Automation يقفش Real Defects ويوثقها بالـ Screenshot مش يزيف Pass!
2. **ليه اسم الـ Tester في عمود `Tester Name` مختلف عن صاحب الـ User Story في شيت المانيوال؟**  
   → طبّقنا مبدأ ISTQB اسمه **Independent / Peer Testing** — كل عضو كتب وصمّم 4 Stories وزميل تاني نفّذهم عشان نمنع الـ Author Bias ونطلع باجات أكتر!
3. **ليه عندكم 12 حالة `Blocked` في المانيوال؟**  
   → كلها بأسباب حقيقية موثقة ومربوطة بأكواد الباجات: 6 حالات في `US-008` بسبب عدم وجود Search Bar و Status Filter (`BUG-014`, `BUG-015`)، و4 حالات في `US-020`/`US-024` بسبب `BUG-029` (فشل حفظ حالة `Suspended`)، وحالتين بسبب نقص بيانات تاريخية منتهية في Staging DB.
4. **إيه الفرق بين Severity و Priority؟ اديني مثال من شغلكم.**  
   → الـ **Severity** تأثير الباج التقني على السيستم، والـ **Priority** سرعة الإصلاح من ناحية البيزنس. مثال: `BUG-005` (نص رسالة خطأ مختلف شوية) = **Low Severity / P3**؛ أما `BUG-012` (الحضور مبيسمعش عند العضو) أو `BUG-007` (التوكن شغال بعد Logout) = **Critical Severity / P1**.
5. **ليه استخدمتوا End-to-End Flows في الـ Automation مش كل الـ 213 TC؟**  
   → عشان الـ 10 E2E Flows بيغطوا كل الـ Critical Business Paths عبر التطبيقين في **3.5 دقيقة** فقط بـ Maintenance cost أقل بكتير من 213 سكريبت منفصل، وده اللي بيحقق أفضل ROI للـ Regression Testing.
6. **إزاي بتتعاملوا مع الـ Flaky Tests في Selenium؟**  
   → ممنوع `Thread.sleep()` تماماً؛ استخدمنا `WebDriverWait` ديناميكي، `BasePage.clickable(By)` ضد `StaleElementReferenceException`، `openWithRetry()` ضد SvelteKit SSR race، و`try/finally` cleanup عشان كل Run يبدأ وينتهي بنفس الحالة النظيفة.
7. **إيه أصعب حاجة عملتوها في الـ Automation؟**  
   → **Cross-App Multi-User Window Switching (`WindowType.TAB`)** بين `admin.mazenyasser.me` و `member.mazenyasser.me` في نفس التست (مازن وهاني)، مع عزل بياناتنا على Staging مشترك فيه تيمات تانية.
8. **ليه عملتوا API Testing رغم إنكم عملتوا Manual و Automation على الـ UI؟**  
   → لأن الـ Frontend Validation ممكن يتعدى بسهولة (زي إرسال `amount: -50` أو `interval: 1.5` أو استخدام Token بتاع Member على Endpoint أدمن). الـ API Testing أثبت لنا 24 باج Server-Side مكنتش هتبان من الـ UI لوحده!
9. **إزاي اختبرتوا الـ Token Security في Postman؟**  
   → جربنا 4 سيناريوهات على الـ Endpoints الحساسة: (1) بدون Authorization Header (`401`), (2) Token غير صالح/ملعوب فيه (`401`), (3) Member Token على Admin Endpoint (`403 Forbidden`), (4) استخدام Token قديم بعد Logout (وقفشنا بيه `BUG-007`!).
10. **لو هتطوّروا المشروع بعد التخرج، إيه أول خطوة؟**  
    → ربط الـ Maven Automation Suite و Postman Newman CLI على **GitHub Actions CI/CD** يشتغلوا أوتوماتيك مع كل PR + إضافة **JMeter Performance Testing** على الـ Kiosk و Login endpoints.
