# 🚀 Deployment Guide

## Table of Contents
1. [Local Development](#local-development)
2. [Docker Deployment](#docker-deployment)
3. [Cloud Deployment](#cloud-deployment)
4. [Production Checklist](#production-checklist)

---

## 📍 Local Development

### Prerequisites
- Java 21
- Node.js 18+
- MySQL 8
- Maven 3.9+

### Step 1: Database Setup
```sql
CREATE DATABASE scholarship_portal;
```

### Step 2: Backend Setup
```bash
cd Scholarship_Portal_for_Students-main

# Update application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/scholarship_portal
spring.datasource.username=root
spring.datasource.password=yourpassword

# Run application
mvn spring-boot:run
```

### Step 3: Frontend Setup
```bash
cd scholarship-portal-frontend

# Install dependencies
npm install

# Start dev server
npm start
```

**Access**: http://localhost:3000

---

## 🐳 Docker Deployment

### Quick Start with Docker Compose
```bash
# Create .env file from example
cp .env.example .env

# Edit .env with your credentials
nano .env

# Build and start all services
docker-compose up -d --build

# View logs
docker-compose logs -f

# Stop services
docker-compose down
```

**Access**: http://localhost

### Services
- **Frontend**: http://localhost:80
- **Backend**: http://localhost:8080
- **MySQL**: localhost:3306

### Docker Commands
```bash
# Rebuild specific service
docker-compose up -d --build backend

# Execute commands in container
docker-compose exec backend bash

# View logs for specific service
docker-compose logs -f frontend

# Clean up volumes
docker-compose down -v
```

---

## ☁️ Cloud Deployment

### AWS Deployment

#### Option 1: Elastic Beanstalk
```bash
# Install EB CLI
pip install awsebcli

# Initialize EB
eb init

# Create environment
eb create scholarship-portal-prod

# Deploy
eb deploy
```

#### Option 2: ECS with Fargate
1. Push images to ECR
```bash
aws ecr get-login-password --region us-east-1 | docker login --username AWS --password-stdin <account-id>.dkr.ecr.us-east-1.amazonaws.com

docker tag scholarship-backend:latest <account-id>.dkr.ecr.us-east-1.amazonaws.com/scholarship-backend:latest
docker push <account-id>.dkr.ecr.us-east-1.amazonaws.com/scholarship-backend:latest
```

2. Create ECS task definitions
3. Configure load balancer
4. Deploy services

#### RDS for MySQL
```bash
# Create RDS instance
aws rds create-db-instance \
  --db-instance-identifier scholarship-db \
  --db-instance-class db.t3.micro \
  --engine mysql \
  --master-username admin \
  --master-user-password <password> \
  --allocated-storage 20
```

### Azure Deployment

#### App Service
```bash
# Login to Azure
az login

# Create resource group
az group create --name scholarship-rg --location eastus

# Create App Service plan
az appservice plan create \
  --name scholarship-plan \
  --resource-group scholarship-rg \
  --sku B1 \
  --is-linux

# Deploy backend
az webapp create \
  --resource-group scholarship-rg \
  --plan scholarship-plan \
  --name scholarship-backend \
  --deployment-container-image-name <your-dockerhub>/scholarship-backend:latest

# Deploy frontend
az webapp create \
  --resource-group scholarship-rg \
  --plan scholarship-plan \
  --name scholarship-frontend \
  --deployment-container-image-name <your-dockerhub>/scholarship-frontend:latest
```

### Heroku Deployment

#### Backend Deployment
```bash
# Login to Heroku
heroku login

# Create app
heroku create scholarship-backend

# Add MySQL addon
heroku addons:create cleardb:ignite

# Get database URL
heroku config:get CLEARDB_DATABASE_URL

# Set environment variables
heroku config:set JWT_SECRET=your-secret-key

# Deploy
git subtree push --prefix Scholarship_Portal_for_Students-main heroku main
```

#### Frontend Deployment
```bash
# Create frontend app
heroku create scholarship-frontend

# Set backend URL
heroku config:set REACT_APP_API_URL=https://scholarship-backend.herokuapp.com

# Deploy
git subtree push --prefix scholarship-portal-frontend heroku main
```

### DigitalOcean Deployment

#### Using App Platform
1. Connect GitHub repository
2. Configure components:
   - **Backend**: Dockerfile path, environment variables
   - **Frontend**: Dockerfile path, build command
   - **Database**: Managed MySQL cluster
3. Configure environment variables
4. Deploy

---

## ✅ Production Checklist

### Security
- [ ] Change default JWT secret
- [ ] Use strong database passwords
- [ ] Enable HTTPS/SSL certificates
- [ ] Configure CORS properly
- [ ] Set secure cookie flags
- [ ] Enable rate limiting
- [ ] Sanitize user inputs
- [ ] Update dependencies

### Database
- [ ] Create database backups
- [ ] Set up scheduled backups
- [ ] Configure connection pooling
- [ ] Add database indexes
- [ ] Enable query logging (temporary)

### Backend
- [ ] Set `spring.profiles.active=prod`
- [ ] Configure production database URL
- [ ] Set `spring.jpa.show-sql=false`
- [ ] Configure proper logging levels
- [ ] Set up application monitoring
- [ ] Configure SMTP for emails

### Frontend
- [ ] Build production bundle (`npm run build`)
- [ ] Update API URL to production
- [ ] Enable production mode
- [ ] Configure CDN (optional)
- [ ] Minify and compress assets

### Infrastructure
- [ ] Configure load balancer
- [ ] Set up auto-scaling
- [ ] Configure health checks
- [ ] Set up monitoring (CloudWatch, Datadog)
- [ ] Configure alerts
- [ ] Set up log aggregation

### Testing
- [ ] Run all unit tests
- [ ] Perform integration tests
- [ ] Load testing
- [ ] Security audit
- [ ] Penetration testing

### Documentation
- [ ] Update README
- [ ] Document API endpoints
- [ ] Create user manual
- [ ] Document deployment process

---

## 🔧 Environment Variables

### Backend (.env)
```bash
DB_URL=jdbc:mysql://production-db:3306/scholarship_portal
DB_USERNAME=prod_user
DB_PASSWORD=secure_password
JWT_SECRET=your-256-bit-secret-key
SPRING_PROFILES_ACTIVE=prod
FILE_UPLOAD_DIR=/app/uploads
SMTP_HOST=smtp.gmail.com
SMTP_PORT=587
SMTP_USERNAME=your-email@gmail.com
SMTP_PASSWORD=your-app-password
```

### Frontend (.env)
```bash
REACT_APP_API_URL=https://api.yourdomin.com
REACT_APP_ENV=production
```

---

## 📊 Monitoring and Logging

### Application Logs
```bash
# Backend logs
tail -f logs/application.log

# Docker logs
docker-compose logs -f backend
```

### Database Monitoring
```sql
-- Check active connections
SHOW PROCESSLIST;

-- Check slow queries
SHOW VARIABLES LIKE 'slow_query%';
```

---

## 🔄 CI/CD Pipeline

See `.github/workflows/ci-cd.yml` for automated deployment pipeline.

### Manual Deployment
```bash
# Build
mvn clean package -DskipTests
npm run build

# Deploy
scp target/*.jar user@server:/app/
scp -r build/* user@server:/var/www/html/
```

---

## 🆘 Troubleshooting

### Common Issues

**Issue**: Connection refused to database
```bash
# Check database is running
docker-compose ps
# Check connection string
echo $DB_URL
```

**Issue**: CORS errors
```java
// Update SecurityConfig.java
.cors().configurationSource(corsConfigurationSource())
```

**Issue**: Out of memory
```bash
# Increase JVM memory
java -Xmx1024m -jar app.jar
```

---

## 📞 Support

For deployment issues:
- Create GitHub issue
- Contact: your.email@example.com
