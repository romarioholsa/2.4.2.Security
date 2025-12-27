package example.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import example.model.User;

@Controller
public class UserController {

    @GetMapping("/user")
    public String showUserInfo(@AuthenticationPrincipal User user, Model model) {
        // @AuthenticationPrincipal автоматически достает текущего User из сессии
        model.addAttribute("user", user);
        return "user"; // имя шаблона user.html
    }
}
