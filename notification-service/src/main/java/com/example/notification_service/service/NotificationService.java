package com.example.notification_service.service;

import com.example.notification_service.model.Notification;
import com.example.notification_service.model.StatutNotification;
import com.example.notification_service.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    public Notification envoyer(Notification notification) {
        try {
            switch (notification.getType()) {
                case EMAIL    -> System.out.println("[EMAIL] → " + notification.getMessage());
                case SMS      -> System.out.println("[SMS] → " + notification.getMessage());
                case WHATSAPP -> System.out.println("[WHATSAPP] → " + notification.getMessage());
            }
            notification.setStatut(StatutNotification.ENVOYEE);
        } catch (Exception e) {
            notification.setStatut(StatutNotification.ECHEC);
        }
        return notificationRepository.save(notification);
    }

    public List<Notification> listerToutes() {
        return notificationRepository.findAll();
    }

    public List<Notification> parUtilisateur(Long utilisateurId) {
        return notificationRepository.findByUtilisateurId(utilisateurId);
    }

    public Optional<Notification> trouverParId(Long id) {
        return notificationRepository.findById(id);
    }
}
