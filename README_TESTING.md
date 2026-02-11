# Testing Guide - Auth & User Microservice

## Prerequisites

- Postman installed
- Application running on `http://localhost:8080`
- PostgreSQL database running

## Quick Start

### 1. Import Postman Collection

1. Open Postman
2. Click **Import**
3. Select `Auth-User-Microservice.postman_collection.json`
4. Select **Auth Microservice - Local** environment

### 2. Default Credentials

**Admin User:**
- Email: `admin@authservice.com`
- Password: `Admin123`

**Test User:** (create via Register endpoint)
- Email: `juan@example.com`
- Password: `Password123`

## Manual Testing Workflow

### Step 1: Verify Service is Running
**Request:** Health Check  
**Expected:** `"Auth Service is running"`

### Step 2: Get Admin Token
**Request:** Login Admin  
**Action:** Copy the `token` from response  
**Paste to:** Environment variable `admin_token`

### Step 3: Create Test User
**Request:** Register User  
**Action:** Copy `token` → `auth_token` and `id` → `user_id` in environment

### Step 4: Test Protected Endpoints
**Request:** Get All Users  
**Expected:** Array with 2 users (admin + juan)

### Step 5: Test Admin Operations
**Request:** Toggle User Status (uses `admin_token`)  
**Expected:** User `enabled` changes from `true` to `false`

**Request:** Delete User (uses `admin_token`)  
**Expected:** `"User deleted successfully"`

## Expected HTTP Status Codes

- `200 OK` - Successful GET/PUT/DELETE
- `201 Created` - Successful registration
- `401 Unauthorized` - Missing/invalid token
- `403 Forbidden` - Insufficient permissions
- `409 Conflict` - Duplicate email

## Notes

- Manually copy tokens from responses to environment variables
- Tokens expire after 24 hours (re-login if needed)
- Admin operations require `admin_token`
- Regular users cannot access admin endpoints