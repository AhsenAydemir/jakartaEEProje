package com.example.bahisprojesi.facadeLocal;

import com.example.bahisprojesi.entity.Kart;
import com.example.bahisprojesi.entity.Kullanici;
import jakarta.ejb.Local;
import java.util.List;

@Local
public interface KartFacadeLocal {
    void kaydet(Kart kart);
    Kart guncelle(Kart kart);
    void sil(Long id);
    Kart bul(Long id);
    List<Kart> hepsiniGetir();
    List<Kart> kullaniciyaGoreGetir(Kullanici kullanici);
}