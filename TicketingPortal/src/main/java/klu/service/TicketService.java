package klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import klu.model.Ticket;
import klu.model.User;
import klu.repository.TicketRepository;
import klu.repository.UserRepository;

@Service
public class TicketService {

    @Autowired
    private TicketRepository repo;

    @Autowired
    private UserRepository userRepo;

    // Get All Tickets
    public List<Ticket> getAllTickets() {
        return repo.findAll();
    }

    // Get Ticket By ID
    public Ticket getTicketById(int id) {

        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    // Create Ticket
    public Ticket createTicket(Ticket ticket) {

        validateStatus(ticket.getStatus());

        return repo.save(ticket);
    }

    // Create Ticket For Specific User
    public Ticket createTicketForUser(Integer userId, Ticket ticket) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        validateStatus(ticket.getStatus());

        ticket.setUser(user);

        return repo.save(ticket);
    }

    // Update Ticket
    public Ticket updateTicket(int id, Ticket ticket) {

        Ticket existingTicket = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        validateStatus(ticket.getStatus());

        existingTicket.setTitle(ticket.getTitle());
        existingTicket.setDescription(ticket.getDescription());
        existingTicket.setCategory(ticket.getCategory());
        existingTicket.setStatus(ticket.getStatus());
        existingTicket.setAssignedTo(ticket.getAssignedTo());

        return repo.save(existingTicket);
    }

    // Delete Ticket
    public void deleteTicket(int id) {

        Ticket ticket = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        repo.delete(ticket);
    }

    // Search By Status
    public List<Ticket> getTicketsByStatus(String status) {

        return repo.findByStatus(status);
    }

    // Search By Category
    public List<Ticket> getTicketsByCategory(String category) {

        return repo.findByCategory(category);
    }

    // Search By AssignedTo
    public List<Ticket> getTicketsByAssignedTo(String assignedTo) {

        return repo.findByAssignedTo(assignedTo);
    }

    // Validation Method
    private void validateStatus(String status) {

        if (!(status.equals("OPEN") ||
              status.equals("IN_PROGRESS") ||
              status.equals("CLOSED"))) {

            throw new RuntimeException("Invalid Status");
        }
    }
}