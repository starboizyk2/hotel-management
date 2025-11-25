package com.example.demo.controller;

import com.example.demo.entity.Guest;
import com.example.demo.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private RoomService roomService;
    
    @Autowired
    private ReservationService reservationService;
    
    @Autowired
    private ServiceService serviceService;
    
    @Autowired
    private GuestService guestService;
    
    @GetMapping
    public String index() {
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        Guest user = (Guest) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("user", user);
        }
        
        // Load statistics
        model.addAttribute("totalRooms", roomService.getAllRooms().size());
        model.addAttribute("totalServices", serviceService.getAllServices().size());
        model.addAttribute("totalGuests", guestService.getAllGuests().size());
        model.addAttribute("totalReservations", reservationService.getAllReservations().size());
        
        // Room status counts
        model.addAttribute("availableRooms", roomService.getAvailableRooms().size());
        
        // Today's reservations (would need date filtering in real implementation)
        model.addAttribute("todayReservations", reservationService.getAllReservations().size());
        
        return "admin/dashboard";
    }
}
