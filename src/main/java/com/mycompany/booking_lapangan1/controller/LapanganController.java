package com.mycompany.booking_lapangan1.controller;

import com.mycompany.booking_lapangan1.model.Lapangan;
import com.mycompany.booking_lapangan1.service.LapanganService;
import java.util.List;

public class LapanganController {
    private final LapanganService service = new LapanganService();

    public void saveLapangan(String nama, String jenis, String jamBooking) {
        Lapangan l = new Lapangan();
        l.setNama(nama);
        l.setJenis(jenis);
        l.setJamBooking(jamBooking);
        service.save(l);
    }
    
    // UPDATE METHOD: Gunakan service.update()
    public void updateLapangan(Lapangan lapangan) {
        service.update(lapangan); // GANTI dari save ke update
    }

    public List<Lapangan> getAll() {
        return service.getAll();
    }

    public void deleteLapangan(Long id) {
        service.delete(id);
    }
}