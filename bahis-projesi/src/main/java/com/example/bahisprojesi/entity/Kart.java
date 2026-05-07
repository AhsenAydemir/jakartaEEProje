package com.example.bahisprojesi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "kart")
public class Kart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String kartNo;

    @Column(nullable = false)
    private String kartSahibi;

    @Column(nullable = false)
    private String sonKullanmaTarihi;

    @Column(nullable = false)
    private String cvv;

    @ManyToOne
    @JoinColumn(name = "kullanici_id", nullable = false)
    private Kullanici kullanici;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getKartNo() { return kartNo; }
    public void setKartNo(String kartNo) { this.kartNo = kartNo; }

    public String getKartSahibi() { return kartSahibi; }
    public void setKartSahibi(String kartSahibi) { this.kartSahibi = kartSahibi; }

    public String getSonKullanmaTarihi() { return sonKullanmaTarihi; }
    public void setSonKullanmaTarihi(String sonKullanmaTarihi) { this.sonKullanmaTarihi = sonKullanmaTarihi; }

    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }

    public Kullanici getKullanici() { return kullanici; }
    public void setKullanici(Kullanici kullanici) { this.kullanici = kullanici; }
}