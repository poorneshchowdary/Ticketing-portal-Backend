package klu.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ticketId;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    private String category;

    @NotBlank(message = "Status is required")
    private String status;

    private String assignedTo;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Default Constructor
    public Ticket() {

    }

    // Parameterized Constructor
    public Ticket(Integer ticketId, String title, String description,
                  String category, String status,
                  String assignedTo, User user) {

        this.ticketId = ticketId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.status = status;
        this.assignedTo = assignedTo;
        this.user = user;
    }

    // Getters and Setters

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}