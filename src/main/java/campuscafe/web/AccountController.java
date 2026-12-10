package campuscafe.web;

import java.security.Principal;
import java.util.List;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Shows the login and register pages and creates new accounts.
// Spring Security itself checks the password on POST /login and handles POST /logout.
@Controller
public class AccountController {
    private final JdbcUserDetailsManager users;
    private final PasswordEncoder passwordEncoder;

    public AccountController(JdbcUserDetailsManager users, PasswordEncoder passwordEncoder) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage(Principal principal) {
        if (principal != null) {
            return "redirect:/order";
        }
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Principal principal) {
        if (principal != null) {
            return "redirect:/order";
        }
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam(name = "username", defaultValue = "") String username,
                           @RequestParam(name = "password", defaultValue = "") String password,
                           @RequestParam(name = "confirmPassword", defaultValue = "") String confirmPassword,
                           Model model, RedirectAttributes flash) {
        username = username.trim();
        String error = null;
        if (!username.matches("[A-Za-z0-9_.]{3,20}")) {
            error = "Username must be 3-20 characters: letters, numbers, dots or underscores.";
        } else if (password.length() < 6) {
            error = "Password must be at least 6 characters.";
        } else if (!password.equals(confirmPassword)) {
            error = "The two passwords do not match.";
        } else if (users.userExists(username)) {
            error = "This username is already taken.";
        }
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("username", username);
            return "register";
        }

        users.createUser(User.withUsername(username)
                .password(passwordEncoder.encode(password))
                .roles("USER")
                .build());
        flash.addFlashAttribute("notes", List.of("Account created. Please log in."));
        return "redirect:/login";
    }
}
