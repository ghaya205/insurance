package com.insurance.service;

import com.insurance.dao.FileDao;
import com.insurance.entity.HouseSubscription;
import com.insurance.entity.Status;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class HouseSubscriptionService {

    private static final double BASE_RATE  = 0.005; // 0.5% of surface value
    private static final double ADMIN_FEES = 20.0;
    private static final double TAX_RATE   = 0.19;

    private final FileDao<HouseSubscription> dao = new FileDao<>("data/house_subscriptions.dat");
    private long nextId = 1;

    public HouseSubscriptionService() {
        List<HouseSubscription> list = dao.loadAll();
        if (!list.isEmpty())
            nextId = list.stream().mapToLong(HouseSubscription::getId).max().orElse(0) + 1;
    }

    public List<HouseSubscription> getAll() { return dao.loadAll(); }

    public List<HouseSubscription> getByUserId(long userId) {
        return dao.loadAll().stream()
                .filter(s -> s.getUserId() == userId)
                .collect(Collectors.toList());
    }

    public List<HouseSubscription> getByStatus(String statusLabel) {
        return dao.loadAll().stream()
                .filter(s -> statusLabel.equalsIgnoreCase(s.getStatusLabel()))
                .collect(Collectors.toList());
    }

    public Optional<HouseSubscription> findById(long id) {
        return dao.loadAll().stream().filter(s -> s.getId() == id).findFirst();
    }

    public void save(HouseSubscription sub) {
        // Calculate financials
        double base = sub.getSurfaceArea() * 1000 * BASE_RATE; // surface in m² × estimated value/m²
        double extras = 0;
        if (sub.isCoverageFire())       extras += sub.getCoverageFireAmount();
        if (sub.isCoverageTheft())      extras += sub.getCoverageTheftAmount();
        if (sub.isCoverageWaterDamage()) extras += sub.getCoverageWaterDamageAmount();
        double totalHT  = base + extras * 0.01 + ADMIN_FEES;
        double totalTTC = totalHT * (1 + TAX_RATE);
        sub.setTotalTTC(totalTTC);
        sub.setMonthlyPayment(totalTTC / 12);

        List<HouseSubscription> list = dao.loadAll();
        if (sub.getId() == 0) {
            sub.setId(nextId++);
            sub.setStatusLabel(Status.PENDING);
        }
        list.removeIf(s -> s.getId() == sub.getId());
        list.add(sub);
        dao.saveAll(list);
    }

    public boolean updateStatus(long id, String newStatus) {
        List<HouseSubscription> list = dao.loadAll();
        for (HouseSubscription s : list) {
            if (s.getId() == id) {
                s.setStatusLabel(newStatus);
                dao.saveAll(list);
                return true;
            }
        }
        return false;
    }

    public boolean delete(long id) {
        List<HouseSubscription> list = dao.loadAll();
        boolean removed = list.removeIf(s -> s.getId() == id);
        if (removed) dao.saveAll(list);
        return removed;
    }
}
