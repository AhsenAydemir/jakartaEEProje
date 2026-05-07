package com.example.bahisprojesi.facadeLocal;

import com.example.bahisprojesi.entity.Kullanici;
import jakarta.ejb.Local;
import java.util.List;

@Local
public interface KullaniciFacadeLocal {
    void kaydet(Kullanici kullanici);
    Kullanici guncelle(Kullanici kullanici);
    void sil(Long id);
    Kullanici bul(Long id);
    List<Kullanici> hepsiniGetir();
    Kullanici emailIleBul(String email);
    Kullanici girisYap(String email, String sifre);
}