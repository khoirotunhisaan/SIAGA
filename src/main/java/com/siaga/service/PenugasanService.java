package com.siaga.service;

import com.siaga.model.Penugasan;
import com.siaga.model.Relawan;
import com.siaga.repository.PenugasanRepository;
import com.siaga.repository.RelawanRepository;

import java.util.List;

public class PenugasanService {
    private final PenugasanRepository repo = new PenugasanRepository();
    private final RelawanRepository relawanRepo = new RelawanRepository();

    public List<Penugasan> getAll() { return repo.findAll(); }

    /** Validasi bentrok: relawan tidak boleh punya penugasan aktif ganda. */
    public void create(Penugasan p) {
        Relawan r = relawanRepo.findById(p.getRelawanId());
        if (r == null) throw new IllegalArgumentException("Relawan tidak ditemukan");

        if (repo.hasActiveAssignment(p.getRelawanId())) {
            throw new IllegalStateException("Relawan ini masih memiliki penugasan aktif");
        }

        repo.insert(p);
        r.setKetersediaan("BERTUGAS");
        relawanRepo.update(r);
    }

    public void updateStatus(int id, String status) {
        repo.updateStatus(id, status);
        if ("SELESAI".equalsIgnoreCase(status)) {
            // Update relawan kembali tersedia (cari lewat findAll? sederhana: cari penugasan)
            Penugasan target = repo.findAll().stream().filter(p -> p.getId() == id).findFirst().orElse(null);
            if (target != null) {
                Relawan r = relawanRepo.findById(target.getRelawanId());
                if (r != null && !repo.hasActiveAssignment(r.getId())) {
                    r.setKetersediaan("TERSEDIA");
                    relawanRepo.update(r);
                }
            }
        }
    }

    public void delete(int id) { repo.delete(id); }
    public int countAll() { return repo.countAll(); }
}