package com.SpringFrame.EventBookingSystem.Controller;

import com.SpringFrame.EventBookingSystem.Service.BookingService;
import com.SpringFrame.EventBookingSystem.Service.EventService;
import com.SpringFrame.EventBookingSystem.model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private EventService eventService;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) return "redirect:/login";

        if (!"ADMIN".equals(user.getRole())) {
            return "redirect:/events";
        }

        model.addAttribute("bookingCount", bookingService.getBookingCountByEvent());
        model.addAttribute("revenue", bookingService.getRevenueByEvent());
        model.addAttribute("topEvent", bookingService.getTopSellingEvent());
        model.addAttribute("soldOutEvents", eventService.getSoldOutEvents());

        return "dashboard";
    }
}