package com.example.bahisprojesi.bean;

import com.example.bahisprojesi.entity.Mac;
import com.example.bahisprojesi.facadeLocal.MacFacadeLocal;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import com.example.bahisprojesi.facadeLocal.KuponFacadeLocal;

@Named
@SessionScoped
public class MacBean implements Serializable {

    @EJB
    private MacFacadeLocal macFacade;

    @EJB
    private KuponFacadeLocal kuponFacade;

    private Mac mac = new Mac();
    private Mac yeniMac = new Mac();
    private String tarihStr;
    private String basariMesaji;
    private String hataMesaji;

    public String kaydet() {
        try {
            mac.setDurum("AKTIF");
            mac.setTarih(java.time.LocalDateTime.parse(tarihStr));
            macFacade.kaydet(mac);
            mac = new Mac();
            tarihStr = null;
            return "maclar?faces-redirect=true";
        } catch (Exception e) {
            return null;
        }
    }

    public String macEkle() {
        try {
            if (tarihStr == null || tarihStr.trim().isEmpty()) {
                hataMesaji = "Tarih alanı boş olamaz!";
                basariMesaji = null;
                return null;
            }
            yeniMac.setDurum("AKTIF");
            yeniMac.setTarih(java.time.LocalDateTime.parse(tarihStr));
            macFacade.kaydet(yeniMac);
            basariMesaji = "Maç başarıyla eklendi!";
            hataMesaji = null;
            yeniMac = new Mac();
            tarihStr = null;
            return null;
        } catch (Exception e) {
            hataMesaji = "Hata: " + e.getMessage();
            basariMesaji = null;
            return null;
        }
    }

    public String macSil(Long id) {
        try {
            macFacade.sil(id);
            basariMesaji = "Maç silindi!";
            hataMesaji = null;
        } catch (Exception e) {
            hataMesaji = "Silinemedi: " + e.getMessage();
            basariMesaji = null;
        }
        return null;
    }

    public String sonuclanandir(Long macId, String sonuc) {
        Mac m = macFacade.bul(macId);
        if (m == null) return null;
        m.setSonuc(sonuc);
        m.setDurum("BITTI");
        macFacade.guncelle(m);
        kuponFacade.sonuclandirMacaGore(macId); // ← bu satır eksikti!
        return "sonuclandir?faces-redirect=true";
    }

    public List<Mac> getAktifMaclar() {
        return macFacade.aktifMaclariGetir();
    }

    public List<Mac> getTumMaclar() {
        return macFacade.hepsiniGetir();
    }

    public Mac getMac() { return mac; }
    public void setMac(Mac mac) { this.mac = mac; }

    public Mac getYeniMac() { return yeniMac; }
    public void setYeniMac(Mac yeniMac) { this.yeniMac = yeniMac; }

    public String getTarihStr() { return tarihStr; }
    public void setTarihStr(String tarihStr) { this.tarihStr = tarihStr; }

    public String getBasariMesaji() { return basariMesaji; }
    public void setBasariMesaji(String basariMesaji) { this.basariMesaji = basariMesaji; }

    public String getHataMesaji() { return hataMesaji; }
    public void setHataMesaji(String hataMesaji) { this.hataMesaji = hataMesaji; }
}