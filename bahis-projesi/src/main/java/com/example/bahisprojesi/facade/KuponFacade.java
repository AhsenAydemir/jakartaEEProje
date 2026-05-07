package com.example.bahisprojesi.facade;

import com.example.bahisprojesi.entity.BahisKalemi;
import com.example.bahisprojesi.entity.Kupon;
import com.example.bahisprojesi.entity.Kullanici;
import jakarta.ejb.Stateless;
import java.util.List;
import com.example.bahisprojesi.facadeLocal.KuponFacadeLocal;

@Stateless
public class KuponFacade extends AbstractFacade<Kupon> implements KuponFacadeLocal {

    public KuponFacade() {
        super(Kupon.class);
    }

    public void kaydet(Kupon kupon) {
        create(kupon); // AbstractFacade metodunu kullanır
    }

    public Kupon guncelle(Kupon kupon) {
        edit(kupon); // AbstractFacade metodunu kullanır
        return kupon;
    }

    public void sil(Long id) {
        Kupon k = find(id); // AbstractFacade metodunu kullanır
        if (k != null) {
            remove(k); // AbstractFacade metodunu kullanır
        }
    }

    public Kupon bul(Long id) {
        return find(id); // AbstractFacade metodunu kullanır
    }

    public List<Kupon> hepsiniGetir() {
        return findAll(); // AbstractFacade metodunu kullanır
    }

    public List<Kupon> kullaniciyaGoreGetir(Kullanici kullanici) {
        List<Kupon> kuponlar = getEntityManager().createQuery(
                        "SELECT k FROM Kupon k LEFT JOIN FETCH k.tahminler WHERE k.kullanici.id = :kullaniciId ORDER BY k.id DESC",
                        Kupon.class)
                .setParameter("kullaniciId", kullanici.getId())
                .getResultList();
        return kuponlar;
    }

    public void sonuclandir(Long kuponId) {
        Kupon kupon = find(kuponId);
        if (kupon == null) return;

        boolean kazandi = true;
        double toplamOran = 1.0;

        for (BahisKalemi kalem : kupon.getTahminler()) {
            if (!kalem.getTahmin().equals(kalem.getMac().getSonuc())) {
                kazandi = false;
                break;
            }
            toplamOran *= kalem.getOran();
        }

        if (kazandi) {
            kupon.setDurum("KAZANDI");
            kupon.setKazanc(kupon.getYatirimMiktari() * toplamOran);
            Kullanici kullanici = kupon.getKullanici();
            kullanici.setBakiye(kullanici.getBakiye() + kupon.getKazanc());
            getEntityManager().merge(kullanici); // getEntityManager() üzerinden erişim
        } else {
            kupon.setDurum("KAYBETTI");
            kupon.setKazanc(0);
        }
        edit(kupon); // AbstractFacade metodunu kullanır
    }

    public void sonuclandirMacaGore(Long macId) {
        List<Kupon> kuponlar = getEntityManager().createQuery(
                        "SELECT DISTINCT k FROM Kupon k JOIN k.tahminler t WHERE t.mac.id = :macId AND k.durum = 'BEKLIYOR'",
                        Kupon.class)
                .setParameter("macId", macId)
                .getResultList();

        for (Kupon kupon : kuponlar) {
            sonuclandir(kupon.getId());
        }
    }
}