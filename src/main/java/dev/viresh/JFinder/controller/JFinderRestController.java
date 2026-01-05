package dev.viresh.JFinder.controller;

import dev.viresh.JFinder.model.JobPost;
import dev.viresh.JFinder.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class JFinderRestController {

    @Autowired
    private JobService jobService;


}
