# HỆ THỐNG QUẢN LÝ KHÁCH SẠN

## 📋 TỔNG QUAN DỰ ÁN

Hệ thống quản lý khách sạn được xây dựng bằng Spring Boot 3.5.7 và Thymeleaf, cung cấp giao diện web để quản lý:
- **Phòng** (Rooms): Quản lý thông tin phòng, loại phòng, trạng thái
- **Khách hàng** (Guests): Quản lý thông tin khách hàng
- **Đặt phòng** (Reservations): Quản lý đặt phòng, tự động tính tiền
- **Dịch vụ** (Services): Quản lý các dịch vụ khách sạn

## 🏗️ KIẾN TRÚC HỆ THỐNG

### Công nghệ sử dụng
- **Backend**: Spring Boot 3.5.7, Spring Data JPA
- **Frontend**: Thymeleaf, Bootstrap 5
- **Database**: PostgreSQL
- **Build Tool**: Maven
- **Java Version**: 17

### Cấu trúc thư mục
```
doanchuyennganh/
├── src/main/java/com/example/demo/
│   ├── controller/          # Controllers xử lý HTTP requests
│   │   ├── HomeController.java
│   │   ├── RoomController.java
│   │   ├── GuestController.java
│   │   ├── ReservationController.java
│   │   └── ServiceController.java
│   ├── entity/              # JPA Entities
│   │   ├── Room.java
│   │   ├── RoomType.java
│   │   ├── RoomStatus.java
│   │   ├── Guest.java
│   │   ├── Reservation.java
│   │   ├── ReservationStatus.java
│   │   └── Service.java
│   ├── repository/          # Data Access Layer
│   │   ├── RoomRepository.java
│   │   ├── RoomTypeRepository.java
│   │   ├── RoomStatusRepository.java
│   │   ├── GuestRepository.java
│   │   ├── ReservationRepository.java
│   │   ├── ReservationStatusRepository.java
│   │   └── ServiceRepository.java
│   ├── service/             # Business Logic Layer
│   │   ├── RoomService.java
│   │   ├── RoomTypeService.java
│   │   ├── RoomStatusService.java
│   │   ├── GuestService.java
│   │   ├── ReservationService.java
│   │   ├── ReservationStatusService.java
│   │   └── ServiceService.java
│   └── DemoApplication.java # Main Application
├── src/main/resources/
│   ├── templates/           # Thymeleaf Templates
│   │   ├── index.html       # Trang chủ
│   │   ├── rooms/
│   │   │   ├── list.html    # Danh sách phòng
│   │   │   └── form.html    # Form thêm/sửa phòng
│   │   ├── guests/
│   │   │   ├── list.html
│   │   │   └── form.html
│   │   ├── reservations/
│   │   │   ├── list.html
│   │   │   └── form.html
│   │   └── services/
│   │       ├── list.html
│   │       └── form.html
│   ├── static/              # CSS, JS, Images
│   └── application.properties
├── script.sql               # Database Schema
└── pom.xml                  # Maven Dependencies
```

## 📊 SCHEMA DATABASE

### Các bảng chính:
1. **room_types**: Loại phòng (Single, Double, Suite...)
2. **room_statuses**: Trạng thái phòng (Available, Occupied, Maintenance...)
3. **rooms**: Thông tin phòng
4. **guests**: Thông tin khách hàng
5. **reservation_statuses**: Trạng thái đặt phòng (Pending, Confirmed, Cancelled...)
6. **reservations**: Thông tin đặt phòng
7. **reservation_rooms**: Bảng trung gian (Many-to-Many) giữa reservations và rooms
8. **services**: Dịch vụ khách sạn

### Quan hệ:
- Room **N:1** RoomType
- Room **N:1** RoomStatus
- Reservation **N:1** Guest
- Reservation **N:1** ReservationStatus
- Reservation **N:M** Room (qua reservation_rooms)

## 🚀 HƯỚNG DẪN CÀI ĐẶT

### Yêu cầu hệ thống:
- Java JDK 17 trở lên
- PostgreSQL 12 trở lên
- Maven 3.6 trở lên

### Bước 1: Cài đặt Database

1. Khởi động PostgreSQL
2. Tạo database:
```sql
CREATE DATABASE hotelmanagement;
```

