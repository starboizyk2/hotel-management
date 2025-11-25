# HƯỚNG DẪN CHẠY ỨNG DỤNG

## ⚠️ LỖI BẠN GẶP PHẢI

```
[ERROR] No plugin found for prefix 'spring-boot' in the current project
```

**Nguyên nhân:** Bạn đang chạy lệnh `mvn spring-boot:run` từ thư mục **SAI**.

Bạn đang ở: `C:\Users\thekh\DoAn_ChuyenNganh`  
Bạn cần ở: `C:\Users\thekh\DoAn_ChuyenNganh\doanchuyennganh`

## ✅ CÁCH KHẮC PHỤC

### Cách 1: Di chuyển vào đúng thư mục (KHUYẾN NGHỊ)

```powershell
# Bước 1: Di chuyển vào thư mục dự án
cd doanchuyennganh

# Bước 2: Kiểm tra file pom.xml có tồn tại không
dir pom.xml

# Bước 3: Chạy ứng dụng
mvn spring-boot:run
```

### Cách 2: Chạy từ thư mục cha

```powershell
# Chạy từ thư mục DoAn_ChuyenNganh
mvn -f doanchuyennganh/pom.xml spring-boot:run
```

### Cách 3: Sử dụng Maven Wrapper (nếu có)

```powershell
cd doanchuyennganh
.\mvnw spring-boot:run
```

## 📋 CÁC BƯỚC CHUẨN BỊ TRƯỚC KHI CHẠY

### 1. Kiểm tra PostgreSQL đã chạy chưa

```powershell
# Kiểm tra service PostgreSQL
Get-Service -Name postgresql*

# Hoặc thử kết nối
psql -U postgres -c "SELECT version();"
```

### 2. Tạo database (nếu chưa có)

```powershell
# Kết nối PostgreSQL
psql -U postgres

# Trong psql, chạy:
CREATE DATABASE hotelmanagement;
\q
```

### 3. Chạy script SQL để tạo tables

```powershell
# Từ thư mục DoAn_ChuyenNganh
psql -U postgres -d hotelmanagement -f doanchuyennganh/script.sql
```

### 4. Kiểm tra cấu hình database

Mở file `doanchuyennganh/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/hotelmanagement
spring.datasource.username=postgres
spring.datasource.password=postgres  # ← Thay đổi nếu password khác
```

## 🚀 CHẠY ỨNG DỤNG

### Phương pháp 1: Maven Command Line

```powershell
# Di chuyển vào thư mục dự án
cd C:\Users\thekh\DoAn_ChuyenNganh\doanchuyennganh

# Chạy ứng dụng
mvn spring-boot:run
```

**Kết quả mong đợi:**
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.5.7)

...
Started DemoApplication in X.XXX seconds
```

### Phương pháp 2: IntelliJ IDEA

1. Mở IntelliJ IDEA
2. File → Open → Chọn thư mục `doanchuyennganh`
3. Đợi Maven import dependencies
4. Tìm file `DemoApplication.java`
5. Click chuột phải → Run 'DemoApplication'

### Phương pháp 3: Eclipse

1. Mở Eclipse
2. File → Import → Maven → Existing Maven Projects
3. Chọn thư mục `doanchuyennganh`
4. Tìm file `DemoApplication.java`
5. Click chuột phải → Run As → Java Application

### Phương pháp 4: Build JAR và chạy

```powershell
cd doanchuyennganh

# Build JAR file
mvn clean package

# Chạy JAR
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## 🌐 TRUY CẬP ỨNG DỤNG

Sau khi ứng dụng chạy thành công, mở trình duyệt:

```
http://localhost:8080
```

Bạn sẽ thấy trang chủ với 4 module:
- Phòng
- Khách hàng
- Đặt phòng
- Dịch vụ

## 🐛 XỬ LÝ LỖI THƯỜNG GẶP

### Lỗi 1: Connection refused to PostgreSQL

```
Error: Connection refused. Check that the hostname and port are correct
```

**Giải pháp:**
```powershell
# Khởi động PostgreSQL service
net start postgresql-x64-16  # Thay x64-16 bằng version của bạn

# Hoặc
Start-Service postgresql*
```

### Lỗi 2: Database không tồn tại

```
Error: database "hotelmanagement" does not exist
```

**Giải pháp:**
```powershell
psql -U postgres -c "CREATE DATABASE hotelmanagement;"
```

### Lỗi 3: Table không tồn tại

```
Error: relation "rooms" does not exist
```

