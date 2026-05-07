package com.example.bahisprojesi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bahiskalemi")
public class BahisKalemi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "kupon_id", nullable = false)
    private Kupon kupon;

    @ManyToOne
    @JoinColumn(name = "mac_id", nullable = false)
    private Mac mac;

    @Column(nullable = false)
    private String tahmin; // "EV", "BERABERE", "DEPLASMAN"

    @Column
    private double oran;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Kupon getKupon() { return kupon; }
    public void setKupon(Kupon kupon) { this.kupon = kupon; }

    public Mac getMac() { return mac; }
    public void setMac(Mac mac) { this.mac = mac; }

    public String getTahmin() { return tahmin; }
    public void setTahmin(String tahmin) { this.tahmin = tahmin; }

    public double getOran() { return oran; }
    public void setOran(double oran) { this.oran = oran; }
}