package com.siaga.service;

import com.siaga.model.Relawan;
import com.siaga.repository.RelawanRepository;

import java.util.List;

public class RelawanService {
    private final RelawanRepository repo = new RelawanRepository();

    public List<Relawan> getAll() { return repo.findAll(); }
    public Relawan getById(int id) { return repo.findById(id); }
    public int create(Relawan r) { return repo.insert(r); }
    public void update(Relawan r) { repo.update(r); }
    public void delete(int id) { repo.delete(id); }
    public int countAll() { return repo.countAll(); }
}