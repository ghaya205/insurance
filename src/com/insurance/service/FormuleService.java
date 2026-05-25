package com.insurance.service;

import com.insurance.dao.FileDao;
import com.insurance.entity.Formule;

import java.util.List;
import java.util.Optional;

public class FormuleService {

    private final FileDao<Formule> dao = new FileDao<>("data/formules.dat");
    private long nextId = 1;

    public FormuleService() {
        List<Formule> formules = dao.loadAll();
        if (formules.isEmpty()) {
            // Seed default formulas
            Formule basic = new Formule(nextId++, "Basic", "Essential car cover", 500.0);
            basic.setCoverageVol(true); basic.setCoverageVolAmount(5000);

            Formule standard = new Formule(nextId++, "Standard", "Standard coverage", 900.0);
            standard.setCoverageVol(true); standard.setCoverageVolAmount(10000);
            standard.setCoverageIncendie(true); standard.setCoverageIncendieAmount(8000);

            Formule premium = new Formule(nextId++, "Premium", "Full coverage", 1500.0);
            premium.setCoverageDeces(true); premium.setCoverageDecesAmount(50000);
            premium.setCoverageVol(true); premium.setCoverageVolAmount(20000);
            premium.setCoverageIncendie(true); premium.setCoverageIncendieAmount(15000);
            premium.setCoverageBrisGlace(true); premium.setCoverageBrisGlaceAmount(3000);

            formules.add(basic); formules.add(standard); formules.add(premium);
            dao.saveAll(formules);
        } else {
            nextId = formules.stream().mapToLong(Formule::getId).max().orElse(0) + 1;
        }
    }

    public List<Formule> getAllFormules() { return dao.loadAll(); }

    public Optional<Formule> findById(long id) {
        return dao.loadAll().stream().filter(f -> f.getId() == id).findFirst();
    }

    public void save(Formule f) {
        List<Formule> list = dao.loadAll();
        if (f.getId() == 0) f.setId(nextId++);
        list.removeIf(x -> x.getId() == f.getId());
        list.add(f);
        dao.saveAll(list);
    }

    public boolean delete(long id) {
        List<Formule> list = dao.loadAll();
        boolean removed = list.removeIf(f -> f.getId() == id);
        if (removed) dao.saveAll(list);
        return removed;
    }
}
