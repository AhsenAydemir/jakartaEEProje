package com.example.bahisprojesi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "mac")
public class Mac {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String evSahibi;

    @Column(nullable = false)
    private String deplasman;

    @Column(nullable = false)
    private LocalDateTime tarih;

    @Column(nullable = false)
    private double evOran;

    @Column(nullable = false)
    private double beraberOran;

    @Column(nullable = false)
    private double deplasmanOran;

    @Column(nullable = false)
    private String durum; // "AKTIF" veya "BITTI"

    @Column
    private String sonuc; // "EV", "BERABERE", "DEPLASMAN" - maç bitince dolar

    @OneToMany(mappedBy = "mac")
    private List<BahisKalemi> tahminler;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEvSahibi() { return evSahibi; }
    public void setEvSahibi(String evSahibi) { this.evSahibi = evSahibi; }

    public String getDeplasman() { return deplasman; }
    public void setDeplasman(String deplasman) { this.deplasman = deplasman; }

    public LocalDateTime getTarih() { return tarih; }
    public void setTarih(LocalDateTime tarih) { this.tarih = tarih; }

    public double getEvOran() { return evOran; }
    public void setEvOran(double evOran) { this.evOran = evOran; }

    public double getBeraberOran() { return beraberOran; }
    public void setBeraberOran(double beraberOran) { this.beraberOran = beraberOran; }

    public double getDeplasmanOran() { return deplasmanOran; }
    public void setDeplasmanOran(double deplasmanOran) { this.deplasmanOran = deplasmanOran; }

    public String getDurum() { return durum; }
    public void setDurum(String durum) { this.durum = durum; }

    public String getSonuc() { return sonuc; }
    public void setSonuc(String sonuc) { this.sonuc = sonuc; }

    public List<BahisKalemi> getTahminler() { return tahminler; }
    public void setTahminler(List<BahisKalemi> tahminler) { this.tahminler = tahminler; }
}