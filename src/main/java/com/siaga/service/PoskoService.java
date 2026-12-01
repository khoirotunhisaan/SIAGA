package com.siaga.service;

import com.siaga.model.Posko;
import com.siaga.model.TempatEvakuasi;
import com.siaga.repository.PoskoRepository;

import java.util.List;

public class PoskoService {
    private final PoskoRepository repo = new PoskoRepository();

    public List<Posko> getAllPosko() { return repo.findAllPosko(); }
    public List<TempatEvakuasi> getAllEvakuasi() { return repo.findAllEvakuasi(); }

    public int createPosko(Posko p) { return repo.insertPosko(p); }
    public void updatePosko(Posko p) { repo.updatePosko(p); }
    public void deletePosko(int id) { repo.deletePosko(id); }

    public int createEvakuasi(TempatEvakuasi t) { return repo.insertEvakuasi(t); }
    public void updateEvakuasi(TempatEvakuasi t) { repo.updateEvakuasi(t); }
    public void deleteEvakuasi(int id) { repo.deleteEvakuasi(id); }

    public int countPosko() { return repo.countPosko(); }
    public int sumPenghuni() { return repo.sumPenghuni(); }

    public List<Posko> findPoskoTersedia() {
        return repo.findAllPosko().stream().filter(Posko::hasAvailableCapacity).toList();
    }
}