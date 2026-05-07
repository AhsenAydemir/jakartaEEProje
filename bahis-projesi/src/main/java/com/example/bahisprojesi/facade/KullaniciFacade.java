package com.example.bahisprojesi.facade;

import com.example.bahisprojesi.entity.Kullanici;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import com.example.bahisprojesi.facadeLocal.KullaniciFacadeLocal;

@Stateless
public class KullaniciFacade extends AbstractFacade<Kullanici> implements KullaniciFacadeLocal {

    public KullaniciFacade() {
        super(Kullanici.class);
    }
    public void kaydet(Kullanici kullanici) {
        create(kullanici);
    }

    public Kullanici guncelle(Kullanici kullanici) {
        edit(kullanici);
        return kullanici;
    }

    public void sil(Long id) {
        Kullanici k = find(id);
        if (k != null) {
            remove(k);
        }
    }

    public Kullanici bul(Long id) {
        return find(id);
    }

    public List<Kullanici> hepsiniGetir() {
        return findAll();
    }

    public Kullanici emailIleBul(String email) {
        try {
            return getEntityManager().createQuery("SELECT k FROM Kullanici k WHERE k.email = :email", Kullanici.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

    public Kullanici girisYap(String email, String sifre) {
        try {
            return getEntityManager().createQuery("SELECT k FROM Kullanici k WHERE k.email = :email AND k.sifre = :sifre", Kullanici.class)
                    .setParameter("email", email)
                    .setParameter("sifre", sifre)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}