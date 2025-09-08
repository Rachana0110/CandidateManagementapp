package com.candidate.managementapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.candidate.managementapp.Service.ApplicationService;
import com.candidate.managementapp.Service.LoginService;
import com.candidate.managementapp.Service.RegisterService;
import com.candidate.managementapp.model.Application;
import com.candidate.managementapp.model.Login;
import com.candidate.managementapp.model.Register;

import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
public class CandidateController {

    @Autowired
    private RegisterService registerService;

    @Autowired
    private LoginService loginService;

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private JavaMailSender mailSender;

    // 1. Index page
    @GetMapping("/")
    public String showIndexPage() {
        return "index";
    }

    // 2. Registration page
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("register", new Register());
        return "register";
    }

    // 3. Registration submit
    @PostMapping("/register")
    public String registerCandidate(@ModelAttribute("register") Register register, RedirectAttributes redirectAttributes) {
        if (registerService.findByUsername(register.getUsername()) != null ||
            registerService.findByEmail(register.getEmail()) != null) {
            redirectAttributes.addFlashAttribute("error", "User already registered with this username or email!");
            return "redirect:/register";
        }

        registerService.saveCandidate(register);
        sendEmail(register.getEmail(), register.getFullname(), "Registration successful!");
        redirectAttributes.addFlashAttribute("message", "Registration successful! Please login below.");
        return "redirect:/login";
    }

    // 4. Login page
    @GetMapping("/login")
    public String showLoginPage(Model model, HttpSession session) {
        if (!model.containsAttribute("login")) {
            model.addAttribute("login", new Login());
        }
        return "login";
    }

    // 5. Login submit
    @PostMapping("/login")
    public String loginCandidate(@ModelAttribute("login") Login login, Model model, HttpSession session) {
        boolean isAuthenticated = loginService.authenticate(login.getUsername(), login.getPassword());

        if (isAuthenticated) {
            session.setAttribute("loggedInUser", login.getUsername());

            // Redirect to previous page if exists
            String redirectUrl = (String) session.getAttribute("redirectAfterLogin");
            if (redirectUrl != null) {
                session.removeAttribute("redirectAfterLogin");
                return "redirect:" + redirectUrl;
            }

            // Default redirect after login
            return "redirect:/application";
        } else {
            model.addAttribute("error", "Invalid username or password!");
            return "login";
        }
    }

    // 6. Apply Now / Candidate Form submit (login required)
    @PostMapping("/submitApplication")
    public String submitApplication(@ModelAttribute("application") Application application, HttpSession session, Model model) {
        String loggedInUser = (String) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            model.addAttribute("error", "Please login to submit an application.");
            model.addAttribute("login", new Login());
            return "login";
        }

        applicationService.saveApplication(application);

        sendEmail(application.getEmail(), application.getFullName(),
            "You have successfully submitted the application form.\n" +
            "If you want to edit or delete the form, please visit the Candidate List page.");

        return "redirect:/";
    }

    // 7. View Candidate List
    @GetMapping("/candidateList")
    public String viewCandidateList(Model model) {
        model.addAttribute("applications", applicationService.getAllApplications());
        return "candidateList";
    }

    // 8. Delete Application - open to all users
    @GetMapping("/deleteApplication")
    public String deleteApplication(@RequestParam("id") int id) {
        applicationService.deleteApplicationById(id);
        return "redirect:/candidateList";
    }

    // 9. Application form (Apply Now) - login required
    @GetMapping("/application")
    public String showApplicationForm(HttpSession session, Model model) {
        String loggedInUser = (String) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            // Store redirect URL and send to login
            session.setAttribute("redirectAfterLogin", "/application");
            model.addAttribute("error", "Please login to access the application form.");
            model.addAttribute("login", new Login());
            return "login";
        }

        model.addAttribute("application", new Application());
        return "candidateForm"; // Thymeleaf form for applying
    }

    // 10. Edit Application - open to all users
    @GetMapping("/candidateForm")
    public String editApplication(@RequestParam(value="id", required=false) Integer id, Model model) {
        if (id != null) {
            Optional<Application> appOpt = applicationService.getApplicationById(id);
            model.addAttribute("application", appOpt.orElse(new Application()));
        } else {
            model.addAttribute("application", new Application());
        }
        return "candidateForm";
    }

    // 11. Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // Helper method for sending emails
    private void sendEmail(String toEmail, String fullname, String bodyMessage) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Candidate Management App Notification");
        message.setText("Hello " + fullname + ",\n\n" + bodyMessage + "\n\nRegards,\nCandidate Management App");
        mailSender.send(message);
    }
}
