# HƯỚNG DẪN ADMIN DASHBOARD VỚI SIDEBAR

## 📋 MÔ TẢ

Giao diện Admin Dashboard với **Sidebar bên trái** thay thế Header, sử dụng Font Awesome icons.

## 🎨 TÍNH NĂNG

### Sidebar (Thanh bên trái):
- ✅ **Dashboard** - Tổng quan hệ thống
- ✅ **Quản Lý Phòng** - Icon: `fa-bed`
- ✅ **Khách Hàng** - Icon: `fa-users`
- ✅ **Đặt Phòng** - Icon: `fa-calendar-check`
- ✅ **Dịch Vụ** - Icon: `fa-concierge-bell`
- ✅ **Hóa Đơn** - Icon: `fa-file-invoice-dollar`
- ✅ **Báo Cáo** - Icon: `fa-chart-bar`
- ✅ **Cài Đặt** - Icon: `fa-cog`
- ✅ **Trang Chủ** - Icon: `fa-home`
- ✅ **Đăng Xuất** - Icon: `fa-sign-out-alt`

### Dashboard Content:
- 📊 **Stats Cards** - 4 thẻ thống kê với gradient đẹp
- ⚡ **Quick Actions** - Thao tác nhanh
- 📜 **Recent Activity** - Hoạt động gần đây

## 🚀 CÁCH SỬ DỤNG

### 1. Copy nội dung vào file dashboard.html

File đã được tạo tại:
```
doanchuyennganh/src/main/resources/templates/admin/dashboard.html
```

Copy toàn bộ code HTML bên dưới vào file này.

### 2. Tạo Controller

Tạo file `AdminController.java`:

```java
package com.example.demo.controller;

import com.example.demo.entity.Guest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        Guest user = (Guest) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("user", user);
        }
        return "admin/dashboard";
    }
}
```

### 3. Truy cập

Sau khi chạy ứng dụng:
```
http://localhost:8080/admin/dashboard
```

## 🎨 THIẾT KẾ

### Colors:
- **Primary Gradient**: `#667eea` → `#764ba2`
- **Background**: `#f5f6fa`
- **Sidebar**: Gradient purple
- **Cards**: White với shadow

### Icons (Font Awesome 6.5.0):
- Dashboard: `fa-chart-line`
- Phòng: `fa-bed`
- Khách hàng: `fa-users`
- Đặt phòng: `fa-calendar-check`
- Dịch vụ: `fa-concierge-bell`
- Hóa đơn: `fa-file-invoice-dollar`
- Báo cáo: `fa-chart-bar`
- Cài đặt: `fa-cog`

### Responsive:
- Desktop: Sidebar 260px
- Mobile: Sidebar 70px (chỉ hiển thị icon)

## 📝 CODE HTML DASHBOARD

Copy code này vào file `dashboard.html`:

