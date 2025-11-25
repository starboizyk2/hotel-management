# CẤU TRÚC DỰ ÁN - HỆ THỐNG QUẢN LÝ KHÁCH SẠN

## 📁 TỔNG QUAN CẤU TRÚC

```
doanchuyennganh/
│
├── 📄 pom.xml                          # Maven configuration
├── 📄 README.md                        # Tài liệu chính
├── 📄 HUONG-DAN-CHAY.md               # Hướng dẫn chạy chi tiết
├── 📄 STRUCTURE.md                     # File này - Cấu trúc dự án
├── 📄 script.sql                       # Database schema
├── 📄 insert-sample-data.sql          # Dữ liệu mẫu
│
└── src/
    ├── main/
    │   ├── java/com/example/demo/
    │   │   ├── 📦 controller/         # 5 controllers
    │   │   ├── 📦 entity/             # 7 entities
    │   │   ├── 📦 repository/         # 7 repositories
    │   │   ├── 📦 service/            # 7 services
    │   │   └── 📄 DemoApplication.java
    │   │
    │   └── resources/
    │       ├── 📦 templates/          # 9 Thymeleaf templates
    │       ├── 📦 static/             # CSS, JS, Images
    │       └── 📄 application.properties
    │
    └── test/                          # Unit tests
```

---

## 🎯 CHI TIẾT CÁC PACKAGE

### 1️⃣ CONTROLLER LAYER (5 files)

Xử lý HTTP requests và trả về views

```
controller/
├── HomeController.java              # Trang chủ
├── RoomController.java              # CRUD Phòng
├── GuestController.java             # CRUD Khách hàng
├── ReservationController.java       # CRUD Đặt phòng
└── ServiceController.java           # CRUD Dịch vụ
```

**Endpoints:**

| Controller | URL | Chức năng |
|-----------|-----|-----------|
| HomeController | `/` | Trang chủ |
| RoomController | `/rooms` | Danh sách phòng |
| | `/rooms/new` | Form thêm phòng |
| | `/rooms/edit/{id}` | Form sửa phòng |
| | `/rooms/save` | Lưu phòng |
| | `/rooms/delete/{id}` | Xóa phòng |
| GuestController | `/guests` | Danh sách khách |
| | `/guests/new` | Form thêm khách |
| | `/guests/edit/{id}` | Form sửa khách |
| | `/guests/save` | Lưu khách |
| | `/guests/delete/{id}` | Xóa khách |
| ReservationController | `/reservations` | Danh sách đặt phòng |
| | `/reservations/new` | Form thêm đặt phòng |
| | `/reservations/edit/{id}` | Form sửa đặt phòng |
| | `/reservations/save` | Lưu đặt phòng |
| | `/reservations/delete/{id}` | Xóa đặt phòng |
| ServiceController | `/services` | Danh sách dịch vụ |
| | `/services/new` | Form thêm dịch vụ |
| | `/services/edit/{id}` | Form sửa dịch vụ |
| | `/services/save` | Lưu dịch vụ |
| | `/services/delete/{id}` | Xóa dịch vụ |

---

### 2️⃣ ENTITY LAYER (7 files)

JPA Entities mapping với database tables

```
entity/
├── Room.java                        # Phòng
├── RoomType.java                    # Loại phòng
├── RoomStatus.java                  # Trạng thái phòng
├── Guest.java                       # Khách hàng
├── Reservation.java                 # Đặt phòng
├── ReservationStatus.java           # Trạng thái đặt phòng
└── Service.java                     # Dịch vụ
```

**Quan hệ giữa các Entity:**

```
RoomType (1) ──────< (N) Room
RoomStatus (1) ─────< (N) Room

Guest (1) ──────────< (N) Reservation
ReservationStatus (1) < (N) Reservation

Reservation (N) ────< >──── (M) Room
    (Many-to-Many qua bảng reservation_rooms)
```

**Chi tiết từng Entity:**

#### Room.java
```java
- id: String (UUID)
- roomNumber: String (unique)
- roomType: RoomType (ManyToOne)
- roomStatus: RoomStatus (ManyToOne)
- floor: Integer
- note: String
- createdAt, updatedAt: LocalDateTime
```

#### RoomType.java
```java
- id: String (UUID)
- name: String (unique)
- description: String
- pricePerNight: BigDecimal
```

#### RoomStatus.java
```java
- id: String (UUID)
- name: String (unique)
  Ví dụ: Available, Occupied, Maintenance
```

#### Guest.java
```java
- id: String (UUID)
- fullName: String
- email: String (unique)
- phone: String
- address: String
- keycloakUserId: UUID (nullable)
- createdAt, updatedAt: LocalDateTime
```

#### Reservation.java
```java
- id: String (UUID)
- guest: Guest (ManyToOne)
- status: ReservationStatus (ManyToOne)
- checkIn: LocalDate
- checkOut: LocalDate
- totalAmount: BigDecimal
- rooms: Set<Room> (ManyToMany)
- createdAt, updatedAt: LocalDateTime
```

