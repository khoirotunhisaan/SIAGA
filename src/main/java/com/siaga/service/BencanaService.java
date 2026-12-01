package com.siaga.service;

import com.siaga.model.*;
import com.siaga.repository.BencanaRepository;

import java.util.List;

public class BencanaService {
    private final BencanaRepository repo = new BencanaRepository();

    public List<Bencana> getAll() { return repo.findAll(); }
    public Bencana getById(int id) { return repo.findById(id); }

    public Bencana create(String jenis, String lokasi, String waktu, int keparahan, String status, double parameter) {
        Bencana b = build(jenis, lokasi, waktu, keparahan, status, parameter);
        int id = repo.insert(b);
        b.setId(id);
        return b;
    }

    public void update(Bencana b) { repo.update(b); }
    public void delete(int id) { repo.delete(id); }
    public int countAktif() { return repo.countAktif(); }
    public int countAll() { return repo.findAll().size(); }

    public Bencana build(String jenis, String lokasi, String waktu, int keparahan, String status, double parameter) {
        return switch (jenis) {
            case "Gempa Bumi" -> new Gempa(0, lokasi, waktu, keparahan, status, parameter);
            case "Tsunami" -> new Tsunami(0, lokasi, waktu, keparahan, status, parameter);
            case "Banjir" -> new Banjir(0, lokasi, waktu, keparahan, status, parameter);
            case "Tanah Longsor" -> new Longsor(0, lokasi, waktu, keparahan, status, parameter);
            default -> throw new IllegalArgumentException("Jenis tidak dikenal: " + jenis);
        };
    }
}