3. Chạy script SQL để tạo tables:
```bash
psql -U postgres -d hotelmanagement -f script.sql
```

### Bước 2: Cấu hình ứng dụng

Kiểm tra file `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/hotelmanagement
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=validate
server.port=8080
```

**Lưu ý**: Thay đổi username/password phù hợp với PostgreSQL của bạn.

### Bước 3: Build và chạy ứng dụng

```bash
# Di chuyển vào thư mục dự án
cd doanchuyennganh

# Build project
mvn clean install

# Chạy ứng dụng
mvn spring-boot:run
```

Hoặc chạy trực tiếp từ IDE (IntelliJ IDEA, Eclipse):
- Mở project
- Chạy `DemoApplication.java`

### Bước 4: Truy cập ứng dụng

Mở trình duyệt và truy cập: **http://localhost:8080**

## 📖 HƯỚNG DẪN SỬ DỤNG

### 1. Trang chủ (/)
- Hiển thị 4 module chính: Phòng, Khách hàng, Đặt phòng, Dịch vụ
- Click vào từng card để truy cập module tương ứng

### 2. Quản lý Phòng (/rooms)

**Xem danh sách phòng:**
- Hiển thị: Số phòng, Loại phòng, Trạng thái, Tầng, Giá/đêm
- Có nút "Sửa" và "Xóa" cho mỗi phòng

**Thêm phòng mới:**
1. Click "Thêm Phòng Mới"
2. Nhập thông tin:
   - Số phòng (bắt buộc, unique)
   - Loại phòng (chọn từ dropdown)
   - Trạng thái (chọn từ dropdown)
   - Tầng (số)
   - Ghi chú (tùy chọn)
3. Click "Lưu"

**Sửa phòng:**
1. Click "Sửa" ở phòng cần chỉnh sửa
2. Cập nhật thông tin
3. Click "Lưu"

**Xóa phòng:**
1. Click "Xóa"
2. Xác nhận trong popup

### 3. Quản lý Khách hàng (/guests)

**Xem danh sách khách hàng:**
- Hiển thị: Họ tên, Email, Số điện thoại, Địa chỉ

**Thêm khách hàng mới:**
1. Click "Thêm Khách Hàng Mới"
2. Nhập thông tin:
   - Họ tên (bắt buộc)
   - Email (bắt buộc, unique)
   - Số điện thoại
   - Địa chỉ
3. Click "Lưu"

**Sửa/Xóa khách hàng:** Tương tự như quản lý phòng

### 4. Quản lý Đặt phòng (/reservations)

**Xem danh sách đặt phòng:**
- Hiển thị: Khách hàng, Ngày nhận, Ngày trả, Trạng thái, Tổng tiền

**Thêm đặt phòng mới:**
1. Click "Thêm Đặt Phòng Mới"
2. Nhập thông tin:
   - Chọn khách hàng (từ dropdown)
   - Chọn trạng thái (Pending, Confirmed, Cancelled...)
   - Ngày nhận phòng
   - Ngày trả phòng
3. Click "Lưu"
4. **Hệ thống tự động tính tổng tiền** dựa trên:
   - Số đêm = Ngày trả - Ngày nhận
   - Tổng tiền = Số đêm × Giá phòng/đêm

**Lưu ý:** 
- Ngày trả phải sau ngày nhận
- Hệ thống kiểm tra phòng có bị trùng lịch không (qua trigger trong database)

### 5. Quản lý Dịch vụ (/services)

**Xem danh sách dịch vụ:**
- Hiển thị: Tên dịch vụ, Mô tả, Giá

**Thêm dịch vụ mới:**
1. Click "Thêm Dịch Vụ Mới"
2. Nhập thông tin:
   - Tên dịch vụ (bắt buộc, unique)
   - Mô tả
   - Giá (VNĐ)
3. Click "Lưu"

## 🔧 CẤU HÌNH NÂNG CAO

### Thay đổi port server
Trong `application.properties`:
```properties
server.port=8081
```

### Bật SQL logging
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### Cấu hình connection pool
```properties
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5
```

## 🎯 TÍNH NĂNG NỔI BẬT

### 1. Tự động tính tiền đặt phòng
- Service layer tự động tính tổng tiền dựa trên số đêm và giá phòng
- Code trong `ReservationService.calculateTotalAmount()`