#### ReservationStatus.java
```java
- id: String (UUID)
- name: String (unique)
  Ví dụ: Pending, Confirmed, Cancelled, Completed
```

#### Service.java
```java
- id: String (UUID)
- name: String (unique)
- description: String
- price: BigDecimal
```

---

### 3️⃣ REPOSITORY LAYER (7 files)

Data Access Layer - JPA Repositories

```
repository/
├── RoomRepository.java
├── RoomTypeRepository.java
├── RoomStatusRepository.java
├── GuestRepository.java
├── ReservationRepository.java
├── ReservationStatusRepository.java
└── ServiceRepository.java
```

**Custom Queries:**

```java
// RoomRepository
- findAvailableRooms(): List<Room>
- findAvailableRoomsByDateRange(checkIn, checkOut): List<Room>

// GuestRepository
- findByEmail(email): Optional<Guest>

// ReservationRepository
- findByGuestId(guestId): List<Reservation>

// RoomStatusRepository
- findByName(name): Optional<RoomStatus>

// ReservationStatusRepository
- findByName(name): Optional<ReservationStatus>
```

---

### 4️⃣ SERVICE LAYER (7 files)

Business Logic Layer

```
service/
├── RoomService.java
├── RoomTypeService.java
├── RoomStatusService.java
├── GuestService.java
├── ReservationService.java
├── ReservationStatusService.java
└── ServiceService.java
```

**Chức năng chính:**

#### RoomService
- `getAllRooms()`: Lấy tất cả phòng
- `getRoomById(id)`: Lấy phòng theo ID
- `saveRoom(room)`: Lưu/cập nhật phòng
- `deleteRoom(id)`: Xóa phòng
- `getAvailableRooms()`: Lấy phòng trống
- `getAvailableRoomsByDateRange()`: Lấy phòng trống theo khoảng thời gian

#### GuestService
- `getAllGuests()`: Lấy tất cả khách
- `getGuestById(id)`: Lấy khách theo ID
- `saveGuest(guest)`: Lưu/cập nhật khách
- `deleteGuest(id)`: Xóa khách
- `getGuestByEmail(email)`: Tìm khách theo email

#### ReservationService
- `getAllReservations()`: Lấy tất cả đặt phòng
- `getReservationById(id)`: Lấy đặt phòng theo ID
- `saveReservation(reservation)`: Lưu/cập nhật đặt phòng
  - **Tự động tính tổng tiền** = số đêm × giá phòng
- `deleteReservation(id)`: Xóa đặt phòng
- `getReservationsByGuestId(guestId)`: Lấy đặt phòng của khách

#### ServiceService
- `getAllServices()`: Lấy tất cả dịch vụ
- `getServiceById(id)`: Lấy dịch vụ theo ID
- `saveService(service)`: Lưu/cập nhật dịch vụ
- `deleteService(id)`: Xóa dịch vụ

---

### 5️⃣ TEMPLATES (9 files)

Thymeleaf HTML templates

```
templates/
├── index.html                       # Trang chủ
│
├── rooms/
│   ├── list.html                   # Danh sách phòng
│   └── form.html                   # Form thêm/sửa phòng
│
├── guests/
│   ├── list.html                   # Danh sách khách
│   └── form.html                   # Form thêm/sửa khách
│
├── reservations/
│   ├── list.html                   # Danh sách đặt phòng
│   └── form.html                   # Form thêm/sửa đặt phòng
│
└── services/
    ├── list.html                   # Danh sách dịch vụ
    └── form.html                   # Form thêm/sửa dịch vụ
```

**Công nghệ sử dụng:**
- Thymeleaf template engine
- Bootstrap 5 CSS framework
- Responsive design

---

## 🗄️ DATABASE SCHEMA

### Tables (8 main tables)

```sql
1. room_types              # Loại phòng
   - id (PK)
   - name (unique)
   - description
   - price_per_night

2. room_statuses           # Trạng thái phòng
   - id (PK)
   - name (unique)

3. rooms                   # Phòng
   - id (PK)
   - room_number (unique)
   - room_type_id (FK)
   - room_status_id (FK)
   - floor
   - note
   - created_at, updated_at

4. guests                  # Khách hàng
   - id (PK)
   - full_name
   - email (unique)
   - phone
   - address
   - keycloak_user_id
   - created_at, updated_at

5. reservation_statuses    # Trạng thái đặt phòng
   - id (PK)
   - name (unique)

6. reservations            # Đặt phòng
   - id (PK)
   - guest_id (FK)
   - status_id (FK)
   - check_in
   - check_out
   - total_amount
   - created_at, updated_at

7. reservation_rooms       # Bảng trung gian (Many-to-Many)
   - id (PK)
   - reservation_id (FK)
   - room_id (FK)
   - UNIQUE(reservation_id, room_id)

8. services                # Dịch vụ
   - id (PK)
   - name (unique)
   - description
   - price
```

