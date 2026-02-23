package com.carshowroom.DK3Cars.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping({"/", "/staff-dashboard"})
    public String staffDashboard() {
        return "staff-dashboard";
    }

    @GetMapping("/vehicle")
    public String vehicle() {
        return "vehicle";
    }

    @GetMapping("/booking")
    public String booking() {
        return "booking";
    }

    @GetMapping("/payment")
    public String payment() {
        return "payment";
    }

     @GetMapping("/available-car")
    public String available_car() {
        return "Available-cars";
    }
 @GetMapping("/user")
    public String user() {
        return "user";
    }

}