### 2. Kiểm tra trùng lịch phòng
- Database trigger `check_room_availability()` tự động kiểm tra
- Ngăn chặn đặt phòng trùng lịch

### 3. Tự động cập nhật timestamp
- Trigger `set_updated_at()` tự động cập nhật `updated_at`
- Áp dụng cho: rooms, guests, reservations

### 4. UUID Primary Keys
- Sử dụng UUID (VARCHAR(36)) cho tất cả primary keys
- Tự động generate trong `@PrePersist`

### 5. Giao diện responsive
- Bootstrap 5 responsive design
- Hoạt động tốt trên mobile, tablet, desktop

## 🐛 XỬ LÝ LỖI THƯỜNG GẶP

### Lỗi kết nối database
```
Error: Connection refused
```
**Giải pháp:**
- Kiểm tra PostgreSQL đã chạy chưa
- Kiểm tra username/password trong `application.properties`
- Kiểm tra database `hotelmanagement` đã được tạo chưa

### Lỗi port đã được sử dụng
```
Error: Port 8080 is already in use
```
**Giải pháp:**
- Thay đổi port trong `application.properties`
- Hoặc kill process đang dùng port 8080

### Lỗi table không tồn tại
```
Error: relation "rooms" does not exist
```
**Giải pháp:**
- Chạy lại script SQL để tạo tables
- Kiểm tra `spring.jpa.hibernate.ddl-auto=validate`

### Lỗi unique constraint
```
Error: duplicate key value violates unique constraint
```
**Giải pháp:**
- Email khách hàng đã tồn tại
- Số phòng đã tồn tại
- Tên dịch vụ đã tồn tại

## 📝 DỮLIỆU MẪU

### Thêm dữ liệu mẫu vào database:

```sql
-- Room Types
INSERT INTO room_types (id, name, description, price_per_night) VALUES
('1', 'Single', 'Phòng đơn 1 giường', 500000),
('2', 'Double', 'Phòng đôi 2 giường', 800000),
('3', 'Suite', 'Phòng cao cấp', 1500000);

-- Room Statuses
INSERT INTO room_statuses (id, name) VALUES
('1', 'Available'),
('2', 'Occupied'),
('3', 'Maintenance');

-- Reservation Statuses
INSERT INTO reservation_statuses (id, name) VALUES
('1', 'Pending'),
('2', 'Confirmed'),
('3', 'Cancelled'),
('4', 'Completed');

-- Services
INSERT INTO services (id, name, description, price) VALUES
('1', 'Giặt ủi', 'Dịch vụ giặt ủi quần áo', 50000),
('2', 'Spa', 'Dịch vụ massage và spa', 300000),
('3', 'Ăn sáng', 'Buffet sáng', 150000);

-- Rooms
INSERT INTO rooms (id, room_number, room_type_id, room_status_id, floor) VALUES
('1', '101', '1', '1', 1),
('2', '102', '1', '1', 1),
('3', '201', '2', '1', 2),
('4', '301', '3', '1', 3);

-- Guests
INSERT INTO guests (id, full_name, email, phone, address) VALUES
('1', 'Nguyễn Văn A', 'nguyenvana@email.com', '0901234567', 'Hà Nội'),
('2', 'Trần Thị B', 'tranthib@email.com', '0912345678', 'TP.HCM');
```

## 🔐 BẢO MẬT

### Các điểm cần lưu ý:
1. **Không commit password** vào Git
2. Sử dụng **environment variables** cho production
3. Thêm **validation** cho input
4. Implement **authentication/authorization** (Keycloak đã có trong schema)

### Tích hợp Keycloak (tương lai):
- Schema đã có sẵn `keycloak_user_id` trong bảng guests và staff
- Có thể tích hợp Spring Security + Keycloak

## 📞 HỖ TRỢ

Nếu gặp vấn đề, kiểm tra:
1. Log trong console khi chạy ứng dụng
2. PostgreSQL logs
3. Browser console (F12) cho lỗi frontend

## 📄 LICENSE

Dự án này được phát triển cho mục đích học tập.

---

**Phiên bản:** 1.0.0  
**Ngày cập nhật:** 2025-01-10
