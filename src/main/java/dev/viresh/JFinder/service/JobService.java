package dev.viresh.JFinder.service;

import dev.viresh.JFinder.model.JobPost;
import dev.viresh.JFinder.repository.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepo jobrepo;

    public void addJob(JobPost post){
        jobrepo.addJob(post);
    }

    public List<JobPost> getAllJobs(){
        return jobrepo.getAllJobs();
    }

    public JobPost getJob(int postId) {
        return jobrepo.getJob(postId);
    }

    public void deleteJob(int postId) {
        jobrepo.deleteJob(postId);
    }

    public void updateJob(JobPost jobPost) {
        jobrepo.updateJob(jobPost);
    }
}
