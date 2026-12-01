package com.siaga.service;

import com.siaga.model.Logistik;
import com.siaga.repository.LogistikRepository;

import java.util.List;

public class LogistikService {
    private final LogistikRepository repo = new LogistikRepository();

    public List<Logistik> getAll() { return repo.findAll(); }
    public Logistik getById(int id) { return repo.findById(id); }

    public int create(Logistik l) { return repo.insert(l); }

    public void update(Logistik l) { repo.update(l); }
    public void delete(int id) { repo.delete(id); }

    public void tambahStok(int id, int jumlah) {
        Logistik l = repo.findById(id);
        if (l == null) throw new IllegalArgumentException("Logistik tidak ditemukan");
        l.tambahStok(jumlah);
        repo.update(l);
    }

    public void kurangiStok(int id, int jumlah) {
        Logistik l = repo.findById(id);
        if (l == null) throw new IllegalArgumentException("Logistik tidak ditemukan");
        l.kurangiStok(jumlah);
        repo.update(l);
    }

    public int totalStok() { return repo.totalStok(); }
    public List<Logistik> findMenipis() { return repo.findMenipis(); }
}