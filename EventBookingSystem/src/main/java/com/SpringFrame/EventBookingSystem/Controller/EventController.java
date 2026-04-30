package com.SpringFrame.EventBookingSystem.Controller;

import com.SpringFrame.EventBookingSystem.Service.EventService;
import com.SpringFrame.EventBookingSystem.model.Event;
import com.SpringFrame.EventBookingSystem.model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EventController {

    @Autowired
    private EventService eventService;

    @GetMapping("/events")
    public String events(Model model, HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        model.addAttribute("events", eventService.getAllEvents());
        model.addAttribute("user", user);

        return "events";
    }

    @GetMapping("/add-event")
    public String addEventPage(Model model) {
        model.addAttribute("event", new Event());
        return "add-event";
    }

    @PostMapping("/add-event")
    public String saveEvent(@ModelAttribute Event event) {
        eventService.saveEvent(event);
        return "redirect:/events";
    }
}