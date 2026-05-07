package com.example.bahisprojesi.facadeLocal;

import com.example.bahisprojesi.entity.Mac;
import jakarta.ejb.Local;
import java.util.List;

@Local
public interface MacFacadeLocal {
    void kaydet(Mac mac);
    Mac guncelle(Mac mac);
    void sil(Long id);
    Mac bul(Long id);
    List<Mac> hepsiniGetir();
    List<Mac> aktifMaclariGetir();
    List<Mac> bitmisMaclariGetir();
}