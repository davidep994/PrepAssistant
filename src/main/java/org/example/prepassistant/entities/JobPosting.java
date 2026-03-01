package org.example.prepassistant.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobPosting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String roleTitle;

    // One Job Posting has Many Questions
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "jobPosting")
    private List<InterviewQuestion> questions = new ArrayList<>();
}
