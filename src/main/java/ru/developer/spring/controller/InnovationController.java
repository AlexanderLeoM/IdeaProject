package ru.developer.spring.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.developer.spring.model.Innovation;
import ru.developer.spring.model.User;
import ru.developer.spring.service.AuthService;
import ru.developer.spring.service.InnovationService;

import java.util.List;

@Controller
public final class InnovationController {

    private final InnovationService innovationService;
    private final AuthService authService;

    @Autowired
    public InnovationController(InnovationService innovationService, AuthService authService) {
        this.innovationService = innovationService;
        this.authService = authService;
    }

    @GetMapping("/")
    public String getServiceItems(Model model, HttpSession session) {
        if (!authService.isAuthorized(session)) {
            return "auth/welcome";
        }
        User current = authService.getCurrentUser(session);
        List<Innovation> innovations = innovationService.getServiceItems(session);
        model.addAttribute("innovations", innovations);
        model.addAttribute("currentUser", current);
        model.addAttribute("isAdmin", authService.isAdmin(session));
        return "innovation/idea";
    }

    @GetMapping("/add-service")
    public String addServiceForm(HttpSession session) {
        if (!authService.isAuthorized(session)) {
            return "redirect:/auth/login";
        }
        return "innovation/addIdea";
    }

    @PostMapping("/create-service")
    public String createService(
            @RequestParam("nameInnovation") String nameInnovation,
            @RequestParam("relevance") String relevance,
            @RequestParam("solution") String solution,
            @RequestParam("efficiency") String efficiency,
            @RequestParam("building") String building,
            @RequestParam("assetNumber") String assetNumber,
            @RequestParam("author") String author,
            @RequestParam("assisting") String assisting, HttpSession session, Model model) {

        if (!authService.isAuthorized(session)) {
            return "redirect:/auth/login";
        }

        if (nameInnovation == null || nameInnovation.isBlank() || assetNumber == null || assetNumber.isBlank() ||
                relevance == null || relevance.isBlank() || solution == null || solution.isBlank() ||
                efficiency == null || efficiency.isBlank() || building == null || building.isBlank() ||
                author == null || author.isBlank() || assisting == null || assisting.isBlank()
        ) { model.addAttribute("error", "Все поля обязательны для заполнения");
            return "innovation/addIdea";
        }

        if (assetNumber.length() != 9) {
            model.addAttribute("error", "Инвентарный номер (assetNumber) должен содержать ровно 9 символов");
            return "innovation/addIdea";
        }

        innovationService.createServiceItem(nameInnovation, relevance, solution, efficiency,
                building, assetNumber, author, assisting, session);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteInnovation(@PathVariable Long id, HttpSession session, Model model) {
        if (!authService.isAuthorized(session)) {
            return "redirect:/auth/login";
        }
        boolean deleted = innovationService.removeServiceItemById(id, session);
        if (!deleted) {
            model.addAttribute("error", "Не удалось удалить запись (возможно, её нет или у вас нет прав)");
        }
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editInnovationForm(@PathVariable Long id, HttpSession session, Model model) {
        if (!authService.isAuthorized(session)) {
            return "redirect:/auth/login";
        }

        Innovation innovation = innovationService.getById(id, session);
        if (innovation == null) {
            model.addAttribute("error", "Запись не найдена");
            return "redirect:/";
        }

        User current = authService.getCurrentUser(session);
        if (!authService.isAdmin(session) && !innovation.getOwnerId().equals(current.getId())) {
            model.addAttribute("error", "У вас нет прав на редактирование этой записи");
            return "redirect:/";
        }

        model.addAttribute("innovation", innovation);
        return "innovation/editIdea";
    }

    @PostMapping("/update/{id}")
    public String updateInnovation(
            @PathVariable Long id,
            @RequestParam("nameInnovation") String nameInnovation,
            @RequestParam("relevance") String relevance,
            @RequestParam("solution") String solution,
            @RequestParam("efficiency") String efficiency,
            @RequestParam("building") String building,
            @RequestParam("assetNumber") String assetNumber,
            @RequestParam("author") String author,
            @RequestParam("assisting") String assisting,
            HttpSession session,
            Model model) {

        if (!authService.isAuthorized(session)) {
            return "redirect:/auth/login";
        }

        if (nameInnovation == null || nameInnovation.isBlank() || assetNumber == null || assetNumber.isBlank()
                || relevance == null || relevance.isBlank() || solution == null || solution.isBlank()
                || efficiency == null || efficiency.isBlank() || building == null || building.isBlank()
                || author == null || author.isBlank() || assisting == null || assisting.isBlank()) {
            Innovation innovation = innovationService.getById(id, session);
            if (innovation != null) {
                model.addAttribute("innovation", innovation);
                model.addAttribute("error", "Все поля обязательны для заполнения");
                return "innovation/editIdea";
            }
            return "redirect:/";
        }

        if (assetNumber.length() != 9) {
            Innovation innovation = innovationService.getById(id, session);
            if (innovation != null) {
                model.addAttribute("innovation", innovation);
                model.addAttribute("error", "Инвентарный номер (assetNumber) должен содержать ровно 9 символов");
                return "innovation/editIdea";
            }
            return "redirect:/";
        }

        boolean updated = innovationService.updateServiceItem(
                id, nameInnovation, relevance, solution, efficiency, building,
                assetNumber, author, assisting, session
        );

        if (!updated) {
            model.addAttribute("error", "Не удалось обновить запись (возможно, нет прав или запись удалена)");
            Innovation innovation = innovationService.getById(id, session);
            if (innovation != null) {
                model.addAttribute("innovation", innovation);
                return "innovation/editIdea";
            }
            return "redirect:/";
        }

        return "redirect:/";
    }
}