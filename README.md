# Medigogo_BackEnd

Medigogo 백앤드 – patient-centric healthcare REST API built with Node.js and Express.

## Features

- **Patients** – CRUD for patient demographics (name, DOB, gender, phone, blood type, email, address)
- **Appointments** – CRUD + `PATCH /:id/status` lifecycle (`scheduled → confirmed → completed / cancelled / no_show`); filterable by `?status=`
- **Medical Records** – CRUD for visit history (diagnosis, treatment, notes)
- **Prescriptions** – CRUD + `PATCH /:id/status` lifecycle (`issued → dispensed / expired / cancelled`); records `dispensedAt` timestamp on dispense; filterable by `?status=`

## Security

Global rate limiter (`express-rate-limit`, 200 req/min/IP) applied before all routes. Patient IDs are kept out of query strings — patient-scoped sub-resources use nested path routes to avoid leaking PHI into server logs or browser history.

## Getting Started

```bash
npm install
npm start          # production server on port 3000
npm run dev        # auto-restart on file change
```

## API Reference

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/patients` | List all patients |
| POST | `/api/patients` | Create patient (`firstName`, `lastName` required) |
| GET | `/api/patients/:id` | Get patient |
| PUT | `/api/patients/:id` | Update patient |
| DELETE | `/api/patients/:id` | Delete patient |
| GET | `/api/patients/:id/appointments` | List patient's appointments |
| GET | `/api/patients/:id/records` | List patient's medical records |
| GET | `/api/patients/:id/prescriptions` | List patient's prescriptions |
| GET | `/api/appointments[?status=]` | List appointments |
| POST | `/api/appointments` | Create appointment (`patientId`, `doctorName`, `appointmentDate` required) |
| GET | `/api/appointments/:id` | Get appointment |
| PUT | `/api/appointments/:id` | Update appointment |
| PATCH | `/api/appointments/:id/status` | Update appointment status |
| DELETE | `/api/appointments/:id` | Delete appointment |
| GET | `/api/records` | List medical records |
| POST | `/api/records` | Create record (`patientId` required) |
| GET | `/api/records/:id` | Get record |
| PUT | `/api/records/:id` | Update record |
| DELETE | `/api/records/:id` | Delete record |
| GET | `/api/prescriptions[?status=]` | List prescriptions |
| POST | `/api/prescriptions` | Create prescription (`patientId`, `doctorName` required) |
| GET | `/api/prescriptions/:id` | Get prescription |
| PUT | `/api/prescriptions/:id` | Update prescription |
| PATCH | `/api/prescriptions/:id/status` | Update prescription status |
| DELETE | `/api/prescriptions/:id` | Delete prescription |
| GET | `/api/health` | Health check |

## Tests

```bash
npm test
```

62 Jest + Supertest tests covering CRUD, status transitions, `400` validation, `404` not-found, and nested route filtering across all four modules.
