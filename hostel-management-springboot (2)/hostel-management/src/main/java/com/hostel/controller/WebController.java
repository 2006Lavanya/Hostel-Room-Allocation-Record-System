package com.hostel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String index() { return "redirect:/login"; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/dashboard")
    public String dashboard() { return "dashboard"; }

    @GetMapping("/students")
    public String students() { return "students"; }

    @GetMapping("/rooms")
    public String rooms() { return "rooms"; }

    @GetMapping("/allocations")
    public String allocations() { return "allocations"; }

    @GetMapping("/fees")
    public String fees() { return "fees"; }

    @GetMapping("/reports")
    public String reports() { return "reports"; }

    @GetMapping("/waiting-list")
    public String waitingList() { return "waiting-list"; }

    @GetMapping("/admins")
    public String admins() { return "admins"; }
}
