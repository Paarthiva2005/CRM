# CRED CRM Super Admin — Sign In API integration

Checked on 28 Dec 2026 against the running backend (re-checked after the backend computer's Wi-Fi address changed).

## 1. Backend base URL

| Where the frontend runs | Base URL |
|---|---|
| Same computer as the backend | `http://localhost:8088` |
| Another computer on the same Wi-Fi | `http://192.168.0.6:8088` (the backend computer's current Wi-Fi address; it changes when that computer joins another network or reconnects, so check it with `ipconfig` if calls stop working) |

All endpoints start with `/api`. For the frontend `.env`:

```
VITE_DATA_SOURCE=api
VITE_API_BASE_URL=http://localhost:8088/api
```

From another computer, use `VITE_API_BASE_URL=http://192.168.0.6:8088/api` instead.
With either base URL, the frontend's planned `POST /auth/login` path works as-is.

## 2. Sign In endpoint

`POST /api/auth/login` (open, no token needed)

## 3. Request body

```json
{
  "email": "admin@example.com",
  "password": "your-password"
}
```

- Header: `Content-Type: application/json`
- The email is trimmed and not case-sensitive.

## 4. Success response: `200 OK`

```json
{
  "success": true,
  "statusCode": 200,
  "message": "Signed in successfully.",
  "data": {
    "authenticated": true,
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "email": "admin@example.com",
    "name": "Super Admin"
  }
}
```

This matches the frontend's existing `LoginResponse` type. `data` just has three extra fields: `token`, `email` and `name`.

## 5. Error responses

Every error from login has the same shape: `{ success: false, statusCode, message, data: null }`.

| Status | When | `message` |
|---|---|---|
| `400` | Email is empty or missing | `Email is required` |
| `400` | Password is empty or missing | `Password is required` |
| `400` | Body is missing or not valid JSON | `Request body is missing or invalid.` |
| `401` | Wrong email or password | `Invalid email or password.` |

Example of a `401`:

```json
{ "success": false, "statusCode": 401, "message": "Invalid email or password.", "data": null }
```

These come back as HTTP error statuses, so Axios **throws** them. They never arrive as a `200` with `success: false`. Note that `shared/api/errors.ts` turns every `401` into "Please sign in again." and calls `onUnauthorized`. For the login form, show the server's `message` instead.

## 6. Authentication mechanism: JWT (Bearer token)

- No cookies or sessions: the backend is stateless.
- Send the token on every other request:
  ```
  Authorization: Bearer <data.token>
  ```
  This is what `getAccessToken` in `shared/api/client.ts` is for.
- No token, or a wrong or expired token: `401` with an **empty body** on every protected endpoint.

## 7. Token expiration and refresh

- Tokens last **1 hour** (`JWT_EXPIRATION_MS=3600000`).
- There's **no refresh token**. When any request returns `401`, send the user back to `/login` to sign in again (`onUnauthorized`).

## 8. Logout and current user

- **Logout:** there's no backend endpoint. Logging out means the frontend deletes its stored token (`endSession`). The old token keeps working until it expires (at most 1 hour).
- **Current user:** there's no endpoint yet. The login reply has `email` and `name` to show in the header. A `GET /api/auth/me` endpoint can be added if needed.

## 9. Test login credentials

The Super Admin account comes from the backend's `.env` (`SUPER_ADMIN_EMAIL` and `SUPER_ADMIN_PASSWORD`). The backend owner shares these privately, never in this document, a chat or git.

## 10. Swagger / Postman

- Swagger (OpenAPI 3): `openapi.json` in the backend project root. It covers login, the 8 sidebar GET endpoints and `POST /api/tenants`, and lists both base URLs (localhost and the Wi-Fi address) under **Servers**.
- Postman: **Import → File → openapi.json** creates the collection.
- `api-requests.http` (IntelliJ) is for the backend owner only. It holds their real login, so it isn't shared.

## APIs available after sign in

Send `Authorization: Bearer <token>` on each one. Without it they reply `401`. There's one GET per sidebar page:

| Sidebar page | Endpoint |
|---|---|
| Dashboard | `GET /api/dashboard` |
| Tenants | `GET /api/tenants` |
| Demos | `GET /api/demos` |
| Subscriptions | `GET /api/subscriptions` |
| Plans & Pricing | `GET /api/plans` |
| Renewals | `GET /api/renewals` |
| Billing & Invoices | `GET /api/billing/invoices` |
| Audit Logs | `GET /api/activity-logs` |

Plus one endpoint that saves data:

| Page | Endpoint |
|---|---|
| Tenants → Add Tenant | `POST /api/tenants` (see below) |

There's no edit or delete yet, and no get-one-by-id. Each reply has the same field names as the frontend's mock data for that page. See `openapi.json` for the exact fields.

**No sample data in the backend.** Each page reads its own database table, and nothing is added at startup. Until rows are added, the lists come back empty (`[]`) and the Dashboard counts are 0. For example, `GET /api/demos` returns `{"asOfDate":"2026-12-25","demos":[]}`. Keep the frontend in mock mode to see its sample rows.

## Add a tenant: `POST /api/tenants`

Send the Add Tenant form's fields, with `Authorization: Bearer <token>` and `Content-Type: application/json`:

```json
{
  "name": "Shivam Loans",
  "owner": "Mira Shah",
  "wallet": 0,
  "status": "Active",
  "offer": { "plan": "Basic", "cycle": "Monthly", "base": 499, "tax": 89.82 },
  "details": {
    "contact": "Deepak Kumar", "mobile": "9876548021", "dialCode": "+91",
    "email": "contact@shivamloans.com", "gstin": "10ABCDE1234F1Z5",
    "city": "Gaya", "region": "Bihar", "address": "Station Road, Gaya", "apiAccess": false
  }
}
```

- `offer` is one of the frontend's 5 `offers`, sent as it is.
- `status` is `Active`, `Inactive` or `Pending Approval / On Hold`.
- The logo isn't sent. File upload isn't supported yet.
- Don't send `id`, `digits`, `used`, `seats`, `remark` or `days`. The backend fills them in, the same way mock mode did: the id comes from the database (`TEN-1`, `TEN-2`…), `digits` is the last 4 digits of the mobile, `used` is 0, `seats` is 1, `remark` is `"New tenant"`, and `days` is 7 for Free Trial, otherwise 0.

**Success:** `201 Created` with the new tenant, in the same shape as one row of `GET /api/tenants`. The GSTIN is saved in capital letters.

**A subscription is created automatically.** The plan chosen on the form becomes the tenant's first subscription, so it shows on the Subscriptions page (`GET /api/subscriptions`) and in the Dashboard's Active Subscriptions card:

| Plan and tenant status | Subscription `status` / `kind` | `cycle` | `paid` | `gateway` | Ends |
|---|---|---|---|---|---|
| Free Trial | `Trial active` / `Trial` | `7-day trial` | 0 | `No charge` | start + 6 days |
| Paid plan, tenant `Active` | `Active` / `New` | `Monthly` or `Yearly` | base + tax | `Razorpay` | Monthly: start + 29 days · Yearly: start + 1 year − 1 day |
| Paid plan, tenant `Inactive` or on hold | `Pending` / `New` | `Monthly` or `Yearly` | 0 | `Razorpay` | the same as above |

Other values: the id is the next free `SUB-1001`, `SUB-1002`…; `tenantId` is the new tenant's id (`TEN-1`); `businessName` and `owner` come from the tenant; `inclGst` is base + tax; `credit` is 0; `startDate` is today; `gatewayPlanId` is the matching plan on Plans & Pricing (`PLN-001` Free Trial, `PLN-002`/`003` Basic, `PLN-004`/`005` Premium, `PLN-006`/`007` Professional, Monthly/Yearly); `referenceId` is the tenant number, e.g. `#0000001`. The tenant and its subscription are saved together, so if one fails, neither is saved.

**Errors:**

| Status | When | `message` (example) |
|---|---|---|
| `400` | A field is missing or wrong | `Enter a 10-digit mobile number.` / `Contact details are required` / `Wallet must be 0 or more` |
| `400` | Body is missing or not JSON | `Request body is missing or invalid.` |
| `401` | No token, or a wrong or expired token | (empty body) |

400 errors use the usual shape, `{ "success": false, "statusCode": 400, "message": "...", "data": null }`. Only the first problem found is reported.

**Frontend change needed:** see "Frontend changes needed for API mode" at the end.

## Renewals: `GET /api/renewals`

Renewals aren't stored or added by hand. Each time the page loads, the backend lists every subscription that **ends within the next 10 days** (counted from the date the plan was bought), soonest first.

- **Shown:** subscriptions with status `Active` or `Trial active` whose end date is from today up to today + 10 days.
- **Not shown:** ones with 11 or more days left, ones that already ended, and `Pending` or `Expired` ones.
- Because every new tenant gets a subscription (see above), tenants appear here automatically: a Free Trial straight away (it ends after 7 days), and a Monthly plan from 19 days after purchase (10 days before its 30-day end).

Reply example (today = 29 Dec 2026):

```json
{
  "asOfDate": "29 Dec 2026",
  "windowLabel": "29 Dec 2026 – 08 Jan 2027",
  "items": [
    { "id": "REN-1001", "tenantId": "TEN-1", "businessName": "Naveen Enterprises", "referenceId": "#0000001",
      "plan": "Free Trial", "cycle": "7 days", "expiryDate": "2027-01-04", "daysLeft": 6,
      "inclGst": 0.00, "reminderStatus": "Not notified" }
  ]
}
```

- `id` is the subscription id with `REN-` in place of `SUB-` (`SUB-1001` becomes `REN-1001`).
- `daysLeft` is the number of days from today to `expiryDate` (0 = today).
- `cycle` is `Monthly`, `Yearly` or `7 days`.
- `reminderStatus` is always `Not notified` for now, and `lastReminderChannel` and `lastReminderTime` are left out, because sending reminders isn't built yet.

## Schedule a demo: `POST /api/demos`

Send only what the Schedule Demo form asks for. The backend looks up the tenant and fills in the rest.

```json
{
  "tenantId": "TEN-1",
  "date": "2026-12-30",
  "time": "03:00 PM",
  "contactName": "",
  "phone": "",
  "assignedTo": "Mira Shah",
  "remarks": ""
}
```

- Required: `tenantId`, `date` (YYYY-MM-DD), `time`, `assignedTo`.
- Optional: an empty `contactName` uses the tenant's contact, an empty `phone` uses the tenant's mobile, and empty `remarks` becomes "Product walkthrough scheduled".
- Reply: **`201 Created`** with the saved demo (`DEM-1001`, `DEM-1002`, ...), status `Booked` and intent `Pending Demo`.
- Errors: `400` with a message such as "Choose a demo date.", or `404` "Tenant not found.".
- `GET /api/demos` now returns today as `asOfDate`, so the Today and Upcoming counts are correct. The Dashboard "Demos" card counts the new demo straight away.

## Generate an invoice: `POST /api/billing/invoices`

```json
{ "tenantId": "TEN-1", "plan": "Premium", "cycle": "Monthly", "status": "Unpaid" }
```

- Required: `tenantId`, `plan` (`Basic`, `Premium` or `Professional`) and `cycle` (`Monthly` or `Yearly`). `status` is optional and is `Unpaid` when left out.
- The backend fills in:

| Field | Value |
|---|---|
| `id` | `INV-1001`, `INV-1002`, ... |
| `invoiceNumber` | `CRD-2026-27-01` (financial year, then the number) |
| `baseAmount` | Basic 499 / 4990, Premium 999 / 9990, Professional 1499 / 14990 (Monthly / Yearly), the same as the form |
| `gstAmount`, `totalAmount` | 18% GST, and base + GST |
| `invoiceDate` | today |
| `businessName`, `accountId`, `gstin` | from the tenant (GSTIN masked, e.g. `29••••••••••1Z5`) |

- Reply: **`201 Created`** with the saved invoice.
- Errors: `400` (for example "Plan must be Basic, Premium or Professional."), or `404` "Tenant not found.".
- The Billing KPI cards (Total invoiced, Amount paid, Outstanding, GST collected) are worked out by the page from `GET /api/billing/invoices`, so they include saved invoices after a reload.

## Mark as Paid: `PATCH /api/billing/invoices/{id}/status`

```
PATCH /api/billing/invoices/INV-1001/status
{ "status": "Paid" }
```

- `status` must be `Paid`, `Unpaid` or `Overdue`.
- Reply: **`200 OK`** with the changed invoice.
- Errors: `400` for a wrong status, or `404` "Invoice not found.".

## CORS

- Allowed frontend address: **`http://localhost:5173`** (Vite's default).
- Allowed methods: GET, POST, PUT, PATCH, DELETE, OPTIONS. Allowed headers: `Authorization`, `Content-Type`.
- Tested: the browser preflight for login and the Dashboard returns `200` with `Access-Control-Allow-Origin: http://localhost:5173`, through both `localhost:8088` and `192.168.0.6:8088`.
- From another computer, the browser's origin is still `http://localhost:5173` if the frontend is opened at that address there, so it's allowed. Opening the frontend at an IP address (e.g. `http://192.168.0.x:5173`) is a different origin and needs adding as shown below.
- Any other address is refused (`403`), for example `http://localhost:5174`, which Vite picks when 5173 is busy. To add one, set this in the backend `.env` and restart the backend:
  ```
  CORS_ALLOWED_ORIGINS=http://localhost:5173,http://localhost:5174
  ```

## Frontend changes needed for API mode

Checked against frontend commit `102d9a7`. Login and the sidebar GETs are already connected.

### 1. Dashboard "All Tenants" table is empty after a reload

**Cause:** the tenant list request is switched **off** in API mode:

```tsx
useTenantAccounts({ enabled: env.VITE_DATA_SOURCE !== 'api' });
```

`enabled` is `false` in API mode, so `GET /api/tenants` is never sent from the Dashboard. The KPI cards still work because they come from `GET /api/dashboard`. The table only fills in if the Tenants page was opened first and left the list in the cache, which is why a reload empties it.

**Fix:** turn the request on, in **2 files**:

`src/features/dashboard/TenantTable.tsx`
```diff
-  const { data: accountList } = useTenantAccounts({ enabled: env.VITE_DATA_SOURCE !== 'api' });
+  const { data: accountList } = useTenantAccounts();
```

`src/features/dashboard/DashboardPage.tsx` (used by the CSV export)
```diff
-  const { data: apiTenants } = useTenantAccounts({ enabled: env.VITE_DATA_SOURCE !== 'api' });
+  const { data: apiTenants } = useTenantAccounts();
```

The backend needs no change: `GET /api/tenants` already returns every tenant, newest first.

### 2. Add Tenant form

`AddTenantPage.tsx` stops in API mode with "POST /tenants API is missing". Send the body described in "Add a tenant" above with `apiClient.post('/tenants', body)`, then refresh the `tenant-accounts`, `dashboard`, `subscriptions` and `renewals` queries.

### 3. Schedule Demo, Generate Invoice and Mark as Paid are lost after a reload

**Cause:** `useDemos.ts` (`scheduleDemo`) and `useBilling.ts` (`createInvoice`, `updateStatus`) only change the browser's cached copy (`setQueryData`). Nothing is sent to the backend, so a reload loads the list again without them.

**Fix:** in API mode, send each one to the backend, then reload the list:

| Action | File and function | Call |
|---|---|---|
| Schedule Demo | `demos/useDemos.ts`, `scheduleDemo` | `apiClient.post('/demos', { tenantId, date, time, contactName, phone, assignedTo, remarks })` |
| Generate Invoice | `billing/useBilling.ts`, `createInvoice` | `apiClient.post('/billing/invoices', { tenantId, plan, cycle, status })` |
| Mark as Paid | `billing/useBilling.ts`, `updateStatus` | `apiClient.patch(`/billing/invoices/${invoiceId}/status`, { status })` |

After each call succeeds, refresh the queries: `['demos']` and `['dashboard']` for a demo, `['billing']` for an invoice (`client.invalidateQueries({ queryKey: [...] })`).
