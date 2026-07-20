package com.example.demo.semester;

import javax.persistence.Entity;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity(name = "Semester")
@Table(name = "semester")
public class Semester {
    @SequenceGenerator(
            name = "semester_sequence_generator",
            sequenceName = "semester_sequence_generator",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "semester_sequence_generator",
            strategy = GenerationType.SEQUENCE
    )
    @Id
    private Long id;

    @Column(
            name = "start_date",
            nullable = false
    )
    private LocalDateTime startDate;

    @Column(
            name = "end_date",
            nullable = false
    )
    private LocalDateTime endDate;

    public Semester() {}

    public Semester(LocalDateTime startDate, LocalDateTime endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters
    public Long getId() { return id; }
    public LocalDateTime getStartDate() { return startDate; }
    public LocalDateTime getEndDate() { return endDate; }

    public String getName() {
        int month = startDate.getMonthValue();
        int year = startDate.getYear();
        String seasonName = switch (month) {
            case 1, 2, 3, 4, 5 -> "Spring";
            case 6, 7, 8 -> "Summer";
            case 9, 10, 11, 12 -> "Fall";
            default -> null;
        };
        return seasonName + " " + year;
    }

    // Setters
    public void setStartDate(LocalDateTime startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDateTime endDate) { this.endDate = endDate; }
}