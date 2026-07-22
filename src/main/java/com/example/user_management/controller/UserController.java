package com.example.user_management.controller;

import java.io.IOException;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.user_management.entity.Role;
import com.example.user_management.entity.User;
import com.example.user_management.service.UserService;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // Display all users
    @GetMapping("/users")
    public String listUsers(Model model) {

        model.addAttribute("users", userService.getAllUsers());

        return "users";
    }

    // Show Add User Form
    @GetMapping("/users/new")
    public String showCreateUserForm(Model model) {

        model.addAttribute("user", new User());
        model.addAttribute("roles", Role.values());

        return "create_user";
    }

    // Save User
    @PostMapping("/users")
    public String saveUser(@ModelAttribute("user") User user) {

        userService.saveUser(user);

        return "redirect:/users";
    }

    // Show Edit Form
    @GetMapping("/users/edit/{id}")
    public String showEditForm(@PathVariable Long id,
                               Model model) {

        User user = userService.getUserById(id);

        model.addAttribute("user", user);
        model.addAttribute("roles", Role.values());

        return "edit_user";
    }

    // Update User
    @PostMapping("/users/{id}")
    public String updateUser(@PathVariable Long id,
                             @ModelAttribute("user") User user) {

        User existingUser = userService.getUserById(id);

        existingUser.setFirstName(user.getFirstName());
        existingUser.setLastName(user.getLastName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());
        existingUser.setRole(user.getRole());

        userService.updateUser(existingUser);

        return "redirect:/users";
    }

    // Delete User
    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return "redirect:/users";
    }

    // ============================
    // BULK UPLOAD USERS
    // ============================

    @PostMapping("/users/upload")
public String uploadUsers(@RequestParam("file") MultipartFile file,
                          RedirectAttributes redirectAttributes) {

    try {

        userService.uploadUsers(file);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Users uploaded successfully!");

    } catch (Exception e) {

        redirectAttributes.addFlashAttribute(
                "errorMessage",
                "Upload failed: " + e.getMessage());
    }

    return "redirect:/users";
}
}