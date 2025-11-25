package com.example.demo.controller;

import com.example.demo.entity.Room;
import com.example.demo.service.RoomService;
import com.example.demo.service.RoomStatusService;
import com.example.demo.service.RoomTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/rooms")
public class AdminRoomController {
    
    @Autowired
    private RoomService roomService;
    
    @Autowired
    private RoomTypeService roomTypeService;
    
    @Autowired
    private RoomStatusService roomStatusService;

    @GetMapping
    public String listRooms(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String roomTypeId,
            @RequestParam(required = false) String roomStatusId,
            Model model) {
        
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("rooms", roomService.searchRooms(search));
            model.addAttribute("search", search);
        } else if (roomTypeId != null && !roomTypeId.isEmpty()) {
            model.addAttribute("rooms", roomService.getRoomsByType(roomTypeId));
            model.addAttribute("roomTypeId", roomTypeId);
        } else if (roomStatusId != null && !roomStatusId.isEmpty()) {
            model.addAttribute("rooms", roomService.getRoomsByStatus(roomStatusId));
            model.addAttribute("roomStatusId", roomStatusId);
        } else {
            model.addAttribute("rooms", roomService.getAllRooms());
        }
        
        model.addAttribute("roomTypes", roomTypeService.getAllRoomTypes());
        model.addAttribute("roomStatuses", roomStatusService.getAllRoomStatuses());
        return "admin/rooms/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("room", new Room());
        model.addAttribute("roomTypes", roomTypeService.getAllRoomTypes());
        model.addAttribute("roomStatuses", roomStatusService.getAllRoomStatuses());
        return "admin/rooms/form";
    }

    @GetMapping("/detail/{id}")
    public String showRoomDetail(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Room room = roomService.getRoomById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy phòng với ID: " + id));
            model.addAttribute("room", room);
            return "admin/rooms/detail";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/admin/rooms";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Room room = roomService.getRoomById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy phòng với ID: " + id));
            model.addAttribute("room", room);
            model.addAttribute("roomTypes", roomTypeService.getAllRoomTypes());
            model.addAttribute("roomStatuses", roomStatusService.getAllRoomStatuses());
            return "admin/rooms/edit";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/admin/rooms";
        }
    }

    @PostMapping("/save")
    public String saveRoom(@ModelAttribute Room room, RedirectAttributes redirectAttributes) {
        try {
            roomService.saveRoom(room);
            redirectAttributes.addFlashAttribute("success", 
                room.getId() == null || room.getId().isEmpty() ? 
                "Thêm phòng mới thành công!" : "Cập nhật phòng thành công!");
            return "redirect:/admin/rooms";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            return "redirect:/admin/rooms/new";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteRoom(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            Room room = roomService.getRoomById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy phòng"));
            
            if (roomService.isRoomInUse(id)) {
                redirectAttributes.addFlashAttribute("error", 
                    "Không thể xóa phòng " + room.getRoomNumber() + " vì đang có đặt phòng!");
                return "redirect:/admin/rooms";
            }
            
            roomService.deleteRoom(id);
            redirectAttributes.addFlashAttribute("success", 
                "Đã xóa phòng " + room.getRoomNumber() + " thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa: " + e.getMessage());
        }
        return "redirect:/admin/rooms";
    }
}
