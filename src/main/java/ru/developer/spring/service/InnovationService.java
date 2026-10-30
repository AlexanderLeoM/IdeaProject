package ru.developer.spring.service;

import jakarta.servlet.http.HttpSession;
import ru.developer.spring.model.Innovation;

import java.util.List;

public interface InnovationService {
    List<Innovation> getServiceItems(HttpSession session);
    Innovation createServiceItem(String nameInnovation,
                                 String relevance,
                                 String solution,
                                 String efficiency,
                                 String building,
                                 String assetNumber,
                                 String author,
                                 String assisting,
                                 HttpSession session);

boolean removeServiceItemById(Long id, HttpSession session);
    Innovation getById(Long id, HttpSession session);

    boolean updateServiceItem(Long id, String nameInnovation, String relevance, String solution,
                              String efficiency, String building, String assetNumber,
                              String author, String assisting, HttpSession session);
}
