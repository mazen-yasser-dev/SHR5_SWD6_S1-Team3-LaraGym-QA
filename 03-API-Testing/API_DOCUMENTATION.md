# LaraGym REST API Documentation
**Project:** LaraGym — Gym Management System & Member PWA  

---

## 1. Environment & Global Configuration

### Base URLs
| Environment | Base URL |
|---|---|
| **Staging (Custom Domain)** | `https://api.mazenyasser.me/api` |
| **Staging (Heroku Direct)** | `https://laragym-depi-team3-d1e6e3cd2e67.herokuapp.com/api` |
| **Local Development** | `http://127.0.0.1:8000/api` |

### Authentication (Laravel Sanctum Bearer Token)
Protected endpoints require a Bearer token obtained from `POST /api/auth/login`.

```http
Accept: application/json
Content-Type: application/json
Authorization: Bearer <access_token>
```

> For file upload endpoints (`POST /api/users/{user}/avatar`), use `Content-Type: multipart/form-data`.

### Access Levels
- **Public:** No authentication token required.
- **Authenticated (`auth:sanctum`):** Requires a valid Bearer token (Admin or Member).
- **Admin Only (`auth:sanctum` + `admin`):** Requires a valid Bearer token for an Administrator account (`is_admin = true`).

### Standard Error Responses
| HTTP Status | Meaning |
|---|---|
| `400 Bad Request` | Request could not be processed |
| `401 Unauthorized` | Missing/invalid token or invalid credentials |
| `403 Forbidden` | Authenticated user lacks required role permissions |
| `404 Not Found` | Requested resource ID does not exist |
| `422 Unprocessable Entity` | Input validation error |

### Pagination & Query Filtering
Paginated list endpoints accept:
- `?page=1` — Page number (default: `1`)
- `?per_page=15` — Items per page (default: `15`)
- `?filter[field]=value` — Resource-specific filters listed under each endpoint.

### Staging Test Accounts
- **Admin:** `admin@admin.com` / `password`
- **Members:** `member2@example.com` – `member10@example.com` / `password`

---

## 2. Quick Endpoint Index

| Group | Method | Endpoint | Access Level |
|---|---|---|---|
| **Auth** | `POST` | `/auth/register` | Public |
| **Auth** | `POST` | `/auth/login` | Public |
| **Auth** | `POST` | `/auth/logout` | Authenticated |
| **Auth** | `POST` | `/auth/refresh` | Authenticated |
| **Auth** | `POST` | `/auth/forgot` | Public |
| **Auth** | `POST` | `/auth/reset` | Public |
| **Auth** | `POST` | `/auth/verify/{id}/{hash}` | Public (Signed) |
| **Auth** | `POST` | `/auth/resend` | Public |
| **Member** | `GET` | `/me` | Authenticated |
| **Member** | `PUT` | `/me` | Authenticated |
| **Member** | `PUT` | `/me/password` | Authenticated |
| **Member** | `GET` | `/me/subscriptions` | Authenticated |
| **Member** | `GET` | `/me/attendance` | Authenticated |
| **Branches** | `GET` | `/branches` | Authenticated |
| **Branches** | `POST` / `GET` / `PUT` / `DELETE` | `/branches`, `/branches/{branch}` | Admin Only |
| **Stats** | `GET` | `/stats/subscriptions` | Admin Only |
| **Stats** | `GET` | `/stats/services` | Admin Only |
| **Stats** | `GET` | `/stats/members` | Admin Only |
| **Stats** | `GET` | `/stats/packages` | Admin Only |
| **Cycles** | `GET` / `POST` / `GET` / `PUT` / `DELETE` | `/cycles`, `/cycles/{cycle}` | Admin Only |
| **Services** | `GET` / `POST` / `GET` / `PUT` / `DELETE` | `/services`, `/services/{service}` | Admin Only |
| **Packages** | `GET` / `POST` / `GET` / `PUT` / `DELETE` | `/packages`, `/packages/{package}` | Admin Only |
| **Users** | `GET` / `POST` / `GET` / `PUT` / `DELETE` | `/users`, `/users/{user}` | Admin Only |
| **Users** | `GET` / `POST` | `/users/{user}/branches` | Admin Only |
| **Users** | `POST` | `/users/{user}/avatar` | Admin Only |
| **Subscriptions** | `GET` / `POST` / `GET` / `PUT` / `DELETE` | `/subscriptions`, `/subscriptions/{subscription}` | Admin Only |
| **Activities** | `GET` / `POST` / `GET` / `PUT` / `DELETE` | `/activities`, `/activities/{activity}` | Admin Only |

