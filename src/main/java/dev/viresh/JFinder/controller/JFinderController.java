package dev.viresh.JFinder.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class JFinderController {

    @RequestMapping({"/", "home"})
    public String home(){
        return "home";
    }




}
