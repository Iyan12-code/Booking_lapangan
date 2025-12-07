package com.mycompany.booking_lapangan1.model;

import javax.persistence.*;

@Entity
@Table(name = "lapangan")
public class Lapangan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nama", nullable = false)
    private String nama;
    
    @Column(name = "jenis")
    private String jenis;
    
    @Column(name = "jam_booking")
    private String jamBooking; // GANTI dari hargaPerJam ke jamBooking
    
    // Constructor kosong (WAJIB untuk Hibernate)
    public Lapangan() {
    }
    
    // Constructor dengan parameter
    public Lapangan(String nama, String jenis, String jamBooking) {
        this.nama = nama;
        this.jenis = jenis;
        this.jamBooking = jamBooking;
    }
    
    // Getter dan Setter
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public String getJenis() {
        return jenis;
    }
    
    public void setJenis(String jenis) {
        this.jenis = jenis;
    }
    
    public String getJamBooking() {
        return jamBooking;
    }
    
    public void setJamBooking(String jamBooking) {
        this.jamBooking = jamBooking;
    }
    
    @Override
    public String toString() {
        return "Lapangan{" +
                "id=" + id +
                ", nama='" + nama + '\'' +
                ", jenis='" + jenis + '\'' +
                ", jamBooking='" + jamBooking + '\'' +
                '}';
    }
}