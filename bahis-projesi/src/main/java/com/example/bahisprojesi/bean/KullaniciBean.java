package com.example.bahisprojesi.bean;

import com.example.bahisprojesi.entity.Kullanici;
import com.example.bahisprojesi.facade.KullaniciFacade;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import com.example.bahisprojesi.facadeLocal.KullaniciFacadeLocal;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpSession;
import com.example.bahisprojesi.enums.RolEnum;


@Named
@SessionScoped
public class KullaniciBean implements Serializable {

    @EJB
    private KullaniciFacadeLocal kullaniciFacade;

    private Kullanici kullanici = new Kullanici();
    private Kullanici aktifKullanici;
    private String girisEmail;
    private String girisSifre;
    private String hatamesaji;
    private double yuklenecekMiktar;
    private String basariMesaji;

    public String kayitOl() {
        if (kullaniciFacade.emailIleBul(kullanici.getEmail()) != null) {
            hatamesaji = "Bu email zaten kayıtlı!";
            return null;
        }
        kullanici.setRol(RolEnum.USER);
        kullanici.setBakiye(0);
        kullaniciFacade.kaydet(kullanici);
        kullanici = new Kullanici();
        return "giris?faces-redirect=true";
    }

    public String girisYap() {
        aktifKullanici = kullaniciFacade.girisYap(girisEmail, girisSifre);
        if (aktifKullanici == null) {
            hatamesaji = "Email veya şifre hatalı!";
            return null;
        }
        HttpSession session = (HttpSession) FacesContext.getCurrentInstance()
                .getExternalContext().getSession(true);
        session.setAttribute("aktifKullanici", aktifKullanici);
        return "index?faces-redirect=true";
    }

    public String cikisYap() {
        HttpSession session = (HttpSession) FacesContext.getCurrentInstance()
                .getExternalContext().getSession(false);
        if (session != null) {
            session.invalidate();
        }
        aktifKullanici = null;
        return "/giris?faces-redirect=true";
    }

    public String bakiyeYukle() {
        if (aktifKullanici == null) return "giris?faces-redirect=true";
        if (yuklenecekMiktar <= 0) {
            hatamesaji = "Geçerli bir miktar giriniz!";
            return null;
        }
        // Bakiyeyi artır
        aktifKullanici.setBakiye(aktifKullanici.getBakiye() + yuklenecekMiktar);
        kullaniciFacade.guncelle(aktifKullanici);
        hatamesaji = null;
        basariMesaji = yuklenecekMiktar + " ₺ bakiyenize başarıyla yüklendi!";
        yuklenecekMiktar = 0;
        return null; // sayfada kal, mesajı göster
    }

    public void bakiyeDus() {
        kullaniciFacade.guncelle(aktifKullanici);
    }

    public boolean isGirisYapildi() {
        if (aktifKullanici != null) {
            // Her kontrolde DB'den güncel bakiyeyi çek
            aktifKullanici = kullaniciFacade.bul(aktifKullanici.getId());
            return true;
        }

        HttpSession session = (HttpSession) FacesContext.getCurrentInstance()
                .getExternalContext().getSession(false);
        if (session != null) {
            Kullanici k = (Kullanici) session.getAttribute("aktifKullanici");
            if (k != null) {
                aktifKullanici = kullaniciFacade.bul(k.getId());
                return true;
            }
        }
        return false;
    }

    @Inject
    private KartBean kartBean;

    public String bakiyeYukleVeKartKaydet() {
        if (aktifKullanici == null) return "giris?faces-redirect=true";
        if (yuklenecekMiktar <= 0) {
            hatamesaji = "Gecerli bir miktar giriniz!";
            return null;
        }
        // Bakiye yukle
        aktifKullanici.setBakiye(aktifKullanici.getBakiye() + yuklenecekMiktar);
        kullaniciFacade.guncelle(aktifKullanici);
        // Karti kaydet
        kartBean.kartEkle();
        basariMesaji = "Bakiye basariyla yuklendi!";
        hatamesaji = null;
        yuklenecekMiktar = 0;
        return null;
    }

    public boolean isAdmin() {
        return aktifKullanici != null && RolEnum.ADMIN.equals(aktifKullanici.getRol());
    }

    public Kullanici getKullanici() { return kullanici; }
    public void setKullanici(Kullanici kullanici) { this.kullanici = kullanici; }

    public Kullanici getAktifKullanici() { return aktifKullanici; }
    public void setAktifKullanici(Kullanici aktifKullanici) { this.aktifKullanici = aktifKullanici; }

    public String getGirisEmail() { return girisEmail; }
    public void setGirisEmail(String girisEmail) { this.girisEmail = girisEmail; }

    public String getGirisSifre() { return girisSifre; }
    public void setGirisSifre(String girisSifre) { this.girisSifre = girisSifre; }

    public String getHatamesaji() { return hatamesaji; }
    public void setHatamesaji(String hatamesaji) { this.hatamesaji = hatamesaji; }

    public double getYuklenecekMiktar() { return yuklenecekMiktar; }
    public void setYuklenecekMiktar(double yuklenecekMiktar) { this.yuklenecekMiktar = yuklenecekMiktar; }

    public String getBasariMesaji() { return basariMesaji; }
    public void setBasariMesaji(String basariMesaji) { this.basariMesaji = basariMesaji; }
}