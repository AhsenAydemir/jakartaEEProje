package com.example.bahisprojesi.facadeLocal;

import com.example.bahisprojesi.entity.Kupon;
import com.example.bahisprojesi.entity.Kullanici;
import jakarta.ejb.Local;
import java.util.List;

@Local
public interface KuponFacadeLocal {
    void kaydet(Kupon kupon);
    Kupon guncelle(Kupon kupon);
    void sil(Long id);
    Kupon bul(Long id);
    List<Kupon> hepsiniGetir();
    List<Kupon> kullaniciyaGoreGetir(Kullanici kullanici);
    void sonuclandir(Long kuponId);
    void sonuclandirMacaGore(Long macId);
}