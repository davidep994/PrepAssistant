package org.example.prepassistant.repositories;

import org.example.prepassistant.entities.JobPosting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobPostingRepository extends JpaRepository<JobPosting, Integer> {
}
