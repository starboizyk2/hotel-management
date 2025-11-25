package com.example.demo.controller;

import com.example.demo.entity.Service;
import com.example.demo.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/services")
public class ServiceController {
    
    @Autowired
    private ServiceService serviceService;

    @GetMapping
    public String listServices(
            @RequestParam(required = false) String search,
            Model model) {
        
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("services", serviceService.searchServices(search));
            model.addAttribute("search", search);
        } else {
            model.addAttribute("services", serviceService.getAllServices());
        }
        System.out.println(model);
        return "admin/services/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("service", new Service());
        return "admin/services/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Service service = serviceService.getServiceById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy dịch vụ với ID: " + id));
            model.addAttribute("service", service);
            return "admin/services/form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/admin/services";
        }
    }

    @PostMapping("/save")
    public String saveService(@ModelAttribute Service service, RedirectAttributes redirectAttributes) {
        try {
            serviceService.saveService(service);
            redirectAttributes.addFlashAttribute("success", 
                service.getId() == null || service.getId().isEmpty() ? 
                "Thêm dịch vụ mới thành công!" : "Cập nhật dịch vụ thành công!");
            return "redirect:/admin/services";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            if (service.getId() != null && !service.getId().isEmpty()) {
                return "redirect:/admin/services/edit/" + service.getId();
            }
            return "redirect:/admin/services/new";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteService(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            Service service = serviceService.getServiceById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy dịch vụ"));
            
            serviceService.deleteService(id);
            redirectAttributes.addFlashAttribute("success", 
                "Đã xóa dịch vụ " + service.getName() + " thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa: " + e.getMessage());
        }
        return "redirect:/admin/services";
    }
}
