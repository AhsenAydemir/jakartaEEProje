package com.example.bahisprojesi.bean;

import com.example.bahisprojesi.entity.Kullanici;
import com.example.bahisprojesi.entity.Kupon;
import com.example.bahisprojesi.entity.Mac;
import com.example.bahisprojesi.facadeLocal.KullaniciFacadeLocal;
import com.example.bahisprojesi.facadeLocal.KuponFacadeLocal;
import com.example.bahisprojesi.facadeLocal.MacFacadeLocal;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.util.List;

@Named
@RequestScoped
public class AdminBean {

    @EJB
    private KullaniciFacadeLocal kullaniciFacade;

    @EJB
    private MacFacadeLocal macFacade;

    @EJB
    private KuponFacadeLocal kuponFacade;

    public long getToplamKullanici() {
        return kullaniciFacade.hepsiniGetir().size();
    }

    public long getToplamMac() {
        return macFacade.hepsiniGetir().size();
    }

    public long getToplamKupon() {
        return kuponFacade.hepsiniGetir().size();
    }

    public long getAktifMacSayisi() {
        return macFacade.aktifMaclariGetir().size();
    }

    public List<Mac> getSonMaclar() {
        List<Mac> liste = macFacade.hepsiniGetir();
        int boyut = Math.min(liste.size(), 5);
        return liste.subList(liste.size() - boyut, liste.size());
    }

    public List<Kupon> getSonKuponlar() {
        List<Kupon> liste = kuponFacade.hepsiniGetir();
        int boyut = Math.min(liste.size(), 5);
        return liste.subList(liste.size() - boyut, liste.size());
    }

    public List<Kullanici> getTumKullanicilar() {
        return kullaniciFacade.hepsiniGetir();
    }

    public List<Kupon> getTumKuponlar() {
        return kuponFacade.hepsiniGetir();
    }

    public String kullaniciSil(Long id) {
        kullaniciFacade.sil(id);
        return "kullanicilar?faces-redirect=true";
    }
}