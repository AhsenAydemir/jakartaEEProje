package com.example.bahisprojesi.facade;

import com.example.bahisprojesi.facadeLocal.MacFacadeLocal;
import com.example.bahisprojesi.entity.Mac;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class MacFacade extends AbstractFacade<Mac> implements MacFacadeLocal {

    public MacFacade() {
        super(Mac.class); // AbstractFacade'e entity sınıfını bildirir
    }

    public void kaydet(Mac mac) {
        create(mac); // AbstractFacade içindeki persist metodunu kullanır
    }

    public Mac guncelle(Mac mac) {
        edit(mac); // AbstractFacade içindeki merge metodunu kullanır
        return mac;
    }

    public void sil(Long id) {
        Mac m = find(id); // AbstractFacade içindeki find metodunu kullanır
        if (m != null) {
            remove(m); // AbstractFacade içindeki remove metodunu kullanır
        }
    }

    public Mac bul(Long id) {
        return find(id); // AbstractFacade içindeki find metodunu kullanır
    }

    public List<Mac> hepsiniGetir() {
        return findAll(); // AbstractFacade içindeki kriter sorgusunu kullanır
    }

    public List<Mac> aktifMaclariGetir() {
        // Özel sorgular için getEntityManager() kullanılır
        return getEntityManager()
                .createQuery("SELECT m FROM Mac m WHERE m.durum = 'AKTIF'", Mac.class)
                .getResultList();
    }

    public List<Mac> bitmisMaclariGetir() {
        return getEntityManager()
                .createQuery("SELECT m FROM Mac m WHERE m.durum = 'BITTI'", Mac.class)
                .getResultList();
    }
}