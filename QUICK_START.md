# Quick Start Guide

## Prerequisites

- Docker Desktop installed and running
- At least 4GB RAM available for Docker

## Running the Application

### 1. Build all containers

```bash
docker-compose build
```

This will:
- Build the backend (Maven + Tomcat)
- Build the frontend (React + Nginx)
- Pull MySQL image

**Time:** ~5-10 minutes (first time)

### 2. Start all services

```bash
docker-compose up
```

Or run in background:
```bash
docker-compose up -d
```

This will start:
- MySQL database (port 3306)
- Backend/Tomcat (port 8080)
- Frontend/Nginx (port 3000)

**Time:** ~30-60 seconds

### 3. Access the application

- **React Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080
- **JSP Pages**: 
  - http://localhost:8080/jsp/register.jsp
  - http://localhost:8080/jsp/login.jsp
  - http://localhost:8080/jsp/home.jsp

### 4. Test Login

**Default credentials:**
- Email: `admin@example.com`
- Password: `admin123`

Or register a new account!

## Stopping the Application

```bash
docker-compose down
```

To remove database data:
```bash
docker-compose down -v
```

## Checking Status

```bash
# Check running containers
docker-compose ps

# View logs
docker-compose logs

# View specific service logs
docker-compose logs backend
docker-compose logs mysql-db
docker-compose logs frontend
```

## Troubleshooting

### Port already in use

Stop other services using ports 3000, 8080, or 3306:

```bash
# Find process using port
lsof -i :8080

# Kill process (replace PID)
kill -9 <PID>
```

### Container won't start

Check logs:
```bash
docker-compose logs <service-name>
```

### Database connection error

Wait a few seconds for MySQL to initialize, then:
```bash
docker-compose restart backend
```

### Rebuild everything

```bash
docker-compose down -v
docker-compose build --no-cache
docker-compose up
```

## Development Workflow

### Backend Changes

1. Edit Java files in `backend/src/main/java/`
2. Rebuild: `docker-compose build backend`
3. Restart: `docker-compose restart backend`

### Frontend Changes

1. Edit React files in `frontend/src/`
2. Rebuild: `docker-compose build frontend`
3. Restart: `docker-compose restart frontend`

### Database Changes

1. Edit `database/init.sql`
2. Remove volumes: `docker-compose down -v`
3. Start fresh: `docker-compose up`

## Common Commands

```bash
# Start services
docker-compose up

# Stop services
docker-compose down

# Restart a service
docker-compose restart <service-name>

# View logs
docker-compose logs -f <service-name>

# Execute command in container
docker-compose exec backend sh
docker-compose exec mysql-db mysql -uroot -proot demo

# Rebuild specific service
docker-compose build <service-name>

# Clean everything
docker-compose down -v
docker system prune -a
```

## Next Steps

1. Explore the code in `backend/src/main/java/` - see how Servlets work
2. Check `frontend/src/components/` - learn React patterns
3. Read `README.md` for detailed explanations
4. Try modifying code and see changes!

Happy coding! 🚀

