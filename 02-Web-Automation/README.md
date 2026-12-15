# LaraGym Web Automation Suite — DEPI Team 3 (`SHR5_SWD6_S1`)

Unified Selenium WebDriver + TestNG + Maven + ExtentReports E2E Automation Suite covering all **10 End-to-End Flows** across the **LaraGym Admin Panel** (`https://admin.mazenyasser.me`) and **Member PWA** (`https://member.mazenyasser.me`).

## Team & E2E Flow Coverage

| # | Owner | Test Class | Method | Scope |
|---|---|---|---|---|
| 1 | Salma Abd El-Latif | `SalmaAuthGuardTest` | `adminAuthAndGuard` | Admin Login, 4 Dashboard KPIs, Logout, Protected Route Guard (`/subscriptions`) |
| 2 | Salma Abd El-Latif | `SalmaAuthGuardTest` | `memberAuthAndGuard` | Member Login, Profile Sign Out, Protected Route Guard (`/profile`) |
| 3 | Mazen Yasser | `MazenE2ETests` | `adminCreateSubscriptionAndVerifyInMemberPwa` | Admin Create Subscription -> Cross-App Verify in Member PWA -> Cleanup Delete & Logout |
| 4 | Mazen Yasser | `MazenE2ETests` | `frontDeskKioskCheckInAndCheckOutFlow` | Front-Desk Kiosk Member Search -> Check-In & Check-Out -> Latest Attendance Table Verification |
| 5 | Ibrahim Asad | `IbrahimCatalogTests` | `billingCyclesCreateEditDeleteFlow` | Billing Cycles Full CRUD (Create, Edit, Delete) + Logout |
| 6 | Ibrahim Asad | `IbrahimCatalogTests` | `servicesAndPackagesBundlingFlow` | Service Create -> Package Bundling (Cycle + Service) -> Service Edit -> Cleanup Delete & Logout |
| 7 | Mohamed Hany | `HanyMembersBranchesTests` | `memberProfileAndNewsletterUpdatePersists` | Admin Update Member Contact/Address & Newsletter Toggle -> Refresh Verify -> Restore Original Data |
| 8 | Mohamed Hany | `HanyMembersBranchesTests` | `branchLifecycleAcrossAdminAndMemberApp` | Admin Create Branch -> Assign to Member -> Cross-App Verify `Your Branch` in PWA -> Unassign & Delete -> Verify Removal in PWA |
| 9 | Mohamed Sameh | `SamehMemberPortalTests` | `memberSelfServiceProfileUpdate` | Member Self-Service Profile Update -> Refresh Persistence Check (exposes real frontend bug in `profile/+page.svelte`) |
| 10 | Mohamed Sameh | `SamehMemberPortalTests` | `memberPortalFullTour` | Member Portal Tour: Gym Branches (`Your Branch`), Attendance Month Filter, Subscriptions & History, Sign Out |

## Architecture & Highlights

- **Page Object Model (POM):** 19 modular Page Objects extending a single unified `BasePage` (explicit waits only, zero `Thread.sleep`, automatic `StaleElementReferenceException` retry on dynamic Svelte controls).
- **Centralized Configuration (`utils.TestConfig`):** Supports Java System Properties (`-D...`), environment variables, and Staging defaults with isolated test accounts per teammate.
- **Cross-Browser & Headless Support:** Runs on Google Chrome (default) or Microsoft Edge (`-Dbrowser=edge`), headed or headless (`-Dheadless=true`).
- **ExtentReports + Automatic Failure Screenshots:** Generates `test-output/ResultsReport.html` with embedded Base64 screenshots captured automatically on test failure.

## How to Run

### Run the full 10-flow suite (Chrome, headed)
```bash
mvn test
```

### Run headless on Chrome
```bash
mvn test -Dheadless=true
```

### Run on Microsoft Edge
```bash
mvn test -Dbrowser=edge
```

### Run a single teammate's test class
```bash
mvn test -Dtest=MazenE2ETests
mvn test -Dtest=SalmaAuthGuardTest
mvn test -Dtest=IbrahimCatalogTests
mvn test -Dtest=HanyMembersBranchesTests
mvn test -Dtest=SamehMemberPortalTests
```

### View Test Report
Open `test-output/ResultsReport.html` in any browser after execution.
