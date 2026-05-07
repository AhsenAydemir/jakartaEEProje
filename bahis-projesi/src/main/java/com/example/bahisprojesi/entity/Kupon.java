package com.example.bahisprojesi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "kupon")
public class Kupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "kullanici_id", nullable = false)
    private Kullanici kullanici;

    @Column(nullable = false)
    private LocalDateTime tarih;

    @Column(nullable = false)
    private double yatirimMiktari;

    @Column(nullable = false)
    private String durum; // "BEKLIYOR", "KAZANDI", "KAYBETTI"

    @Column
    private double kazanc;

    @OneToMany(mappedBy = "kupon", cascade = CascadeType.ALL)
    private List<BahisKalemi> tahminler;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Kullanici getKullanici() { return kullanici; }
    public void setKullanici(Kullanici kullanici) { this.kullanici = kullanici; }

    public LocalDateTime getTarih() { return tarih; }
    public void setTarih(LocalDateTime tarih) { this.tarih = tarih; }

    public double getYatirimMiktari() { return yatirimMiktari; }
    public void setYatirimMiktari(double yatirimMiktari) { this.yatirimMiktari = yatirimMiktari; }

    public String getDurum() { return durum; }
    public void setDurum(String durum) { this.durum = durum; }

    public double getKazanc() { return kazanc; }
    public void setKazanc(double kazanc) { this.kazanc = kazanc; }

    public List<BahisKalemi> getTahminler() { return tahminler; }
    public void setTahminler(List<BahisKalemi> tahminler) { this.tahminler = tahminler; }
}