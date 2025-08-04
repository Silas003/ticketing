package com.example.eventapp.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EventDto {
    private String name;
    private String description;
    private LocalDateTime eventDate;
    private String location;
}
