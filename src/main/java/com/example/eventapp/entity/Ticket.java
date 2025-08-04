package com.example.eventapp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tickets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Column(nullable = false)
    private String seatNumber; 

    private boolean purchased = false;
    private boolean scanned = false;

    @ManyToOne
    @JoinColumn(name = "purchased_by")
    private User purchasedBy; 
}
