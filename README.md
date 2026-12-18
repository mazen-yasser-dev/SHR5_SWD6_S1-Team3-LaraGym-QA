# LaraGym — Full-Cycle Software QA & Automation (DEPI Team 3)

![DEPI](https://img.shields.io/badge/DEPI-Software%20Testing%20Track-0F6B46?style=for-the-badge)
![Group](https://img.shields.io/badge/Group-SHR5__SWD6__S1%20%7C%20Team%203-1B4332?style=for-the-badge)
![Manual](https://img.shields.io/badge/Manual%20QA-213%20TCs%20%7C%2040%20Bugs-1E88E5?style=for-the-badge)
![Automation](https://img.shields.io/badge/Selenium%20E2E-10%20Flows%20(9%20Pass%20%2B%201%20Bug)-43A047?style=for-the-badge)
![API](https://img.shields.io/badge/Postman%20API-102%20TCs%20%7C%20242%20Assertions%20%7C%2024%20Bugs-FB8C00?style=for-the-badge)

> **Digital Egypt Pioneers Initiative (DEPI)** · Executed by **ITC (Information Technology Colleague)**  
> **Technical Supervisor:** Eng. Basil Abdelsalam · **Date:** December 2026

<p align="center">
  <img src="04-Graduation-Deliverables/LaraGym_Team3_DEPI_Roadmap_Infographic_2560x1440.png" alt="LaraGym Team 3 DEPI Roadmap Infographic" width="100%" />
</p>

---

## Executive Summary

This repository contains the complete, end-to-end **Software Quality Assurance (SQA)** graduation project for **LaraGym** — a multi-role Gym Management Platform deployed live on Staging across three connected tiers:

| Platform Tier | Live Staging Environment | Stack |
|---|---|---|
| **Admin Panel** | `https://admin.mazenyasser.me` | SvelteKit + Skeleton UI |
| **Member PWA** | `https://member.mazenyasser.me` | SvelteKit Progressive Web App |
| **Backend REST API** | `https://laragym-depi-team3-d1e6e3cd2e67.herokuapp.com` | Laravel 9 + Sanctum Token Auth |

### Master QA Metrics

| Testing Track | Scope & Artifacts | Execution Results | Verified Real Defects |
|---|---|---|---|
| **1. Manual QA** | 20 User Stories · ISTQB (EP, BVA, State Transition, Decision Table) · Peer Testing | **213 / 213 TCs (100%)** — `156 Pass (73.2%)` · `45 Fail (21.1%)` · `12 Blocked (5.6%)` | **40 Unified Bugs** (`6 Critical · 13 High · 16 Medium · 5 Low`) |
| **2. Web Automation** | Java 17 · Selenium 4.54 · TestNG 7.12 · POM (20 Page Objects) · Chrome & Edge | **10 / 10 E2E Flows (~3.5 min)** — `9 PASS` + `1 Intentional FAIL` (`BUG-039` proof w/ Base64 screenshot) | Live cross-app defect capture in `ExtentReports` |
| **3. REST API Testing** | Postman Collections & Envs · 10 Sensitive Endpoints · 107 Requests | **102 API TCs** (`71 Pass · 22 Fail · 9 Blocked`) · **242 Automated Assertions · 0 Runner Errors** | **24 Backend Bugs** (`1 Critical · 10 High · 5 Medium · 8 Low`) |
| **Total Combined** | **28-Tab Unified Google Sheet + Maven POM Suite + 5 Postman Suites** | **325+ Test Cases & E2E Flows · 242 API Assertions** | **64 Documented Real Defects** |

---

## Team 3 Ownership Matrix (`SHR5_SWD6_S1`)

| # | Engineer | Role & Module Ownership | Manual TCs | Automation Flows | API Suite |
|---:|---|---|---:|---:|---|
| 1 | **Mazen Yasser** | **Team Leader** · Subscriptions Lifecycle, Front-Desk Kiosk, POM Integration & Delivery | 47 | 2 E2E Flows | 20 TCs (`POST /api/subscriptions`) |
| 2 | **Salma Abd El-Latif** | Auth, Registration, Password Reset & Route Guards | 40 | 2 E2E Flows | 19 TCs (`/api/login`, `/register`, `/logout`, `/forgot-password`) |
| 3 | **Mohamed Hany** | Members Directory, Profile Updates & Branch Lifecycle | 39 | 2 E2E Flows | 22 TCs (`/api/users`, `/api/branches`) |
| 4 | **Ibrahim Asad** | Billing Cycles, Gym Services & Bundled Packages | 52 | 2 E2E Flows | 20 TCs (`/api/cycles`, `/api/services`, `/api/packages`) |
| 5 | **Mohamed Sameh** | Member PWA Self-Service Portal & Defect Proof | 35 | 2 E2E Flows | 21 TCs (`/api/me`, `/api/me/subscriptions`, `/attendance`, `/branches`) |

---

## Repository Structure

```text
SHR5_SWD6_S1-Team3-LaraGym-QA/
├── 01-Manual-Testing/
│   ├── LaraGym_Team3_Master_QA_Sheet.xlsx         # Full 28-tab offline export of the Master QA Google Sheet
│   └── USER_STORIES.md                            # Complete 20 User Stories & Acceptance Criteria
├── 02-Web-Automation/
│   ├── pom.xml                                    # Maven configuration (Java 17, Selenium 4.54, TestNG 7.12, ExtentReports 5.1.2)
│   ├── testng.xml                                 # Unified 10-Flow End-to-End TestNG suite
│   ├── src/                                       # 20 Page Objects + 5 Test Classes + BaseTest + TestConfig + TestListeners
│   └── test-output/ResultsReport.html             # Verified Spark HTML ExtentReport (9 PASS + 1 Real Bug Screenshot)
├── 03-API-Testing/
│   ├── Team3_LaraGym_Unified_API_Suite.postman_collection.json  # Unified 107-request Postman Suite (All 5 Members)
│   ├── Team3_LaraGym_Unified_Staging.postman_environment.json   # Unified Staging Environment (27 Variables)
│   ├── API_DOCUMENTATION.md                       # Complete LaraGym REST API Specification
│   ├── api-documentation.html                     # Interactive HTML API reference
│   ├── 01-Mazen-Subscriptions/                    # Postman Collection + Environment + Excel Test Cases
│   ├── 02-Salma-Auth-Security/                    # Postman Collection + Environment + Excel Test Cases
│   ├── 03-Hany-Members-Branches/                  # Postman Collection + Environment + Excel Test Cases
│   ├── 04-Ibrahim-Catalog-Packages/               # Postman Collection + Environment + Excel Test Cases
│   └── 05-Sameh-Member-Portal/                    # Postman Collection + Environment + Excel Test Cases
└── 04-Graduation-Deliverables/
    ├── LaraGym_Team3_DEPI_Roadmap_Infographic_2560x1440.png # 2K (16:9) Executive DEPI Roadmap Infographic
    ├── LaraGym_Team3_Graduation_Video_1080p.mp4   # 3-Minute Full HD Project Demo Video (02:57)
    ├── LaraGym_Team3_Graduation_Presentation.pptx # 15-Slide Official DEPI Graduation Presentation
    ├── LaraGym_Team3_Graduation_Presentation.pdf  # Backup PDF Presentation
    └── LaraGym_Team3_Graduation_Booklet.pdf       # 10-Page 7-Chapter Graduation Booklet + ITC Submission Form
```

---

## Live Links & Quick Access

- **Live Master QA Google Sheet (28 Tabs):** [Open Master QA Sheet](https://docs.google.com/spreadsheets/d/1JFuGAm89VidNeIPRHTMFGJU6BiH38x8ijwpGxpzPGVM)
- **Graduation Booklet PDF:** [`04-Graduation-Deliverables/LaraGym_Team3_Graduation_Booklet.pdf`](04-Graduation-Deliverables/LaraGym_Team3_Graduation_Booklet.pdf)
- **Presentation (PPTX / PDF):** [`04-Graduation-Deliverables/LaraGym_Team3_Graduation_Presentation.pdf`](04-Graduation-Deliverables/LaraGym_Team3_Graduation_Presentation.pdf)
- **3-Minute Demo Video (1080p):** [`04-Graduation-Deliverables/LaraGym_Team3_Graduation_Video_1080p.mp4`](04-Graduation-Deliverables/LaraGym_Team3_Graduation_Video_1080p.mp4)
- **Live ExtentReports HTML:** [`02-Web-Automation/test-output/ResultsReport.html`](02-Web-Automation/test-output/ResultsReport.html)

---

## Key High-Impact Defects Uncovered

| Bug ID | Layer | Severity | Summary |
|---|---|---|---|
| `BUG-039` | Frontend (Member PWA) | **High** | `profile/+page.svelte` reads `user.contact_number` instead of `user.profile.contact_number`, wiping profile fields on refresh despite `200 OK` — **automatically caught & screenshotted by Flow 9**. |
| `BUG-012` / `BUG-API-023` | Cross-App / Backend | **Critical** | Front-Desk Kiosk logs check-ins to `activities` table while `GET /api/me/attendance` queries the empty `attendances` table — Member attendance history is always blank. |
| `BUG-007` | Security / Auth | **Critical** | Member PWA Sign Out clears local storage without revoking the Sanctum Bearer token on the backend (`GET /api/me` continues returning `200 OK` post-logout). |
| `BUG-020` / `BUG-API-022` | Backend Validation | **High** | `POST /api/packages` accepts negative prices (e.g. `-50`) and saves them directly to the database without server-side validation. |
| `BUG-004` / `BUG-API-008` | Backend Stability | **High** | Missing SMTP configuration triggers unhandled `HTTP 500` errors leaking raw Laravel stack traces on password reset & registration flows. |

---

## How to Run Locally

### 1. Run the Unified Selenium E2E Suite
**Prerequisites:** Java 17+ and Apache Maven 3.8+ (ChromeDriver / EdgeDriver auto-managed by Selenium Manager).

```bash
cd 02-Web-Automation

# Run all 10 E2E flows on Chrome (default)
mvn clean test

# Run cross-browser on Microsoft Edge
mvn clean test -Dbrowser=edge
```

After execution, open `02-Web-Automation/test-output/ResultsReport.html` in any browser to inspect pass/fail metrics, execution timeline, and embedded Base64 failure screenshots.

### 2. Run the Postman REST API Collections
1. Open **Postman** and import the unified suite (`03-API-Testing/Team3_LaraGym_Unified_API_Suite.postman_collection.json` + `Team3_LaraGym_Unified_Staging.postman_environment.json`) — or import any individual member's folder.
2. Select **LaraGym Team 3 — Unified Staging Environment** in the top-right dropdown.
3. Click **Run Collection** (or run any single member folder) — authentication tokens are chained automatically via test scripts, and cleanup requests restore Staging data at the end.

---

<p align="center">
  <strong>Release Verdict: CONDITIONAL GO</strong> — Resolve P1 Profile Persistence, Kiosk Attendance Sync, Token Revocation &amp; Negative Package Pricing defects before production launch.
</p>
