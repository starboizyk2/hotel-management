-- ===============================
-- INSERT DỮ LIỆU MẪU
-- ===============================

\c hotelmanagement;

-- Xóa dữ liệu cũ (nếu có)
TRUNCATE TABLE reservation_rooms CASCADE;
TRUNCATE TABLE reservations CASCADE;
TRUNCATE TABLE rooms CASCADE;
TRUNCATE TABLE guests CASCADE;
TRUNCATE TABLE services CASCADE;
TRUNCATE TABLE room_types CASCADE;
TRUNCATE TABLE room_statuses CASCADE;
TRUNCATE TABLE reservation_statuses CASCADE;

-- ===============================
-- 1. ROOM TYPES (Loại phòng)
-- ===============================
INSERT INTO room_types (id, name, description, price_per_night) VALUES
('rt-001', 'Single', 'Phòng đơn 1 giường đơn, diện tích 20m²', 500000.00),
('rt-002', 'Double', 'Phòng đôi 2 giường đơn hoặc 1 giường đôi, diện tích 30m²', 800000.00),
('rt-003', 'Suite', 'Phòng cao cấp với phòng khách riêng, diện tích 50m²', 1500000.00),
('rt-004', 'Deluxe', 'Phòng hạng sang với view đẹp, diện tích 40m²', 1200000.00),
('rt-005', 'Family', 'Phòng gia đình 2 phòng ngủ, diện tích 60m²', 2000000.00);

-- ===============================
-- 2. ROOM STATUSES (Trạng thái phòng)
-- ===============================
INSERT INTO room_statuses (id, name) VALUES
('rs-001', 'Available'),
('rs-002', 'Occupied'),
('rs-003', 'Maintenance'),
('rs-004', 'Reserved'),
('rs-005', 'Cleaning');

-- ===============================
-- 3. RESERVATION STATUSES (Trạng thái đặt phòng)
-- ===============================
INSERT INTO reservation_statuses (id, name) VALUES
('rvs-001', 'Pending'),
('rvs-002', 'Confirmed'),
('rvs-003', 'Cancelled'),
('rvs-004', 'Completed'),
('rvs-005', 'No-Show');

-- ===============================
-- 4. SERVICES (Dịch vụ)
-- ===============================
INSERT INTO services (id, name, description, price) VALUES
('sv-001', 'Giặt ủi', 'Dịch vụ giặt ủi quần áo, giao trong 24h', 50000.00),
('sv-002', 'Spa & Massage', 'Dịch vụ massage thư giãn 60 phút', 300000.00),
('sv-003', 'Ăn sáng Buffet', 'Buffet sáng từ 6h-10h với đa dạng món ăn', 150000.00),
('sv-004', 'Đưa đón sân bay', 'Dịch vụ đưa đón sân bay 2 chiều', 500000.00),
('sv-005', 'Thuê xe máy', 'Thuê xe máy theo ngày', 100000.00),
('sv-006', 'Minibar', 'Đồ uống và snack trong phòng', 200000.00),
('sv-007', 'Room Service', 'Gọi đồ ăn phục vụ tại phòng', 50000.00);

-- ===============================
-- 5. ROOMS (Phòng)
-- ===============================

-- Tầng 1 - Single Rooms
INSERT INTO rooms (id, room_number, room_type_id, room_status_id, floor, note) VALUES
('r-101', '101', 'rt-001', 'rs-001', 1, 'Phòng view vườn'),
('r-102', '102', 'rt-001', 'rs-001', 1, 'Phòng view vườn'),
('r-103', '103', 'rt-001', 'rs-002', 1, 'Đang có khách'),
('r-104', '104', 'rt-002', 'rs-001', 1, NULL);

-- Tầng 2 - Double & Deluxe Rooms
INSERT INTO rooms (id, room_number, room_type_id, room_status_id, floor, note) VALUES
('r-201', '201', 'rt-002', 'rs-001', 2, 'Phòng view biển'),
('r-202', '202', 'rt-002', 'rs-001', 2, 'Phòng view biển'),
('r-203', '203', 'rt-004', 'rs-001', 2, 'Phòng Deluxe view biển'),
('r-204', '204', 'rt-004', 'rs-003', 2, 'Đang bảo trì điều hòa');

-- Tầng 3 - Suite & Family Rooms
INSERT INTO rooms (id, room_number, room_type_id, room_status_id, floor, note) VALUES
('r-301', '301', 'rt-003', 'rs-001', 3, 'Suite cao cấp view toàn cảnh'),
('r-302', '302', 'rt-003', 'rs-001', 3, 'Suite cao cấp view toàn cảnh'),
('r-303', '303', 'rt-005', 'rs-001', 3, 'Phòng gia đình 2 phòng ngủ'),
('r-304', '304', 'rt-005', 'rs-004', 3, 'Đã được đặt trước');

