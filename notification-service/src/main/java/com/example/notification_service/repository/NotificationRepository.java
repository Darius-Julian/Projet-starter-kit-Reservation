package com.example.notification_service.repository;

import com.example.notification_service.model.Notification;
import com.example.notification_service.model.StatutNotification;
import com.example.notification_service.model.TypeNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUtilisateurId(Long utilisateurId);
    List<Notification> findByStatut(StatutNotification statut);
    List<Notification> findByType(TypeNotification type);
}
