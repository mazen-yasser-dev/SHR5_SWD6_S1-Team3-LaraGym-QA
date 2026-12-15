# LaraGym — 3-Minute Graduation Project Video Script & Shot List
**ITC Requirement (Page 4):** Max **3 minutes (`03:00`)** · Landscape `1920×1080 (16:9)` · Clear voiceover + Live Screen Demo · ITC & DEPI logos on Intro/Outro.  
**Team:** Team 3 (`SHR5_SWD6_S1`) — Mazen Yasser, Salma Abd El-Latif, Mohamed Hany, Ibrahim Asad, Mohamed Sameh | **Supervisor:** Eng. Basil Abdelsalam

---

## Timeline & Shot-by-Shot Script (`00:00` → `03:00`)

| Time | Scene / Visual on Screen | Voiceover (Egyptian Arabic + Tech Terms — ready to record!) |
|---|---|---|
| **`00:00 – 00:20`** | **Intro Card (Slide 1 + Infographic)**<br>Show ITC & DEPI logos, Project Title *"LaraGym — Full-Cycle Software QA"*, Team 3 names. | *"أهلاً بيكم! إحنا تيم 3 (`SHR5_SWD6_S1`) من مبادرة رواد مصر الرقمية DEPI تحت إشراف ITC وم. باسل عبدالسلام. مشروع التخرج بتاعنا هو دورة اختبار جودة متكاملة (**Full-Cycle Software QA**) لنظام إدارة الجيم **LaraGym**."* |
| **`00:20 – 00:45`** | **Problem & SUT Demo (`admin.mazenyasser.me` & `member.mazenyasser.me`)**<br>Quick 2-tab walkthrough showing Admin Dashboard + Member PWA. | *"نظام LaraGym بيتكون من 3 أجزاء متصلة: **Admin Panel** لإدارة الاشتراكات والأعضاء والفروع والكايوسك، **Member PWA** للأعضاء، و **Laravel 9 REST API**. أي خلل في التكامل بين الـ UI والـ Backend ممكن يسبب فقدان بيانات أو ثغرات أمان — وعشان كده نفّذنا 3 مراحل اختبار شاملة: Manual، Automation، و API Testing."* |
| **`00:45 – 01:25`** | **Track 1 — Live Manual QA Google Sheet Demo**<br>1. Open `Final_Execution` (highlight `213 TCs | 156 Pass | 45 Fail | 12 Blocked`).<br>2. Click `US-019` or `US-001` briefly.<br>3. Click **`Bug_Reports`** tab (`40 Unified Bugs: BUG-001..BUG-040`, highlight `BUG-012` & `BUG-039`). | *"المرحلة الأولى: **Manual Testing**. حلّلنا 20 User Story وطبّقنا تقنيات ISTQB زي EP وBVA وState Transition، وصمّمنا ونفّذنا **213 Test Case بنسبة 100%** (156 Pass، 45 Fail، و12 Blocked). طبّقنا Peer Testing بين الـ 5 أعضاء، ووثّقنا **40 Bug Report موحّد** في تاب `Bug_Reports` زي `BUG-012` (عدم مزامنة حضور الكايوسك) و`BUG-039` (مسح بيانات بروفايل العضو بعد الـ Refresh)."* |
| **`01:25 – 02:10`** | **Track 2 — Live Web Automation Demo (IntelliJ + Chrome + ExtentReport)**<br>1. Briefly show POM folder structure in IntelliJ (`20 Page Objects`, `5 Test Classes`).<br>2. Show 15s sped-up clip of `MazenE2ETests` switching tab from Admin Panel → Member PWA.<br>3. Open **`ResultsReport.html`** showing **9 PASS + 1 FAIL Real Bug** + scroll to Base64 screenshot of `SamehMemberPortalTests`. | *"المرحلة التانية: **Web Automation**. بنينا Framework موحّد على GitHub بـ **Java 17 و Selenium 4 و TestNG و POM Architecture** فيه 20 Page Object و **10 End-to-End Flows** (2 لكل عضو) شغالين Cross-Browser على Chrome وEdge في 3 دقايق ونص. من أقوى السيناريوهات الـ **Cross-App Window Switching** بين الأدمن وتطبيق العضو في نفس التست. النتيجة لايف في **ExtentReports**: **9/10 PASS** وتست رقم 9 عمل **FAIL عن قصد** عشان يثبت باج حقيقية في `/profile` مع Screenshot أوتوماتيك!"* |
| **`02:10 – 02:45`** | **Track 3 — Live REST API Testing Demo (Postman + Google Sheet)**<br>1. Show Postman Collection Runner executing (e.g. Hany `59/59` or Ibrahim `17 Pass / 3 Bugs`).<br>2. Briefly show `API_Bug_Reports` tab (`24 Backend Bugs`) & `API - Mazen` / `API - Sameh`. | *"المرحلة التالتة: **REST API Testing بـ Postman**. اختبرنا 10 Endpoints حساسة بـ **107 Requests و 242 Automated Assertion و 0 Runner Errors** عشان نتحقق من الـ Server-Side Validation والـ **Token Security (`401` و `403`)**. وقدرنا نقفش **24 باج حقيقية في الباك-إند** زي قبول سعر سالب `-50` في `POST /api/packages` وأخطاء `HTTP 500` في التسجيل وتحديث الاشتراكات."* |
| **`02:45 – 03:00`** | **Outro Card (Slide 15 — Thank You)**<br>Show ITC & DEPI logos, Team 3 names, Staging URLs, GitHub Repo name. | *"إجمالي شغل تيم 3: **213 Manual TC + 10 E2E Automated Flows + 242 API Assertions + 64 Real Defects موثّقة**. شكراً لمبادرة DEPI وITC وم. باسل عبدالسلام — ونتمنى المشروع ينال إعجابكم!"* |

---

## Quick Recording Tips (OBS / Clipchamp — 10 Minutes to Record)
- Record at **`1920×1080`, 30fps**, zoom browser to **`110%`** so text in Google Sheets, ExtentReport, and Postman is super readable.
- Keep total length strictly **`02:45 – 02:58`** (under 3:00 per ITC Page 4).
- Upload to Google Drive (**"Anyone with the link → Viewer"**) and paste the link into Page 7 Submission Form!
