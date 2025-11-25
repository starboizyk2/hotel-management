package com.example.demo.controller;

import com.example.demo.entity.Guest;
import com.example.demo.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/guests")
public class GuestController {
    
    @Autowired
    private GuestService guestService;

    @GetMapping
    public String listGuests(
            @RequestParam(required = false) String search,
            Model model) {
        
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("guests", guestService.searchGuests(search));
            model.addAttribute("search", search);
        } else {
            model.addAttribute("guests", guestService.getAllGuests());
        }
        
        return "guests/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("guest", new Guest());
        return "guests/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Guest guest = guestService.getGuestById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy khách hàng với ID: " + id));
            model.addAttribute("guest", guest);
            return "guests/form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/guests";
        }
    }

    @PostMapping("/save")
    public String saveGuest(@ModelAttribute Guest guest, RedirectAttributes redirectAttributes) {
        try {
            guestService.saveGuest(guest);
            redirectAttributes.addFlashAttribute("success", 
                guest.getId() == null || guest.getId().isEmpty() ? 
                "Thêm khách hàng mới thành công!" : "Cập nhật thông tin khách hàng thành công!");
            return "redirect:/guests";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            if (guest.getId() != null && !guest.getId().isEmpty()) {
                return "redirect:/guests/edit/" + guest.getId();
            }
            return "redirect:/guests/new";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteGuest(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            Guest guest = guestService.getGuestById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy khách hàng"));
            
            // Kiểm tra xem khách hàng có đặt phòng nào không
            if (guestService.hasReservations(id)) {
                redirectAttributes.addFlashAttribute("error", 
                    "Không thể xóa khách hàng " + guest.getFullName() + " vì đang có đặt phòng!");
                return "redirect:/guests";
            }
            
            guestService.deleteGuest(id);
            redirectAttributes.addFlashAttribute("success", 
                "Đã xóa khách hàng " + guest.getFullName() + " thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa: " + e.getMessage());
        }
        return "redirect:/guests";
    }
}
