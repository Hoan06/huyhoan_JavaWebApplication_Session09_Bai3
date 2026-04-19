package ra.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class HomeController {
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {
        Cookie themeCookie = new Cookie("app_theme", theme);

        int expiryTime = 30 * 24 * 60 * 60;
        themeCookie.setMaxAge(expiryTime);

        themeCookie.setHttpOnly(true);
        themeCookie.setPath("/");


        response.addCookie(themeCookie);

        return "redirect:/";
    }

    @GetMapping("/")
    public String homePage(
            @CookieValue(value = "app_theme", defaultValue = "light") String currentTheme,
            Model model
    ) {

        model.addAttribute("theme", currentTheme);

        return "home-page";
    }
}
