package com.siaga.service;

import com.siaga.model.Korban;
import com.siaga.repository.KorbanRepository;

import java.util.List;

public class KorbanService {
    private final KorbanRepository repo = new KorbanRepository();

    public List<Korban> getAll() { return repo.findAll(); }
    public int create(Korban k) { return repo.insert(k); }
    public void update(Korban k) { repo.update(k); }
    public void delete(int id) { repo.delete(id); }
    public int countAll() { return repo.countAll(); }
}