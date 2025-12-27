package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Ticket {
    @Id
    @GeneratedValue
    private Long ticketId;
    private String subject;
    private String description;
    private String assignedTo;
    private String status;
    
    public Ticket() {}
    
    public Ticket(Long ticketId, String subject, String description, String assignedTo, String status) {
        this.ticketId = ticketId;
        this.subject = subject;
        this.description = description;
        this.assignedTo = assignedTo;
        this.status = status;
    }
    
    public Long getTicketId() {
        return ticketId;
    }
    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getAssignedTo() {
        return assignedTo;
    }
    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
