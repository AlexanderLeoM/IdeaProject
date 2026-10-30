package ru.developer.spring.service.implementation;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.developer.spring.model.Innovation;
import ru.developer.spring.model.User;
import ru.developer.spring.repository.InnovationRepository;
import ru.developer.spring.service.AuthService;
import ru.developer.spring.service.InnovationService;

import java.util.List;

@Service
public class InnovationServiceImpl implements InnovationService {

    private final InnovationRepository innovationRepository;
    private final AuthService authService;

    @Autowired
    public InnovationServiceImpl(InnovationRepository innovationRepository, AuthService authService) {
        this.innovationRepository = innovationRepository;
        this.authService = authService;
    }

    @Override
    public List<Innovation> getServiceItems(HttpSession session) {
        if (authService.isAdmin(session)) {
            return innovationRepository.findAll();
        } else {
            User user = authService.getCurrentUser(session);
            if (user == null) return List.of();
            return innovationRepository.findByOwnerId(user.getId());
        }
    }

    @Override
    public Innovation createServiceItem
            (String nameInnovation,
             String relevance,
             String solution,
             String efficiency,
             String building,
             String assetNumber,
             String author,
             String assisting,
             HttpSession session
             ) {
        User owner = authService.getCurrentUser(session);
        if (owner == null) throw new IllegalStateException("Неавторизованный пользователь");

        Innovation innovation = new Innovation();
        innovation.setNameInnovation(nameInnovation);
        innovation.setRelevance(relevance);
        innovation.setSolution(solution);
        innovation.setEfficiency(efficiency);
        innovation.setBuilding(building);
        innovation.setAssetNumber(assetNumber);
        innovation.setAuthor(author);
        innovation.setAssisting(assisting);
        innovation.setOwnerId(owner.getId());

        return innovationRepository.save(innovation);
    }

    @Override
    public boolean removeServiceItemById(Long id, HttpSession session) {
        var opt = innovationRepository.findById(id);
        if (opt.isEmpty()) return false;
        var item = opt.get();
        User current = authService.getCurrentUser(session);
        if (current == null) return false;
        if (!authService.isAdmin(session) && !item.getOwnerId().equals(current.getId())) {
            return false;
        }
        innovationRepository.deleteById(id);
        return true;
    }

    @Override
    public Innovation getById(Long id, HttpSession session) {
        var opt = innovationRepository.findById(id);
        return opt.orElse(null);
    }

    @Override
    public boolean updateServiceItem(Long id,
                                     String nameInnovation,
                                     String relevance,
                                     String solution,
                                     String efficiency,
                                     String building,
                                     String assetNumber,
                                     String author,
                                     String assisting,
                                     HttpSession session) {

        var opt = innovationRepository.findById(id);
        if (opt.isEmpty()) {
            return false;
        }

        Innovation item = opt.get();
        User current = authService.getCurrentUser(session);


        if (current == null) {
            return false;
        }


        if (!authService.isAdmin(session) && !item.getOwnerId().equals(current.getId())) {
            return false;
        }

        item.setNameInnovation(nameInnovation);
        item.setRelevance(relevance);
        item.setSolution(solution);
        item.setEfficiency(efficiency);
        item.setBuilding(building);
        item.setAssetNumber(assetNumber);
        item.setAuthor(author);
        item.setAssisting(assisting);

        innovationRepository.save(item);
        return true;
    }

}