---

## 3. Endpoints Reference

---

### Module 1: Authentication (`/api/auth`)

#### 1.1 Register — `POST /api/auth/register`
- **Access:** Public
- **Request Body:**
  ```json
  {
    "name": "Jane Doe",
    "email": "jane@example.com",
    "password": "password123",
    "password_confirmation": "password123"
  }
  ```
- **Response (`201 Created`):**
  ```json
  {
    "success": true
  }
  ```

#### 1.2 Login — `POST /api/auth/login`
- **Access:** Public
- **Request Body:**
  ```json
  {
    "email": "admin@admin.com",
    "password": "password"
  }
  ```
- **Response (`200 OK`):**
  ```json
  {
    "success": true,
    "token_type": "Bearer",
    "access_token": "1|xxxxxxxxxxxxxxxxxxxxxxxxxxxx",
    "user": {
      "id": 1,
      "name": "Admin",
      "email": "admin@admin.com",
      "is_admin": true,
      "status": "active",
      "account_number": "000000000001",
      "initial": "AA"
    }
  }
  ```

#### 1.3 Logout — `POST /api/auth/logout`
- **Access:** Authenticated
- **Response (`200 OK`):** `{"success": true}`

#### 1.4 Refresh Token — `POST /api/auth/refresh`
- **Access:** Authenticated
- **Response (`200 OK`):**
  ```json
  {
    "success": true,
    "token_type": "Bearer",
    "access_token": "2|yyyyyyyyyyyyyyyyyyyyyyyyyyyy"
  }
  ```

#### 1.5 Forgot Password — `POST /api/auth/forgot`
- **Access:** Public
- **Request Body:**
  ```json
  {
    "email": "member2@example.com"
  }
  ```
- **Response (`200 OK`):** `{"success": true}`

#### 1.6 Reset Password — `POST /api/auth/reset`
- **Access:** Public
- **Request Body:**
  ```json
  {
    "token": "<reset_token>",
    "email": "member2@example.com",
    "password": "newpassword123",
    "password_confirmation": "newpassword123"
  }
  ```
- **Response (`200 OK`):** `{"success": true}`

#### 1.7 Email Verification — `POST /api/auth/verify/{id}/{hash}` & `POST /api/auth/resend`
- `POST /api/auth/verify/{id}/{hash}`: Verifies a signed email verification link.
- `POST /api/auth/resend`: Body `{"email": "user@example.com"}` — resends verification notification.

---

### Module 2: Member Self-Service (`/api/me`)

#### 2.1 Get Own Profile — `GET /api/me`
- **Access:** Authenticated
- **Response (`200 OK`):** Authenticated user object including `profile` and `branches`.

#### 2.2 Update Own Profile — `PUT /api/me`
- **Access:** Authenticated
- **Request Body:**
  ```json
  {
    "contact_number": "+201000000000",
    "address": "123 Nile Street",
    "city": "Cairo",
    "state": "Cairo",
    "country": "Egypt",
    "postcode": "11511"
  }
  ```
- **Response (`200 OK`):** Updated user object including `profile` and `branches`.

#### 2.3 Update Own Password — `PUT /api/me/password`
- **Access:** Authenticated
- **Request Body:**
  ```json
  {
    "current_password": "password",
    "password": "newpassword123",
    "password_confirmation": "newpassword123"
  }
  ```
