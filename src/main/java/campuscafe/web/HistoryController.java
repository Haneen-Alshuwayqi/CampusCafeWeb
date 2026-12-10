package campuscafe.web;

import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// The My orders page: the logged-in user's saved orders, newest first.
@Controller
public class HistoryController {
    private final CafeStore store;

    public HistoryController(CafeStore store) {
        this.store = store;
    }

    @GetMapping("/history")
    public String historyPage(Principal principal, Model model) {
        model.addAttribute("records", store.getHistory().findByUsername(principal.getName()));
        model.addAttribute("page", "history");
        return "history";
    }
}
