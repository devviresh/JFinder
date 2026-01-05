package dev.viresh.JFinder.repository;

import dev.viresh.JFinder.model.JobPost;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class JobRepo {

    private List<JobPost> jobPosts =  new ArrayList<>(Arrays.asList(new JobPost(
                    1,
                    "Java Developer",
                    "Backend developer with strong Java and Spring Boot skills",
                    2,
                    Arrays.asList("Java", "Spring Boot", "Hibernate", "REST API")
            ),
            new JobPost(
                    2,
                    "Frontend Developer",
                    "UI developer experienced with modern frontend frameworks",
                    1,
                    Arrays.asList("JavaScript", "React", "HTML", "CSS", "Tailwind")
            ),
            new JobPost(
                    3,
                    "Full Stack Developer",
                    "Work on both frontend and backend systems",
                    3,
                    Arrays.asList("Java", "Spring Boot", "React", "PostgreSQL")
            ),
            new JobPost(
                    4,
                    "DevOps Engineer",
                    "Maintain CI/CD pipelines and cloud infrastructure",
                    4,
                    Arrays.asList("Docker", "Kubernetes", "AWS", "Jenkins")
            )));

    public List<JobPost> getAllJobs(){
        return jobPosts;
    }

    public void addJob(JobPost post){
        jobPosts.add(post);
    }
}
