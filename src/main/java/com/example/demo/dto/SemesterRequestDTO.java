package com.example.demo.dto;

import java.time.LocalDateTime;

public class SemesterRequestDTO {
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    // Getters
    public LocalDateTime getStartDate() { return startDate; }
    public LocalDateTime getEndDate() { return endDate; }

    // Setters
    public void setStartDate(LocalDateTime startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDateTime endDate) { this.endDate = endDate; }
}
