package dev.viresh.JFinder.service;

import dev.viresh.JFinder.model.JobPost;
import dev.viresh.JFinder.repository.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepo jobrepo;

    public void addJob(JobPost post){
        jobrepo.save(post);
    }

    public List<JobPost> getAllJobs(){
        return jobrepo.findAll();
    }

    public JobPost getJob(int postId) {
        return jobrepo.findById(postId).orElse(new JobPost());
    }

    public void deleteJob(int postId) {
        jobrepo.deleteById(postId);
    }

    public void updateJob(JobPost jobPost) {
        jobrepo.save(jobPost);
    }

    public void load(){
        List<JobPost> jobPosts =  new ArrayList<>(Arrays.asList(new JobPost(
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

        jobrepo.saveAll(jobPosts);

    }

    public List<JobPost> searchByKeyword(String keyword) {
        return jobrepo.findByPostDescContainingIgnoreCaseOrOrPostProfileContainingIgnoreCase(keyword, keyword);
    }
}
