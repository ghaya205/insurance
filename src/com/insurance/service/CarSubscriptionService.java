package com.insurance.service;

import com.insurance.dao.FileDao;
import com.insurance.entity.CarSubscription;
import com.insurance.entity.Status;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CarSubscriptionService {

    private static final double TAX_RATE   = 0.19;
    private static final double ADMIN_FEES = 25.0;

    private final FileDao<CarSubscription> dao = new FileDao<>("data/car_subscriptions.dat");
    private long nextId = 1;

    public CarSubscriptionService() {
        List<CarSubscription> list = dao.loadAll();
        if (!list.isEmpty())
            nextId = list.stream().mapToLong(CarSubscription::getId).max().orElse(0) + 1;
    }

    public List<CarSubscription> getAll() { return dao.loadAll(); }

    public List<CarSubscription> getByUserId(long userId) {
        return dao.loadAll().stream()
                .filter(s -> s.getUserId() == userId)
                .collect(Collectors.toList());
    }

    public List<CarSubscription> getByStatus(String statusLabel) {
        return dao.loadAll().stream()
                .filter(s -> statusLabel.equalsIgnoreCase(s.getStatusLabel()))
                .collect(Collectors.toList());
    }

    public Optional<CarSubscription> findById(long id) {
        return dao.loadAll().stream().filter(s -> s.getId() == id).findFirst();
    }

    public void save(CarSubscription sub) {
        // Auto-calculate financials
        double totalHT = sub.getCarCost();
        double taxes = totalHT * TAX_RATE;
        double totalTTC = totalHT + taxes + ADMIN_FEES;
        sub.setTotalHT(totalHT);
        sub.setTaxes(taxes);
        sub.setAdminFees(ADMIN_FEES);
        sub.setTotalTTC(totalTTC);
        sub.setMonthlyPayment(totalTTC / 12);

        List<CarSubscription> list = dao.loadAll();
        if (sub.getId() == 0) {
            sub.setId(nextId++);
            sub.setStatusLabel(Status.PENDING);
        }
        list.removeIf(s -> s.getId() == sub.getId());
        list.add(sub);
        dao.saveAll(list);
    }

    public boolean updateStatus(long id, String newStatus) {
        List<CarSubscription> list = dao.loadAll();
        for (CarSubscription s : list) {
            if (s.getId() == id) {
                s.setStatusLabel(newStatus);
                dao.saveAll(list);
                return true;
            }
        }
        return false;
    }

    public boolean delete(long id) {
        List<CarSubscription> list = dao.loadAll();
        boolean removed = list.removeIf(s -> s.getId() == id);
        if (removed) dao.saveAll(list);
        return removed;
    }
}
