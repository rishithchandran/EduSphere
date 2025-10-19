package com.keralacollegefinder.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "student_name")
    private String studentName;

    @Column(name = "marks_12th")
    private Double marks12th;

    @Column(name = "jee_percentile")
    private Double jeePercentile;

    @Column(name = "percentage_10th")
    private Double percentage10th;

    @Column(name = "passout_year_10th")
    private Integer passoutYear10th;

    @Column(name = "passout_year_12th")
    private Integer passoutYear12th;
    
    @Column(name = "course") // <-- ADD THIS
    private String course;   // <-- ADD THIS

    @ManyToOne
    @JoinColumn(name = "college_id")
    private College college;
}