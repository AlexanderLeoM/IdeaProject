package ru.developer.spring.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.developer.spring.model.LoginForm;
import ru.developer.spring.model.RegistrationForm;
import ru.developer.spring.service.AuthService;
import ru.developer.spring.service.UserService;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private static final String LOGIN_FORM_TEMPLATE_PATH = "auth/login";
    private static final String REG_FORM_TEMPLATE_PATH = "auth/registration";


    private final AuthService authService;
    private final UserService userService;

    @Autowired
    public AuthController(AuthService authService, UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm("", "", ""));

        return REG_FORM_TEMPLATE_PATH;
    }

    @PostMapping("/register")
    public String register(@Valid RegistrationForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return REG_FORM_TEMPLATE_PATH;
        }

        boolean success = userService.register(form.username(), form.email(), form.password());
        if (!success) {
            model.addAttribute("registrationForm", new RegistrationForm());
            model.addAttribute("error", "Пользователь с таким именем уже существует");
            return REG_FORM_TEMPLATE_PATH;
        }
        return "redirect:/auth/login";
    }

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        var emptyLoginForm = new LoginForm("", "");
        model.addAttribute("loginForm", emptyLoginForm);

        return LOGIN_FORM_TEMPLATE_PATH;
    }

    @PostMapping("/login")
    public String login(@Valid LoginForm loginForm, BindingResult bindingResult, HttpSession session, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("error", "Проверьте правильность заполнения полей");
            return LOGIN_FORM_TEMPLATE_PATH;
        }
        var user = userService.authenticate(loginForm.username(), loginForm.password());
        if (user == null) {
            model.addAttribute("error", "Неверный логин или пароль");
            return LOGIN_FORM_TEMPLATE_PATH;
        }
        authService.authorize(session, user);
        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        authService.logout(session);
        return "redirect:/auth/login";
    }
}