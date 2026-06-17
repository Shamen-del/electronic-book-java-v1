package com.example.demo.student;

import com.fasterxml.jackson.annotation.JsonIgnore;
import javax.persistence.*;

import static javax.persistence.GenerationType.SEQUENCE;

@Entity(name = "StudentIdCard")
@Table(
        name = "student_id_card",
        uniqueConstraints = {
            @UniqueConstraint(name = "student_card_number_unique", columnNames = "card_number")
        }
)
public class StudentIdCard {

    @Id
    @SequenceGenerator(
            name = "student_card_id_sequence",
            sequenceName = "student_card_id_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "student_card_id_sequence"

    )
    @Column(name = "id", updatable = false)
    private Long studentCardId;

    @Column(
            name = "card_number",
            nullable = false
    )
    private String cardNumber;

    @JsonIgnore
    @OneToOne
    @JoinColumn(
            name = "student_id",
            referencedColumnName = "id",
            foreignKey = @ForeignKey(name = "student_id_card_student_id_fk")
    )
    private Student student;

    public StudentIdCard(){}

    public StudentIdCard(String cardNumber, Student student){
        this.cardNumber = cardNumber;
        this.student = student;
    }

    // Getters
    public Long getStudentCardId() { return studentCardId; }
    public String getCardNumber() { return cardNumber; }
    public Student getStudent() { return student; }

    // Setters
    public void setCardNumber(String cardNumber){
        this.cardNumber = cardNumber;
    }
    public void setStudent(Student student){
        this.student = student;
    }
}