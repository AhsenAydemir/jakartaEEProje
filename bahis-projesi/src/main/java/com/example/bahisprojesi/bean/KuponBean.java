package com.example.bahisprojesi.bean;
import com.example.bahisprojesi.facadeLocal.KuponFacadeLocal;
import com.example.bahisprojesi.entity.BahisKalemi;
import com.example.bahisprojesi.entity.Kupon;
import com.example.bahisprojesi.entity.Mac;
import com.example.bahisprojesi.facadeLocal.MacFacadeLocal;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.example.bahisprojesi.entity.Kupon;

@Named
@SessionScoped
public class KuponBean implements Serializable {

    @EJB
    private KuponFacadeLocal kuponFacade;

    @EJB
    private MacFacadeLocal macFacade;

    @Inject
    private KullaniciBean kullaniciBean;

    private List<BahisKalemi> secilenTahminler = new ArrayList<>();
    private double yatirimMiktari;
    private Long seciliMacId;
    private String seciliTahmin;
    private String basariMesaji;
    private String hataMesaji;

    public String tahminEkle(Long macId, String tahmin) {
        Mac mac = macFacade.bul(macId);
        if (mac == null) return null;

        // Aynı maç zaten eklenmişse güncelle
        for (BahisKalemi k : secilenTahminler) {
            if (k.getMac().getId().equals(macId)) {
                k.setTahmin(tahmin);
                if ("EV".equals(tahmin)) k.setOran(mac.getEvOran());
                else if ("BERABERE".equals(tahmin)) k.setOran(mac.getBeraberOran());
                else k.setOran(mac.getDeplasmanOran());
                return null; // sayfa değişmesin
            }
        }

        BahisKalemi kalem = new BahisKalemi();
        kalem.setMac(mac);
        kalem.setTahmin(tahmin);

        if ("EV".equals(tahmin)) kalem.setOran(mac.getEvOran());
        else if ("BERABERE".equals(tahmin)) kalem.setOran(mac.getBeraberOran());
        else kalem.setOran(mac.getDeplasmanOran());

        secilenTahminler.add(kalem);
        return null; // sayfa değişmesin
    }


    public String tahminEkleForm() {
        tahminEkle(seciliMacId, seciliTahmin);
        return null;
    }

    public String kuponOlustur() {
        if (secilenTahminler.isEmpty()) {
            hataMesaji = "Lütfen en az bir maç seçin!";
            return null;
        }
        if (kullaniciBean.getAktifKullanici() == null) {
            return "giris?faces-redirect=true";
        }
        if (yatirimMiktari <= 0) {
            hataMesaji = "Geçerli bir yatırım miktarı giriniz!";
            return null;
        }
        if (kullaniciBean.getAktifKullanici().getBakiye() < yatirimMiktari) {
            hataMesaji = "Yetersiz bakiye! Mevcut: " + kullaniciBean.getAktifKullanici().getBakiye() + " ₺ — Bakiye yüklemek için tıklayın.";
            return null;
        }

        Kupon kupon = new Kupon();
        kupon.setKullanici(kullaniciBean.getAktifKullanici());
        kupon.setTarih(LocalDateTime.now());
        kupon.setYatirimMiktari(yatirimMiktari);
        kupon.setDurum("BEKLIYOR");
        kupon.setKazanc(0);
        kuponFacade.kaydet(kupon);

        for (BahisKalemi kalem : secilenTahminler) {
            kalem.setKupon(kupon);
        }
        kupon.setTahminler(secilenTahminler);
        kuponFacade.guncelle(kupon);

        // Bakiyeden düş
        kullaniciBean.getAktifKullanici().setBakiye(
                kullaniciBean.getAktifKullanici().getBakiye() - yatirimMiktari
        );
        // kullaniciFacade ile güncelle - KullaniciBean üzerinden
        kullaniciBean.bakiyeDus();

        secilenTahminler = new ArrayList<>();
        yatirimMiktari = 0;
        basariMesaji = "Kuponunuz başarıyla oluşturuldu! Sonuç bekleniyor...";
        hataMesaji = null;
        return null;
    }

    public List<Kupon> getKuponlarim() {
        if (kullaniciBean.getAktifKullanici() == null) return new ArrayList<>();
        return kuponFacade.kullaniciyaGoreGetir(kullaniciBean.getAktifKullanici());
    }

    public double getToplamOran() {
        double oran = 1.0;
        for (BahisKalemi k : secilenTahminler) oran *= k.getOran();
        return oran;
    }

    public boolean seciliMi(Long macId, String tahmin) {
        for (BahisKalemi k : secilenTahminler) {
            if (k.getMac().getId().equals(macId) && k.getTahmin().equals(tahmin)) {
                return true;
            }
        }
        return false;
    }

    public double kuponToplamOran(Kupon kupon) {
        double oran = 1.0;
        for (BahisKalemi k : kupon.getTahminler()) {
            oran *= k.getOran();
        }
        return oran;
    }

    public List<BahisKalemi> getSecilenTahminler() { return secilenTahminler; }
    public double getYatirimMiktari() { return yatirimMiktari; }
    public void setYatirimMiktari(double yatirimMiktari) { this.yatirimMiktari = yatirimMiktari; }

    public Long getSeciliMacId() { return seciliMacId; }
    public void setSeciliMacId(Long seciliMacId) { this.seciliMacId = seciliMacId; }

    public String getSeciliTahmin() { return seciliTahmin; }
    public void setSeciliTahmin(String seciliTahmin) { this.seciliTahmin = seciliTahmin; }

    public String getBasariMesaji() { return basariMesaji; }
    public void setBasariMesaji(String basariMesaji) { this.basariMesaji = basariMesaji; }

    public String getHataMesaji() { return hataMesaji; }
    public void setHataMesaji(String hataMesaji) { this.hataMesaji = hataMesaji; }

    public double getTahminiKazanc() {
        return Math.round(yatirimMiktari * getToplamOran() * 100.0) / 100.0;
    }
}