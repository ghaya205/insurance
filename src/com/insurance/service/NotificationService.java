package com.insurance.service;

import com.insurance.dao.FileDao;
import com.insurance.entity.Notification;

import java.util.List;
import java.util.stream.Collectors;

public class NotificationService {

    private final FileDao<Notification> dao = new FileDao<>("data/notifications.dat");
    private long nextId = 1;

    public NotificationService() {
        List<Notification> list = dao.loadAll();
        if (!list.isEmpty())
            nextId = list.stream().mapToLong(Notification::getId).max().orElse(0) + 1;
    }

    public void send(long userId, String message) {
        List<Notification> list = dao.loadAll();
        list.add(new Notification(nextId++, userId, message));
        dao.saveAll(list);
    }

    public List<Notification> getForUser(long userId) {
        return dao.loadAll().stream()
                .filter(n -> n.getUserId() == userId)
                .collect(Collectors.toList());
    }

    public List<Notification> getUnseenForUser(long userId) {
        return getForUser(userId).stream()
                .filter(n -> !n.isSeen())
                .collect(Collectors.toList());
    }

    public void markAllSeen(long userId) {
        List<Notification> list = dao.loadAll();
        list.stream().filter(n -> n.getUserId() == userId).forEach(n -> n.setSeen(true));
        dao.saveAll(list);
    }
}
