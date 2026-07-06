package com.ecom.controller;

import com.ecom.entity.User;
import com.ecom.service.ProductService;
import com.ecom.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "index";
    }

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        // If already logged in, go to home
        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/";
        }
        return "login";
    }

    @PostMapping("/login")
    public String performLogin(@RequestParam("email") String email, @RequestParam("password") String password, HttpSession session, RedirectAttributes redirectAttributes) {
        User user = userService.loginUser(email, password);
        if (user != null) {
            session.setAttribute("loggedInUser", user);
            redirectAttributes.addFlashAttribute("success", "Logged in successfully!");
            return "redirect:/";
        } else {
            redirectAttributes.addFlashAttribute("error", "Invalid Email or Password");
            return "redirect:/login";
        }
    }

    @GetMapping("/register")
    public String registerPage(HttpSession session) {
        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/";
        }
        return "register";
    }

    @PostMapping("/register")
    public String performRegister(@ModelAttribute User user, RedirectAttributes redirectAttributes) {
        if (userService.checkEmail(user.getEmail())) {
            redirectAttributes.addFlashAttribute("error", "Email id already exists");
        } else {
            userService.saveUser(user);
            redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
        }
        return "redirect:/register";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.removeAttribute("loggedInUser");
        session.removeAttribute("cart");
        redirectAttributes.addFlashAttribute("success", "Logged out successfully");
        return "redirect:/";
    }
}