-- ===============================
-- 6. GUESTS (Khách hàng)
-- ===============================
INSERT INTO guests (id, full_name, email, phone, address) VALUES
('g-001', 'Nguyễn Văn An', 'nguyenvanan@gmail.com', '0901234567', '123 Đường Lê Lợi, Quận 1, TP.HCM'),
('g-002', 'Trần Thị Bình', 'tranthibinh@gmail.com', '0912345678', '456 Đường Nguyễn Huệ, Quận 1, TP.HCM'),
('g-003', 'Lê Văn Cường', 'levancuong@gmail.com', '0923456789', '789 Đường Trần Hưng Đạo, Hà Nội'),
('g-004', 'Phạm Thị Dung', 'phamthidung@gmail.com', '0934567890', '321 Đường Hai Bà Trưng, Đà Nẵng'),
('g-005', 'Hoàng Văn Em', 'hoangvanem@gmail.com', '0945678901', '654 Đường Lý Thường Kiệt, Cần Thơ'),
('g-006', 'Vũ Thị Phương', 'vuthiphuong@gmail.com', '0956789012', '987 Đường Điện Biên Phủ, Huế'),
('g-007', 'Đặng Văn Giang', 'dangvangiang@gmail.com', '0967890123', '147 Đường Lê Duẩn, Nha Trang'),
('g-008', 'Bùi Thị Hoa', 'buithihoa@gmail.com', '0978901234', '258 Đường Phan Chu Trinh, Vũng Tàu');

-- ===============================
-- 7. RESERVATIONS (Đặt phòng)
-- ===============================

-- Đặt phòng đã hoàn thành (tháng trước)
INSERT INTO reservations (id, guest_id, status_id, check_in, check_out, total_amount) VALUES
('rv-001', 'g-001', 'rvs-004', '2025-10-15', '2025-10-18', 2400000.00),
('rv-002', 'g-002', 'rvs-004', '2025-10-20', '2025-10-22', 1600000.00);

-- Đặt phòng hiện tại (đang ở)
INSERT INTO reservations (id, guest_id, status_id, check_in, check_out, total_amount) VALUES
('rv-003', 'g-003', 'rvs-002', '2025-11-08', '2025-11-12', 3000000.00);

-- Đặt phòng tương lai (đã xác nhận)
INSERT INTO reservations (id, guest_id, status_id, check_in, check_out, total_amount) VALUES
('rv-004', 'g-004', 'rvs-002', '2025-11-15', '2025-11-18', 3600000.00),
('rv-005', 'g-005', 'rvs-002', '2025-11-20', '2025-11-25', 6000000.00),
('rv-006', 'g-006', 'rvs-001', '2025-11-22', '2025-11-24', 1600000.00);

-- Đặt phòng bị hủy
INSERT INTO reservations (id, guest_id, status_id, check_in, check_out, total_amount) VALUES
('rv-007', 'g-007', 'rvs-003', '2025-11-10', '2025-11-12', 1000000.00);

-- ===============================
-- 8. RESERVATION_ROOMS (Phòng trong đặt phòng)
-- ===============================

-- rv-001: Khách Nguyễn Văn An đặt phòng 201 (3 đêm)
INSERT INTO reservation_rooms (id, reservation_id, room_id) VALUES
('rr-001', 'rv-001', 'r-201');

-- rv-002: Khách Trần Thị Bình đặt phòng 202 (2 đêm)
INSERT INTO reservation_rooms (id, reservation_id, room_id) VALUES
('rr-002', 'rv-002', 'r-202');

-- rv-003: Khách Lê Văn Cường đặt phòng 103 (4 đêm) - đang ở
INSERT INTO reservation_rooms (id, reservation_id, room_id) VALUES
('rr-003', 'rv-003', 'r-103');

-- rv-004: Khách Phạm Thị Dung đặt phòng 301 (3 đêm)
INSERT INTO reservation_rooms (id, reservation_id, room_id) VALUES
('rr-004', 'rv-004', 'r-301');

-- rv-005: Khách Hoàng Văn Em đặt phòng 303 (5 đêm)
INSERT INTO reservation_rooms (id, reservation_id, room_id) VALUES
('rr-005', 'rv-005', 'r-303');

-- rv-006: Khách Vũ Thị Phương đặt 2 phòng 201, 202 (2 đêm)
INSERT INTO reservation_rooms (id, reservation_id, room_id) VALUES
('rr-006', 'rv-006', 'r-201'),
('rr-007', 'rv-006', 'r-202');

-- ===============================
-- THỐNG KÊ DỮ LIỆU
-- ===============================

SELECT 'Tổng số loại phòng:' as info, COUNT(*) as count FROM room_types
UNION ALL
SELECT 'Tổng số phòng:', COUNT(*) FROM rooms
UNION ALL
SELECT 'Phòng trống:', COUNT(*) FROM rooms WHERE room_status_id = 'rs-001'
UNION ALL
SELECT 'Phòng đang có khách:', COUNT(*) FROM rooms WHERE room_status_id = 'rs-002'
UNION ALL
SELECT 'Tổng số khách hàng:', COUNT(*) FROM guests
UNION ALL
SELECT 'Tổng số đặt phòng:', COUNT(*) FROM reservations
UNION ALL
SELECT 'Đặt phòng đã xác nhận:', COUNT(*) FROM reservations WHERE status_id = 'rvs-002'
UNION ALL
SELECT 'Tổng số dịch vụ:', COUNT(*) FROM services;

-- ===============================
-- HOÀN THÀNH
-- ===============================
\echo '✅ Đã insert dữ liệu mẫu thành công!'
\echo '📊 Truy cập http://localhost:8080 để xem dữ liệu'
