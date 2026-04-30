package com.SpringFrame.EventBookingSystem.Controller;

import com.SpringFrame.EventBookingSystem.Service.BookingService;
import com.SpringFrame.EventBookingSystem.model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookingController {

	@Autowired
	private BookingService bookingService;

	@PostMapping("/book")
	public String bookTickets(@RequestParam Long eventId, @RequestParam int tickets, HttpSession session, Model model) {

		try {
			User user = (User) session.getAttribute("user");

			if (user == null) {
				return "redirect:/login";
			}

			bookingService.bookTickets(eventId, user.getId(), tickets);

			return "redirect:/events";

		} catch (Exception e) {
			model.addAttribute("error", e.getMessage());
			return "error";
		}
	}

	@GetMapping("/my-bookings")
	public String myBookings(HttpSession session, Model model) {

		User user = (User) session.getAttribute("user");

		if (user == null) {
			return "redirect:/login";
		}

		model.addAttribute("bookings", bookingService.getBookingsByUser(user.getId()));

		return "my-bookings";
	}
}