- **Response (`200 OK`):** `{"message": "Password updated successfully."}`

#### 2.4 Get Own Subscriptions — `GET /api/me/subscriptions`
- **Access:** Authenticated
- **Query Params:** `?page=1&per_page=15`
- **Response (`200 OK`):** Paginated list of subscriptions for the authenticated member (includes `package`, `package.cycle`, `package.services`).

#### 2.5 Get Own Attendance — `GET /api/me/attendance`
- **Access:** Authenticated
- **Query Params:** `?month=YYYY-MM&page=1&per_page=15`
- **Response (`200 OK`):** Paginated attendance records for the authenticated member (includes `branch`).

---

### Module 3: Dashboard Statistics (`/api/stats`) — Admin Only

| Method | Endpoint | Description | Sample Response |
|---|---|---|---|
| `GET` | `/api/stats/subscriptions` | Total active subscriptions count | `5` |
| `GET` | `/api/stats/services` | Total active services count | `4` |
| `GET` | `/api/stats/members` | Total members count | `9` |
| `GET` | `/api/stats/packages` | Total active packages count | `12` |

---

### Module 4: Billing Cycles (`/api/cycles`) — Admin Only

| Method | Endpoint | Query / Body Parameters |
|---|---|---|
| `GET` | `/api/cycles` | Query: `filter[name]`, `filter[status]`, `page`, `per_page` |
| `POST` | `/api/cycles` | Body: `name`, `num_days`, `status` (`active\|inactive\|deleted`), `description` |
| `GET` | `/api/cycles/{cycle}` | Path param: `{cycle}` (ID) |
| `PUT` | `/api/cycles/{cycle}` | Body: `name`, `num_days`, `status`, `description` |
| `DELETE` | `/api/cycles/{cycle}` | Path param: `{cycle}` (ID) |

- **Sample Request (`POST /api/cycles`):**
  ```json
  {
    "name": "Quarterly",
    "num_days": 90,
    "status": "active",
    "description": "Billed every 3 months"
  }
  ```

---

### Module 5: Gym Services (`/api/services`) — Admin Only

| Method | Endpoint | Query / Body Parameters |
|---|---|---|
| `GET` | `/api/services` | Query: `filter[name]`, `filter[status]`, `page`, `per_page` |
| `POST` | `/api/services` | Body: `name`, `status` (`active\|inactive\|deleted`), `description` |
| `GET` | `/api/services/{service}` | Path param: `{service}` (ID) |
| `PUT` | `/api/services/{service}` | Body: `name`, `status`, `description` |
| `DELETE` | `/api/services/{service}` | Path param: `{service}` (ID) |

- **Sample Request (`POST /api/services`):**
  ```json
  {
    "name": "Sauna",
    "status": "active",
    "description": "Access to steam and sauna room"
  }
  ```

---

### Module 6: Gym Branches (`/api/branches`)

| Method | Endpoint | Access Level | Query / Body Parameters |
|---|---|---|---|
| `GET` | `/api/branches` | Authenticated | Query: `filter[name]`, `filter[status]`, `page`, `per_page` |
| `POST` | `/api/branches` | Admin Only | Body: `name`, `status` (`active\|inactive\|deleted`), `description` |
| `GET` | `/api/branches/{branch}` | Admin Only | Path param: `{branch}` (ID) |
| `PUT` | `/api/branches/{branch}` | Admin Only | Body: `name`, `status`, `description` |
| `DELETE` | `/api/branches/{branch}` | Admin Only | Path param: `{branch}` (ID) |

- **Sample Request (`POST /api/branches`):**
  ```json
  {
    "name": "Maadi Branch",
    "status": "active",
    "description": "South Cairo branch"
  }
  ```

---

### Module 7: Membership Packages (`/api/packages`) — Admin Only

