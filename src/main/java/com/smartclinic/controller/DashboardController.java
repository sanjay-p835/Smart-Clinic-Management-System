package com.smartclinic.controller;
import com.smartclinic.service.TokenService;import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;
@Controller public class DashboardController {private final TokenService tokens;public DashboardController(TokenService t){tokens=t;}
 @GetMapping("/") public String home(){return "index";} @GetMapping("/login") public String login(){return "index";}
 @GetMapping("/adminDashboard/{token}") public String admin(@PathVariable String token,Model model){if(!tokens.validateToken(token)||!"ADMIN".equals(tokens.getRole(token)))return "redirect:/";model.addAttribute("token",token);return "adminDashboard";}
 @GetMapping("/doctorDashboard/{token}") public String doctor(@PathVariable String token,Model model){if(!tokens.validateToken(token)||!"DOCTOR".equals(tokens.getRole(token)))return "redirect:/";model.addAttribute("token",token);return "doctorDashboard";}
 @GetMapping("/patientDashboard/{token}") public String patient(@PathVariable String token,Model model){if(!tokens.validateToken(token)||!"PATIENT".equals(tokens.getRole(token)))return "redirect:/";model.addAttribute("token",token);return "patientDashboard";}
}
