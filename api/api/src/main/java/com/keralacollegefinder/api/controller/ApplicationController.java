package com.keralacollegefinder.api.controller;
import org.springframework.ui.Model;
import java.util.List;
import com.keralacollegefinder.api.model.Application;
import com.keralacollegefinder.api.model.College;
import com.keralacollegefinder.api.repository.ApplicationRepository;
import com.keralacollegefinder.api.repository.CollegeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private CollegeRepository collegeRepository;

    @PostMapping("/submit-application")
    public String submitApplication(Application application, @RequestParam Integer collegeId) {
        College college = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid college Id:" + collegeId));
        
        application.setCollege(college);
        applicationRepository.save(application);

        return "redirect:/applications";
    }
    @GetMapping("/applications")
    public String viewApplications(Model model) {
        List<Application> applicationList = applicationRepository.findAll();
        model.addAttribute("applications", applicationList);
        return "applications-list";
    }
    @GetMapping("/applications/delete")
    public String deleteApplication(@RequestParam Integer id) {
        applicationRepository.deleteById(id);
        return "redirect:/applications";
    }
    @GetMapping("/applications/edit")
    public String showEditForm(@RequestParam Integer id, Model model) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid application Id:" + id));

        // We also need the list of all colleges for the dropdown
        List<College> collegeList = collegeRepository.findAll();

        model.addAttribute("application", application);
        model.addAttribute("colleges", collegeList);
        return "edit-application-form";
    }
    @PostMapping("/applications/update")
    public String updateApplication(Application application) {
        // Because the application object has an ID, .save() will perform an UPDATE instead of an INSERT
        applicationRepository.save(application);
        return "redirect:/applications";
}
    @GetMapping("/submission-success")
    public String showSuccessPage() {
        return "submission-success";
    }
}