| Method | Endpoint | Query / Body Parameters |
|---|---|---|
| `GET` | `/api/packages` | Query: `filter[name]`, `filter[status]`, `page`, `per_page` |
| `POST` | `/api/packages` | Body: `name`, `amount`, `status`, `cycle_id`, `services` (array of service IDs) |
| `GET` | `/api/packages/{package}` | Path param: `{package}` (ID) |
| `PUT` | `/api/packages/{package}` | Body: `name`, `amount`, `status`, `cycle_id`, `services` |
| `DELETE` | `/api/packages/{package}` | Path param: `{package}` (ID) |

- **Sample Request (`POST /api/packages`):**
  ```json
  {
    "name": "Gold Monthly",
    "amount": 500,
    "status": "active",
    "cycle_id": 2,
    "services": [1, 2, 3]
  }
  ```

---

### Module 8: Member Management (`/api/users`) — Admin Only

| Method | Endpoint | Query / Body Parameters |
|---|---|---|
| `GET` | `/api/users` | Query: `filter[name]`, `filter[email]`, `page`, `per_page` |
| `POST` | `/api/users` | Body: `name`, `email`, `password`, `password_confirmation` |
| `GET` | `/api/users/{user}` | Path param: `{user}` (ID) |
| `PUT` | `/api/users/{user}` | Body: `name`, `email`, `password`, `password_confirmation`, `contact_number`, `address`, `city`, `state`, `country`, `postcode`, `newsletter` |
| `DELETE` | `/api/users/{user}` | Path param: `{user}` (ID) |
| `GET` | `/api/users/{user}/branches` | Path param: `{user}` (ID) — lists assigned branches |
| `POST` | `/api/users/{user}/branches` | Body: `branches` (array of branch IDs, e.g., `[1, 2]`) |
| `POST` | `/api/users/{user}/avatar` | Form-data: `avatar` (image file: `jpeg`, `png`, `jpg`, max 10MB) |

---

### Module 9: Subscriptions (`/api/subscriptions`) — Admin Only

| Method | Endpoint | Query / Body Parameters |
|---|---|---|
| `GET` | `/api/subscriptions` | Query: `user_id` OR `filter[package_id]`, `filter[user_id]`, `filter[status]`, `page`, `per_page` |
| `POST` | `/api/subscriptions` | Body: `user_id`, `package_id`, `interval` |
| `GET` | `/api/subscriptions/{subscription}` | Path param: `{subscription}` (ID) |
| `PUT` | `/api/subscriptions/{subscription}` | Body: `status` (`active\|inactive\|expired\|suspended\|cancelled`), `expires_at`, `package_id`, `interval`, `user_id` |
| `DELETE` | `/api/subscriptions/{subscription}` | Path param: `{subscription}` (ID) |

- **Sample Request (`POST /api/subscriptions`):**
  ```json
  {
    "user_id": 2,
    "package_id": 4,
    "interval": 2
  }
  ```
- **Sample Request (`PUT /api/subscriptions/{subscription}`):**
  ```json
  {
    "status": "suspended"
  }
  ```

---

### Module 10: System Activities (`/api/activities`) — Admin Only

| Method | Endpoint | Query / Body Parameters |
|---|---|---|
| `GET` | `/api/activities` | Query: `filter[entity_id]`, `filter[type]`, `filter[entity]` (e.g., `user`), `page`, `per_page` |
| `POST` | `/api/activities` | Body: `entity_id`, `type`, `description` |
| `GET` | `/api/activities/{activity}` | Path param: `{activity}` (ID) |
| `PUT` | `/api/activities/{activity}` | Body: `entity_id`, `type`, `description` |
| `DELETE` | `/api/activities/{activity}` | Path param: `{activity}` (ID) |

- **Sample Request (`POST /api/activities`):**
  ```json
  {
    "entity_id": 2,
    "type": "attendance",
    "description": "User 2 : Member 2 has logged in"
  }
  ```
