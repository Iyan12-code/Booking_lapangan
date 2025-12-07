package com.mycompany.booking_lapangan1.service;

import com.mycompany.booking_lapangan1.model.Lapangan;
import com.mycompany.booking_lapangan1.repository.LapanganRepository;
import java.util.List;

public class LapanganService {
    private final LapanganRepository repo = new LapanganRepository();

    public void save(Lapangan l) {
        repo.save(l);
    }
    
    // METHOD BARU: UPDATE
    public void update(Lapangan l) {
        repo.update(l);
    }

    public List<Lapangan> getAll() {
        return repo.findAll();
    }

    public void delete(Long id) {
        repo.delete(id);
    }
}