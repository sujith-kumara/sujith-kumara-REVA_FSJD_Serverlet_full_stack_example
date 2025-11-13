# Full-Stack Servlet Demo Application

A complete, teaching-friendly full-stack web application demonstrating Java Servlets, JSP, JSTL, JDBC, React, and Docker.

## 📚 Table of Contents

1. [Overview](#overview)
2. [Architecture](#architecture)
3. [Technologies](#technologies)
4. [Project Structure](#project-structure)
5. [Educational Concepts](#educational-concepts)
6. [Quick Start](#quick-start)
7. [Detailed Explanations](#detailed-explanations)
8. [API Endpoints](#api-endpoints)
9. [Troubleshooting](#troubleshooting)

---

## 🎯 Overview

This project is designed as a comprehensive learning resource for students studying:

- **Backend**: Java Servlets, JSP, JSTL, JDBC with MySQL
- **Frontend**: React with Hooks (useState, useEffect)
- **Deployment**: Docker and Docker Compose

The application implements a simple user authentication system with registration, login, and session management.

---

## 🏗️ Architecture

```
┌─────────────┐
│   Browser   │
│  (React)    │
└──────┬──────┘
       │ HTTP
       │ (Port 3000)
       ▼
┌─────────────┐
│  Frontend   │
│   (Nginx)   │
└──────┬──────┘
       │ Proxy /api/*
       ▼
┌─────────────┐      ┌─────────────┐
│   Backend   │◄────►│   MySQL     │
│  (Tomcat)   │ JDBC │  Database   │
│ (Servlets)  │      │             │
└─────────────┘      └─────────────┘
       │
       │ Port 8080
       │
```

---

## 🛠️ Technologies

### Backend
- **Java 11**: Programming language
- **Java Servlets (javax.servlet)**: Server-side Java components
- **JSP (JavaServer Pages)**: Dynamic web pages
- **JSTL (JavaServer Pages Standard Tag Library)**: Standard tag library
- **JDBC**: Java Database Connectivity
- **MySQL 8.0**: Relational database
- **Apache Tomcat 9**: Servlet container
- **Maven**: Build tool and dependency management

### Frontend
- **React 18**: JavaScript library for building user interfaces
- **React Hooks**: useState, useEffect
- **Nginx**: Web server for serving static files

### Deployment
- **Docker**: Containerization platform
- **Docker Compose**: Multi-container orchestration

---

## 📁 Project Structure

```
serverlet/
├── backend/                    # Java Servlet Application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/education/
│   │   │   │       ├── model/          # Data models
│   │   │   │       │   └── User.java
│   │   │   │       ├── db/             # Database connection
│   │   │   │       │   └── DBConnection.java
│   │   │   │       ├── dao/            # Data Access Objects
│   │   │   │       │   └── UserDAO.java
│   │   │   │       └── servlet/        # Servlets
│   │   │   │           ├── RegisterServlet.java
│   │   │   │           ├── LoginServlet.java
│   │   │   │           ├── HomeServlet.java
│   │   │   │           └── LogoutServlet.java
│   │   │   └── webapp/
│   │   │       ├── WEB-INF/
│   │   │       │   └── web.xml         # Deployment descriptor
│   │   │       └── jsp/                # JSP pages
│   │   │           ├── register.jsp
│   │   │           ├── login.jsp
│   │   │           ├── home.jsp
│   │   │           └── error.jsp
│   │   └── pom.xml                     # Maven configuration
│   └── Dockerfile                      # Backend Docker image
│
├── frontend/                   # React Application
│   ├── src/
│   │   ├── components/
│   │   │   ├── Register.js
│   │   │   ├── Login.js
│   │   │   └── Home.js
│   │   ├── App.js
│   │   └── index.js
│   ├── public/
│   ├── package.json
│   ├── Dockerfile             # Frontend Docker image
│   └── nginx.conf             # Nginx configuration
│
├── database/
│   └── init.sql               # Database initialization script
│
├── docker-compose.yml         # Multi-container orchestration
└── README.md                  # This file
```

---

## 📖 Educational Concepts

### What is a Servlet?

A **Servlet** is a Java class that extends `HttpServlet` and handles HTTP requests and responses. Servlets run on a web server (like Tomcat) and process client requests.

**Servlet Lifecycle:**
1. **init()**: Called once when servlet is loaded - for initialization
2. **service()**: Called for each request - delegates to doGet/doPost
3. **destroy()**: Called once when servlet is unloaded - for cleanup

**HTTP Methods:**
- **GET**: Retrieve data (idempotent, can be cached)
- **POST**: Submit data (not idempotent, usually not cached)

### How JDBC Works

**JDBC (Java Database Connectivity)** is a Java API that allows Java programs to execute SQL statements.

**Step-by-Step Process:**
1. **Load Driver**: `Class.forName("com.mysql.cj.jdbc.Driver")`
2. **Get Connection**: `DriverManager.getConnection(url, user, password)`
3. **Create Statement**: `connection.prepareStatement(sql)`
4. **Set Parameters**: `preparedStatement.setString(1, value)`
5. **Execute Query**: `preparedStatement.executeQuery()` or `executeUpdate()`
6. **Process Results**: Iterate through `ResultSet`
7. **Close Resources**: Close Connection, Statement, ResultSet

**Why PreparedStatement?**
- Prevents SQL injection attacks
- Better performance (pre-compiled)
- Easier to use (no string concatenation)

### Sessions and Cookies

**Sessions:**
- Server-side storage of user data
- Unique session ID stored in cookie (JSESSIONID)
- Data persists across multiple requests
- Session expires after timeout period

**Cookies:**
- Client-side storage of small data
- Sent automatically with each request
- Can be temporary (session cookies) or persistent (with expiration)

**Example:**
```java
// Create/get session
HttpSession session = request.getSession(true);

// Store data in session
session.setAttribute("userId", user.getId());

// Retrieve data from session
Integer userId = (Integer) session.getAttribute("userId");
```

### What is JSP + JSTL?

**JSP (JavaServer Pages)**: Allows embedding Java code in HTML pages. The server processes JSP and generates HTML.

**JSTL (JavaServer Pages Standard Tag Library)**: Provides standard tags for common tasks:
- `<c:if>`: Conditional rendering
- `<c:forEach>`: Looping
- `<c:out>`: Output with XSS protection
- `<c:set>`: Set variables

**Example:**
```jsp
<c:if test="${not empty user}">
    <p>Welcome, <c:out value="${user.name}" />!</p>
</c:if>
```

### React Components and Hooks

**React Components**: Reusable pieces of UI (functions that return JSX).

**Hooks:**
- **useState**: Manages component state
  ```javascript
  const [count, setCount] = useState(0);
  ```
- **useEffect**: Runs side effects (API calls, subscriptions)
  ```javascript
  useEffect(() => {
    fetchData();
  }, []); // Runs once on mount
  ```

**Props**: Data passed from parent to child components.
```javascript
<Login onLoginSuccess={handleLogin} />
```

**Controlled Forms**: Form inputs controlled by React state.
```javascript
<input value={email} onChange={(e) => setEmail(e.target.value)} />
```

### Docker Compose Orchestration

**Docker Compose** orchestrates multiple containers:
- **Services**: Define containers (mysql-db, backend, frontend)
- **Networks**: Containers can communicate using service names
- **Volumes**: Persistent data storage
- **depends_on**: Defines startup order

**Container Communication:**
- Containers on the same network can communicate using service names
- Example: `http://mysql-db:3306` (not `http://localhost:3306`)

---

## 🚀 Quick Start

### Prerequisites

- Docker Desktop installed and running
- Git (optional, for cloning)

### Running the Application

1. **Clone or navigate to the project directory:**
   ```bash
   cd serverlet
   ```

2. **Build and start all containers:**
   ```bash
   docker-compose build
   docker-compose up
   ```

   Or run in detached mode (background):
   ```bash
   docker-compose up -d
   ```

3. **Access the application:**
   - **Frontend (React)**: http://localhost:3000
   - **Backend (Tomcat)**: http://localhost:8080
   - **JSP Pages**: 
     - http://localhost:8080/jsp/register.jsp
     - http://localhost:8080/jsp/login.jsp
     - http://localhost:8080/jsp/home.jsp

4. **Stop the application:**
   ```bash
   docker-compose down
   ```

   To remove volumes (delete database data):
   ```bash
   docker-compose down -v
   ```

### Default Test Credentials

- **Email**: `admin@example.com`
- **Password**: `admin123`

Or register a new account through the registration form.

---

## 📚 Detailed Explanations

### Servlet Lifecycle

Every servlet goes through these lifecycle stages:

1. **Loading**: Servlet class is loaded by the container
2. **Instantiation**: Container creates an instance
3. **Initialization**: `init()` is called once
4. **Request Handling**: `service()` → `doGet()` or `doPost()` called for each request
5. **Destruction**: `destroy()` is called when servlet is unloaded

**Example from LoginServlet:**
```java
@Override
public void init() throws ServletException {
    super.init();
    userDAO = new UserDAO(); // One-time initialization
}

@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) {
    // Handle each POST request
}

@Override
public void destroy() {
    // Cleanup resources
}
```

### JDBC Connection Process

1. **Driver Loading**: MySQL driver is loaded (usually automatic in JDBC 4.0+)
2. **Connection String**: `jdbc:mysql://host:port/database?parameters`
3. **Connection**: `DriverManager.getConnection(url, user, password)`
4. **PreparedStatement**: `connection.prepareStatement(sql)` with placeholders `?`
5. **Set Parameters**: `statement.setString(1, value)`
6. **Execute**: `statement.executeQuery()` for SELECT, `executeUpdate()` for INSERT/UPDATE/DELETE
7. **Process Results**: Iterate through `ResultSet`
8. **Close**: Always close resources in finally block or use try-with-resources

**Best Practice:**
```java
try (Connection conn = DBConnection.getConnection();
     PreparedStatement pstmt = conn.prepareStatement(sql)) {
    // Use connection and statement
} // Automatically closed
```

### Session Management

**Creating a Session:**
```java
HttpSession session = request.getSession(true); // Create if doesn't exist
```

**Storing Data:**
```java
session.setAttribute("userId", user.getId());
session.setAttribute("userName", user.getName());
```

**Retrieving Data:**
```java
Integer userId = (Integer) session.getAttribute("userId");
```

**Invalidating Session (Logout):**
```java
session.invalidate();
```

**Session Timeout:**
- Configured in `web.xml` or programmatically
- Default: 30 minutes of inactivity

### React Component State Management

**Functional Components with Hooks:**
```javascript
function MyComponent() {
    // useState Hook - creates state
    const [count, setCount] = useState(0);
    const [user, setUser] = useState(null);

    // useEffect Hook - side effects
    useEffect(() => {
        // Runs once on mount
        fetchData();
    }, []); // Empty array = run once

    return <div>{count}</div>;
}
```

**Controlled Forms:**
```javascript
const [email, setEmail] = useState('');

<input 
    value={email} 
    onChange={(e) => setEmail(e.target.value)} 
/>
```

**API Calls with fetch():**
```javascript
const response = await fetch('http://localhost:8080/api/login', {
    method: 'POST',
    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
    body: new URLSearchParams({ email, password })
});

const data = await response.json();
```

### Docker Multi-Container Setup

**docker-compose.yml Structure:**
```yaml
services:
  mysql-db:
    image: mysql:8.0
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: demo
    volumes:
      - mysql-data:/var/lib/mysql

  backend:
    build: ./backend
    environment:
      DB_HOST: mysql-db  # Use service name!
    depends_on:
      mysql-db:
        condition: service_healthy

  frontend:
    build: ./frontend
    depends_on:
      - backend
```

**Container Communication:**
- Containers communicate using service names (not localhost)
- Example: Backend connects to `mysql-db:3306` (not `localhost:3306`)

---

## 🔌 API Endpoints

### POST /api/register
Register a new user.

**Request:**
```
Content-Type: application/x-www-form-urlencoded

name=John Doe&email=john@example.com&password=password123
```

**Response (Success):**
```json
{
  "success": true,
  "message": "User registered successfully."
}
```

**Response (Error):**
```json
{
  "success": false,
  "message": "Email already registered."
}
```

### POST /api/login
Authenticate user and create session.

**Request:**
```
Content-Type: application/x-www-form-urlencoded

email=admin@example.com&password=admin123
```

**Response (Success):**
```json
{
  "success": true,
  "message": "Login successful.",
  "user": {
    "id": 1,
    "name": "Admin User",
    "email": "admin@example.com"
  }
}
```

### GET /api/home
Get user's home page data (requires authentication).

**Response (Success):**
```json
{
  "success": true,
  "message": "Welcome to your home page!",
  "user": {
    "id": 1,
    "name": "Admin User",
    "email": "admin@example.com"
  },
  "sessionId": "ABC123...",
  "cookieEmail": "admin@example.com"
}
```

**Response (Unauthorized):**
```json
{
  "success": false,
  "message": "Not authenticated. Please login first."
}
```

### GET /api/logout
Logout user and invalidate session.

**Response:**
```json
{
  "success": true,
  "message": "Logged out successfully."
}
```

---

## 🐛 Troubleshooting

### Container won't start

**Check container logs:**
```bash
docker-compose logs backend
docker-compose logs mysql-db
docker-compose logs frontend
```

**Common issues:**
- Port already in use: Stop other services using ports 3000, 8080, or 3306
- MySQL not ready: Wait a few seconds and check `docker-compose ps`
- Build failed: Check Dockerfile syntax and dependencies

### Backend can't connect to MySQL

**Check:**
1. MySQL container is running: `docker-compose ps`
2. Backend uses correct hostname: `mysql-db` (not `localhost`)
3. Environment variables are set correctly in `docker-compose.yml`

**Test connection manually:**
```bash
docker-compose exec backend ping mysql-db
```

### Frontend can't reach backend

**Check:**
1. Backend is running: http://localhost:8080
2. Nginx proxy configuration in `nginx.conf`
3. CORS headers in servlets (already configured)

### Database connection errors

**Reset database:**
```bash
docker-compose down -v
docker-compose up
```

**Check database directly:**
```bash
docker-compose exec mysql-db mysql -uroot -proot demo
SHOW TABLES;
SELECT * FROM users;
```

### React app shows blank page

**Check:**
1. Browser console for errors
2. Network tab for failed requests
3. Build completed successfully: `docker-compose logs frontend`

**Rebuild frontend:**
```bash
docker-compose build frontend
docker-compose up frontend
```

---

## 📝 Additional Notes

### Security Considerations

**⚠️ IMPORTANT: This is a learning/demo application!**

For production use:
1. **Password Hashing**: Use BCrypt, Argon2, or similar (never store plain passwords)
2. **HTTPS**: Always use HTTPS in production
3. **Input Validation**: Validate and sanitize all inputs
4. **SQL Injection**: Always use PreparedStatement (already implemented)
5. **XSS Protection**: Use JSTL `<c:out>` and React's built-in escaping
6. **Session Security**: Use secure cookies, HttpOnly, SameSite attributes
7. **CORS**: Restrict CORS origins in production

### Learning Path

**Recommended order for students:**
1. Understand HTTP basics (GET, POST, requests, responses)
2. Learn Java Servlets (lifecycle, doGet, doPost)
3. Study JDBC (connection, queries, ResultSet)
4. Practice JSP and JSTL (dynamic pages, tag libraries)
5. Learn React basics (components, props, state)
6. Study React Hooks (useState, useEffect)
7. Understand Docker basics (images, containers)
8. Learn Docker Compose (orchestration, networks, volumes)

### Extending the Application

**Possible enhancements:**
- Add user profile page
- Implement password reset functionality
- Add role-based access control (admin, user)
- Implement remember me feature
- Add email verification
- Create dashboard with charts
- Add unit tests (JUnit for Java, Jest for React)
- Implement REST API versioning
- Add API documentation (Swagger/OpenAPI)

---

## 📄 License

This project is intended for educational purposes.

---

## 👨‍🏫 For Instructors

This application is designed to teach:
- Server-side Java programming
- Database connectivity and SQL
- Web development with React
- Containerization and orchestration
- Full-stack application architecture

Each file contains detailed comments explaining concepts, patterns, and best practices.

---

## 🤝 Contributing

This is an educational project. Suggestions for improvements are welcome!

---

**Happy Learning! 🎓**

