package com.example.demo.controller;

import com.example.demo.entity.Reservation;
import com.example.demo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/reservations")
public class ReservationController {
    
    @Autowired
    private ReservationService reservationService;
    
    @Autowired
    private GuestService guestService;
    
    @Autowired
    private RoomService roomService;
    
    @Autowired
    private ReservationStatusService reservationStatusService;

    @GetMapping
    public String listReservations(Model model) {
        model.addAttribute("reservations", reservationService.getAllReservations());
        return "admin/reservations/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("reservation", new Reservation());
        model.addAttribute("guests", guestService.getAllGuests());
        model.addAttribute("rooms", roomService.getAllRooms());
        model.addAttribute("statuses", reservationStatusService.getAllReservationStatuses());
        return "admin/reservations/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        Reservation reservation = reservationService.getReservationById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid reservation Id:" + id));
        model.addAttribute("reservation", reservation);
        model.addAttribute("guests", guestService.getAllGuests());
        model.addAttribute("rooms", roomService.getAllRooms());
        model.addAttribute("statuses", reservationStatusService.getAllReservationStatuses());
        return "admin/reservations/form";
    }

    @PostMapping("/save")
    public String saveReservation(@ModelAttribute Reservation reservation) {
        reservationService.saveReservation(reservation);
        return "redirect:/admin/reservations";
    }

    @GetMapping("/delete/{id}")
    public String deleteReservation(@PathVariable String id) {
        reservationService.deleteReservation(id);
        return "redirect:/admin/reservations";
    }
}