### Database Triggers

```sql
1. set_updated_at()
   - Tự động cập nhật updated_at khi UPDATE
   - Áp dụng cho: rooms, guests, reservations

2. calc_reservation_services_total()
   - Tự động tính total_price = quantity × price
   - Áp dụng cho: reservation_services

3. check_room_availability()
   - Kiểm tra phòng có bị trùng lịch không
   - Áp dụng cho: reservation_rooms
   - Throw exception nếu phòng đã được đặt trong khoảng thời gian
```

---

## 🔧 CONFIGURATION FILES

### pom.xml
```xml
Dependencies:
- spring-boot-starter-web
- spring-boot-starter-thymeleaf
- spring-boot-starter-data-jpa
- postgresql
- spring-boot-devtools
- spring-boot-starter-test
```

### application.properties
```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/hotelmanagement
spring.datasource.username=postgres
spring.datasource.password=postgres

# JPA
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true

# Server
server.port=8080
```

---

## 📊 LUỒNG DỮ LIỆU (Data Flow)

### Ví dụ: Thêm đặt phòng mới

```
1. User truy cập: /reservations/new
   ↓
2. ReservationController.showCreateForm()
   - Lấy danh sách guests từ GuestService
   - Lấy danh sách rooms từ RoomService
   - Lấy danh sách statuses từ ReservationStatusService
   - Trả về view: reservations/form.html
   ↓
3. User điền form và submit
   ↓
4. ReservationController.saveReservation()
   ↓
5. ReservationService.saveReservation()
   - Tính tổng tiền: calculateTotalAmount()
     * Số đêm = checkOut - checkIn
     * Tổng tiền = Σ(giá phòng × số đêm)
   - Gọi ReservationRepository.save()
   ↓
6. Database trigger check_room_availability()
   - Kiểm tra phòng có trùng lịch không
   - Nếu OK: Insert vào reservation_rooms
   - Nếu trùng: Throw exception
   ↓
7. Redirect về: /reservations
```

---

## 🎨 UI/UX DESIGN

### Layout chung
- **Navbar**: Logo + Menu (Phòng, Khách hàng, Đặt phòng, Dịch vụ)
- **Container**: Bootstrap container với padding
- **Tables**: Bootstrap table-striped, table-bordered
- **Forms**: Bootstrap form-control, form-select
- **Buttons**: Bootstrap btn-primary, btn-success, btn-warning, btn-danger

### Color Scheme
- Primary: Blue (#0d6efd)
- Success: Green (#198754)
- Warning: Yellow (#ffc107)
- Danger: Red (#dc3545)

### Responsive
- Mobile: 1 column
- Tablet: 2 columns
- Desktop: Full table view

---

## 🔐 SECURITY (Tương lai)

Schema đã chuẩn bị sẵn cho Keycloak integration:
- `guests.keycloak_user_id`
- `staff.keycloak_user_id`
- `audit_logs` table

Có thể tích hợp:
- Spring Security
- Keycloak Authentication
- Role-based Access Control (RBAC)

---

## 📈 TÍNH NĂNG NỔI BẬT

### 1. Tự động tính tiền
```java
// ReservationService.calculateTotalAmount()
long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
BigDecimal total = roomPrice × nights × numberOfRooms;
```

### 2. Kiểm tra trùng lịch
```sql
-- Database trigger
IF EXISTS (
  SELECT 1 FROM reservation_rooms rr
  JOIN reservations r ON rr.reservation_id = r.id
  WHERE rr.room_id = NEW.room_id
    AND r.check_out > v_check_in
    AND r.check_in < v_check_out
) THEN
  RAISE EXCEPTION 'Room already booked!';
END IF;
```

### 3. UUID Primary Keys
- Tất cả tables sử dụng UUID (VARCHAR(36))
- Tự động generate trong @PrePersist
- Tránh conflict khi merge data

### 4. Audit Trail
- `created_at`, `updated_at` tự động
- Trigger `set_updated_at()` tự động cập nhật

---

## 📝 CODING CONVENTIONS

### Naming
- **Entity**: PascalCase (Room, Guest)
- **Variable**: camelCase (roomNumber, checkIn)
- **Table**: snake_case (room_types, reservation_rooms)
- **Column**: snake_case (room_number, check_in)

### Package Structure
```
com.example.demo
├── controller    # Web layer
├── service       # Business logic
├── repository    # Data access
└── entity        # Domain models
```

---

## 🚀 DEPLOYMENT

### Development
```bash
mvn spring-boot:run
```

### Production
```bash
mvn clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

### Docker (tương lai)
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

---

**Tổng số files code:** 28 files
- Controllers: 5
- Entities: 7
- Repositories: 7
- Services: 7
- Templates: 9
- Config: 1 (application.properties)
- Main: 1 (DemoApplication.java)

**Tổng số dòng code:** ~2,500 lines
