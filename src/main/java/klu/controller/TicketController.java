package klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import klu.model.Ticket;
import klu.service.TicketService;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    TicketService service;

    @GetMapping
    public List<Ticket> getAllTickets() {
        return service.getAllTickets();
    }

    @GetMapping("/{id}")
    public Ticket getTicketById(@PathVariable int id) {
        return service.getTicketById(id);
    }

    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket) {
        return service.createTicket(ticket);
    }

    @PutMapping("/{id}")
    public Ticket updateTicket(@PathVariable int id,
                               @RequestBody Ticket ticket) {

        return service.updateTicket(id, ticket);
    }

    @DeleteMapping("/{id}")
    public String deleteTicket(@PathVariable int id) {

        service.deleteTicket(id);

        return "Ticket Deleted Successfully";
    }
    
    // Get Tickets By Status
    @GetMapping("/tickets/status/{status}")
    public List<Ticket> getTicketsByStatus(@PathVariable String status) {

        return service.getTicketsByStatus(status);
    }

    // Get Tickets By Category
    @GetMapping("/tickets/category/{category}")
    public List<Ticket> getTicketsByCategory(@PathVariable String category) {

        return service.getTicketsByCategory(category);
    }

    // Get Tickets By Assigned User
    @GetMapping("/tickets/assigned/{assignedTo}")
    public List<Ticket> getTicketsByAssignedTo(@PathVariable String assignedTo) {

        return service.getTicketsByAssignedTo(assignedTo);
    }
    
    @PostMapping("/user/{userId}")
    public Ticket createTicketForUser(@PathVariable Integer userId,
                                      @RequestBody Ticket ticket) {

        return service.createTicketForUser(userId, ticket);
    }
    
    @GetMapping("/mytickets")
    public List<Ticket> getMyTickets(
            @RequestHeader("token") String token) {

        return service.getAllTickets();
    }
}