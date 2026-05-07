package com.example.bahisprojesi.entity;

import jakarta.persistence.*;
import com.example.bahisprojesi.enums.RolEnum;

import java.util.List;

@Entity
@Table(name = "kullanici")
public class Kullanici {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ad;

    @Column(nullable = false)
    private String soyad;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String sifre;

    @Column
    private double bakiye;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private RolEnum rol;

    @Column
    private String kartNo;

    @Column
    private String kartTarih;

    @Column
    private String kartCvv;

    @OneToMany(mappedBy = "kullanici", cascade = CascadeType.ALL)
    private List<Kart> kartlar;

    public List<Kart> getKartlar() { return kartlar; }
    public void setKartlar(List<Kart> kartlar) { this.kartlar = kartlar; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getSoyad() { return soyad; }
    public void setSoyad(String soyad) { this.soyad = soyad; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSifre() { return sifre; }
    public void setSifre(String sifre) { this.sifre = sifre; }

    public double getBakiye() { return bakiye; }
    public void setBakiye(double bakiye) { this.bakiye = bakiye; }

    public RolEnum getRol() { return rol; }
    public void setRol(RolEnum rol) { this.rol = rol; }

}