**Giải pháp:**
```powershell
# Chạy script SQL
psql -U postgres -d hotelmanagement -f doanchuyennganh/script.sql
```

### Lỗi 4: Port 8080 đã được sử dụng

```
Error: Port 8080 is already in use
```

**Giải pháp 1:** Thay đổi port trong `application.properties`:
```properties
server.port=8081
```

**Giải pháp 2:** Kill process đang dùng port 8080:
```powershell
# Tìm process
netstat -ano | findstr :8080

# Kill process (thay PID bằng số tìm được)
taskkill /PID <PID> /F
```

### Lỗi 5: Maven không tìm thấy

```
'mvn' is not recognized as an internal or external command
```

**Giải pháp:**
- Cài đặt Maven: https://maven.apache.org/download.cgi
- Thêm Maven vào PATH environment variable
- Hoặc sử dụng IDE (IntelliJ, Eclipse) để chạy

## 📊 THÊM DỮ LIỆU MẪU

Sau khi ứng dụng chạy, bạn cần thêm dữ liệu mẫu:

### Cách 1: Qua giao diện web

1. Truy cập http://localhost:8080
2. Thêm dữ liệu thủ công qua các form

### Cách 2: Chạy SQL script

```sql
-- Kết nối database
psql -U postgres -d hotelmanagement

-- Room Types
INSERT INTO room_types (id, name, description, price_per_night) VALUES
('rt1', 'Single', 'Phòng đơn 1 giường', 500000),
('rt2', 'Double', 'Phòng đôi 2 giường', 800000),
('rt3', 'Suite', 'Phòng cao cấp', 1500000);

-- Room Statuses
INSERT INTO room_statuses (id, name) VALUES
('rs1', 'Available'),
('rs2', 'Occupied'),
('rs3', 'Maintenance');

-- Reservation Statuses
INSERT INTO reservation_statuses (id, name) VALUES
('rvs1', 'Pending'),
('rvs2', 'Confirmed'),
('rvs3', 'Cancelled'),
('rvs4', 'Completed');

-- Services
INSERT INTO services (id, name, description, price) VALUES
('s1', 'Giặt ủi', 'Dịch vụ giặt ủi quần áo', 50000),
('s2', 'Spa', 'Dịch vụ massage và spa', 300000),
('s3', 'Ăn sáng', 'Buffet sáng', 150000);

-- Rooms
INSERT INTO rooms (id, room_number, room_type_id, room_status_id, floor) VALUES
('r1', '101', 'rt1', 'rs1', 1),
('r2', '102', 'rt1', 'rs1', 1),
('r3', '201', 'rt2', 'rs1', 2),
('r4', '301', 'rt3', 'rs1', 3);

-- Guests
INSERT INTO guests (id, full_name, email, phone, address) VALUES
('g1', 'Nguyễn Văn A', 'nguyenvana@email.com', '0901234567', 'Hà Nội'),
('g2', 'Trần Thị B', 'tranthib@email.com', '0912345678', 'TP.HCM');
```

## 📝 CHECKLIST TRƯỚC KHI CHẠY

- [ ] PostgreSQL đã được cài đặt và đang chạy
- [ ] Database `hotelmanagement` đã được tạo
- [ ] Script SQL đã được chạy (tables đã tồn tại)
- [ ] File `application.properties` đã được cấu hình đúng
- [ ] Maven đã được cài đặt (hoặc sử dụng IDE)
- [ ] Java JDK 17+ đã được cài đặt
- [ ] Đang ở đúng thư mục `doanchuyennganh`

## 🎯 KIỂM TRA ỨNG DỤNG HOẠT ĐỘNG

Sau khi chạy thành công:

1. **Trang chủ:** http://localhost:8080
2. **Danh sách phòng:** http://localhost:8080/rooms
3. **Danh sách khách hàng:** http://localhost:8080/guests
4. **Danh sách đặt phòng:** http://localhost:8080/reservations
5. **Danh sách dịch vụ:** http://localhost:8080/services

## 💡 MẸO

### Chạy nhanh với hot reload

Thêm vào `pom.xml` (đã có sẵn):
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <scope>runtime</scope>
    <optional>true</optional>
</dependency>
```

Khi sửa code, ứng dụng sẽ tự động restart.

### Debug mode

```powershell
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=5005"
```

### Xem SQL queries

Trong `application.properties`:
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
logging.level.org.hibernate.SQL=DEBUG
```

---

**Nếu vẫn gặp lỗi, hãy:**
1. Copy toàn bộ error message
2. Kiểm tra log trong console
3. Kiểm tra PostgreSQL logs
