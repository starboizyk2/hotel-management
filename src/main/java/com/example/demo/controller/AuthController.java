package com.example.demo.controller;

import com.example.demo.entity.Guest;
import com.example.demo.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @GetMapping("/login")
    public String showLoginForm(Model model, HttpSession session) {
        if (session.getAttribute("user") != null) {
            return "redirect:/";
        }
        return "auth/login";
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model, HttpSession session) {
        if (session.getAttribute("user") != null) {
            return "redirect:/";
        }
        return "auth/register";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                       @RequestParam String password,
                       HttpSession session,
                       RedirectAttributes redirectAttributes) {
        try {
            Optional<Guest> guestOpt = authService.login(email, password);
            if (guestOpt.isPresent()) {
                Guest guest = guestOpt.get();
                // Lưu guest vào session (không lưu password)
                Guest sessionGuest = new Guest();
                sessionGuest.setId(guest.getId());
                sessionGuest.setEmail(guest.getEmail());
                sessionGuest.setFullName(guest.getFullName());
                sessionGuest.setPhone(guest.getPhone());
                session.setAttribute("user", sessionGuest);
                redirectAttributes.addFlashAttribute("success", "Đăng nhập thành công!");
                return "redirect:/";
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/auth/login";
    }

    @PostMapping("/register")
    public String register(@RequestParam String email,
                          @RequestParam String password,
                          @RequestParam String confirmPassword,
                          @RequestParam String fullName,
                          @RequestParam(required = false) String phone,
                          HttpSession session,
                          RedirectAttributes redirectAttributes) {
        try {
            if (!password.equals(confirmPassword)) {
                redirectAttributes.addFlashAttribute("error", "Mật khẩu xác nhận không khớp!");
                return "redirect:/auth/register";
            }
            if (password.length() < 6) {
                redirectAttributes.addFlashAttribute("error", "Mật khẩu phải có ít nhất 6 ký tự!");
                return "redirect:/auth/register";
            }

            Guest guest = authService.register(email, password, fullName, phone);

            Guest sessionGuest = new Guest();
            sessionGuest.setId(guest.getId());
            sessionGuest.setEmail(guest.getEmail());
            sessionGuest.setFullName(guest.getFullName());
            sessionGuest.setPhone(guest.getPhone());
            session.setAttribute("user", sessionGuest);

            redirectAttributes.addFlashAttribute("success", "Đăng ký thành công! Chào mừng " + guest.getFullName() + "!");
            return "redirect:/";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/auth/register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("success", "Đăng xuất thành công!");
        return "redirect:/";
    }
}

