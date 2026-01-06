package dev.viresh.JFinder.controller;

import dev.viresh.JFinder.model.JobPost;
import dev.viresh.JFinder.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
public class JFinderRestController {

    @Autowired
    private JobService jobService;

    @GetMapping("jobposts")
    public List<JobPost> getAllJobs(){
        return jobService.getAllJobs();
    }

    @GetMapping("jobpost/{postId}")
    public JobPost getJob(@PathVariable("postId") int postId){ //Redundant if only one path variable is present
        return jobService.getJob(postId);
    }

    @PostMapping("jobpost")
    public JobPost addJob(@RequestBody JobPost jobPost){
        jobService.addJob(jobPost);
        return jobService.getJob(jobPost.getPostId());
    }

    @PutMapping("jobpost")
    public JobPost updateJob(@RequestBody JobPost jobPost){
        jobService.updateJob(jobPost);
        return jobService.getJob(jobPost.getPostId());
    }

    @DeleteMapping("jobpost/{postId}")
    public String deleteJob(@PathVariable int postId){
        jobService.deleteJob(postId);
        return "JobPost is Deleted";
    }

    @GetMapping("jobposts/search/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable String keyword){
        return jobService.searchByKeyword(keyword);
    }

    @GetMapping("load")
    public String load(){
        jobService.load();
        return "success";
    }


}
