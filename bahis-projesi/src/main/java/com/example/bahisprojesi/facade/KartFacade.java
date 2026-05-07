package com.example.bahisprojesi.facade;

import com.example.bahisprojesi.entity.Kart;
import com.example.bahisprojesi.entity.Kullanici;
import com.example.bahisprojesi.facadeLocal.KartFacadeLocal;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class KartFacade extends AbstractFacade<Kart> implements KartFacadeLocal {

    public KartFacade() {
        super(Kart.class);
    }

    @Override
    public void kaydet(Kart kart) {
        create(kart);
    }

    @Override
    public Kart guncelle(Kart kart) {
        edit(kart);
        return kart;
    }

    @Override
    public void sil(Long id) {
        Kart k = find(id);
        if (k != null) remove(k);
    }

    @Override
    public Kart bul(Long id) {
        return find(id);
    }

    @Override
    public List<Kart> hepsiniGetir() {
        return findAll();
    }

    @Override
    public List<Kart> kullaniciyaGoreGetir(Kullanici kullanici) {
        return getEntityManager().createQuery(
                        "SELECT k FROM Kart k WHERE k.kullanici.id = :kullaniciId",
                        Kart.class)
                .setParameter("kullaniciId", kullanici.getId())
                .getResultList();
    }
}