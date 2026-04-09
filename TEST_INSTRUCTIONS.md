# Testing Instructions for Static Resource Fix

## Prerequisites
1. Java 8 installed
2. Maven installed (or use your IDE's build tools)
3. Application was previously running on port 8080

## Steps to Test

### 1. Rebuild the Application
Since we modified `WebMvcConfiguration.java`, you need to rebuild:

**Using Maven:**
```bash
mvn clean compile
```

**Using IDE (IntelliJ IDEA):**
- Build → Rebuild Project
- Or use Ctrl+F9 (Windows/Linux) or Cmd+F9 (Mac)

### 2. Start the Application
**Using Maven:**
```bash
mvn spring-boot:run
```

**Using IDE:**
- Run `BinApplication.java` as a Spring Boot application

### 3. Verify the Fix

#### Test 1: Root Path (Should now work)
Open browser and navigate to:
```
http://localhost:8080/
```
**Expected Result:** You should see the enhanced frontend page titled "Lj Bin Management"

#### Test 2: Swagger UI (Should still work)
Open browser and navigate to:
```
http://localhost:8080/doc.html
```
**Expected Result:** Swagger/Knife4j documentation interface

#### Test 3: Direct access to index.html
Open browser and navigate to:
```
http://localhost:8080/index.html
```
**Expected Result:** Same as root path - the enhanced frontend page

#### Test 4: API Endpoints (Should still work)
Test a simple API endpoint:
```
http://localhost:8080/user/login
```
**Expected Result:** Should return a response (might be error without proper credentials, but should not be 404)

### 4. Check Application Logs
Look for these log messages during startup:
```
开始设置静态资源映射
静态资源映射设置完成: Swagger/Knife4j resources configured
视图控制器配置完成: / -> forward:/index.html
Configuring CORS with allowed origins: [http://localhost:*, http://127.0.0.1:*]
```

### 5. Additional Verification

#### Check static resources are served:
```
http://localhost:8080/  (should serve index.html)
```

#### Check that interceptor still works:
Try accessing a protected endpoint without token:
```
http://localhost:8080/user/  (any user endpoint)
```
**Expected:** Should be intercepted by JWT interceptor

## Troubleshooting

### If `/` still returns 404:
1. Check that `index.html` exists in `src/main/resources/static/`
2. Verify the application compiled successfully
3. Check application logs for errors
4. Make sure you restarted the application after changes

### If Swagger UI (`/doc.html`) stops working:
1. Check that Knife4j dependencies are in pom.xml
2. Verify resource handler configuration in WebMvcConfiguration.java

### If CORS issues occur:
1. Check application.yml for CORS configuration
2. Verify CORS is enabled in logs

## Expected Behavior After Fix

| Endpoint | Before Fix | After Fix |
|----------|------------|-----------|
| `http://localhost:8080/` | 404 Not Found | 200 OK (serves index.html) |
| `http://localhost:8080/doc.html` | 200 OK | 200 OK |
| `http://localhost:8080/index.html` | 404 Not Found | 200 OK |
| API endpoints (e.g., `/user/login`) | 200 OK | 200 OK |
| Static resources | Not working | Working |

## Quick Verification Script
You can use curl or Postman to quickly test:

```bash
# Test root path
curl -I http://localhost:8080/

# Test Swagger
curl -I http://localhost:8080/doc.html

# Test API
curl -X POST http://localhost:8080/user/login \
  -H "Content-Type: application/json" \
  -d '{"username":"test","password":"test"}'
```

The key success indicator is that `http://localhost:8080/` now serves the frontend page instead of returning 404.