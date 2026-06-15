package klu.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import klu.model.Ticket;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer> {

    List<Ticket> findByStatus(String status);

    List<Ticket> findByCategory(String category);

    List<Ticket> findByAssignedTo(String assignedTo);
}