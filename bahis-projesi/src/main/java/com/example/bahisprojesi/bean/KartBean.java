package com.example.bahisprojesi.bean;

import com.example.bahisprojesi.entity.Kart;
import com.example.bahisprojesi.facadeLocal.KartFacadeLocal;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class KartBean implements Serializable {

    @EJB
    private KartFacadeLocal kartFacade;

    @Inject
    private KullaniciBean kullaniciBean;

    private Kart yeniKart = new Kart();
    private String hataMesaji;
    private String basariMesaji;

    public String kartEkle() {
        if (kullaniciBean.getAktifKullanici() == null) {
            return "giris?faces-redirect=true";
        }
        yeniKart.setKullanici(kullaniciBean.getAktifKullanici());
        kartFacade.kaydet(yeniKart);
        basariMesaji = "Kart basariyla eklendi!";
        hataMesaji = null;
        yeniKart = new Kart();
        return null;
    }

    public String kartSil(Long id) {
        kartFacade.sil(id);
        basariMesaji = "Kart silindi!";
        hataMesaji = null;
        return null;
    }

    public List<Kart> getKartlarim() {
        if (kullaniciBean.getAktifKullanici() == null) return new java.util.ArrayList<>();
        return kartFacade.kullaniciyaGoreGetir(kullaniciBean.getAktifKullanici());
    }

    public Kart getYeniKart() { return yeniKart; }
    public void setYeniKart(Kart yeniKart) { this.yeniKart = yeniKart; }

    public String getHataMesaji() { return hataMesaji; }
    public void setHataMesaji(String hataMesaji) { this.hataMesaji = hataMesaji; }

    public String getBasariMesaji() { return basariMesaji; }
    public void setBasariMesaji(String basariMesaji) { this.basariMesaji = basariMesaji; }
}