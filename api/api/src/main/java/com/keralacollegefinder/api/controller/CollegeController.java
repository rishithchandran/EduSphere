package com.keralacollegefinder.api.controller;

import com.keralacollegefinder.api.model.Application;
import com.keralacollegefinder.api.model.College;
import com.keralacollegefinder.api.repository.CollegeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import java.util.Optional;

@Controller
public class CollegeController {

    @Autowired
    private CollegeRepository collegeRepository;

    @GetMapping("/")
    public String showHomePage() {
        return "index";
    }

    @GetMapping("/find-colleges")
    public String findColleges(@RequestParam String district, Model model) {
        List<College> colleges = collegeRepository.findByDistrict(district);
        model.addAttribute("collegesList", colleges);
        model.addAttribute("selectedDistrict", district);
        return "college-results";
    }

    @GetMapping("/application-form")
    public String showApplicationForm(@RequestParam Integer collegeId, Model model) {
        Optional<College> collegeOptional = collegeRepository.findById(collegeId);

        if (collegeOptional.isPresent()) {
            model.addAttribute("college", collegeOptional.get());
            model.addAttribute("application", new Application());
            return "application-form";
        }
        return "redirect:/";
    }
}