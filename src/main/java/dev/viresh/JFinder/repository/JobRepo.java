package dev.viresh.JFinder.repository;

import dev.viresh.JFinder.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {

    List<JobPost> findByPostDescContainingIgnoreCaseOrOrPostProfileContainingIgnoreCase(String postDesc, String postProfile);
}
