# Docker Compose Setup for Hotel Management System

## Yêu cầu
- Docker
- Docker Compose

## Cách chạy

### 1. Build và chạy tất cả services
```bash
docker-compose up -d
```

### 2. Xem logs
```bash
# Xem logs của tất cả services
docker-compose logs -f

# Xem logs của application
docker-compose logs -f app

# Xem logs của database
docker-compose logs -f postgres
```

### 3. Dừng services
```bash
docker-compose down
```

### 4. Dừng và xóa volumes (xóa dữ liệu database)
```bash
docker-compose down -v
```

### 5. Rebuild application
```bash
docker-compose up -d --build
```

## Services

### PostgreSQL Database
- **Port**: 5432
- **Database**: hotelmanagement
- **Username**: postgres
- **Password**: postgres
- **Data Volume**: Tự động tạo và lưu trữ trong Docker volume

### Spring Boot Application
- **Port**: 8080
- **API Base URL**: http://localhost:8080/api
- **API Test Page**: http://localhost:8080/api-test.html

## Truy cập

- **API Test Interface**: http://localhost:8080/api-test.html
- **Database**: `localhost:5432` (từ host machine) hoặc `postgres:5432` (từ container)

## Lưu ý

- Database sẽ tự động được khởi tạo với script.sql khi container PostgreSQL chạy lần đầu
- Application sẽ đợi database sẵn sàng trước khi khởi động
- Để thay đổi cấu hình, sửa file `application-docker.properties`

