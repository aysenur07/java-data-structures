/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dsproject3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author aesar
 */
public class DsProject3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        
        // Örnek metin dosyası (proje kök klasöründe yer alır)
        String dosyaYolu = "data-structures-sample.txt";

        try {
            // Metin dosyasını oku
            BufferedReader okuyucu = new BufferedReader(new FileReader(dosyaYolu));
            String satır;
            StringBuilder metin = new StringBuilder();
            while ((satır = okuyucu.readLine()) != null) {
                metin.append(satır).append(" ");
            }
            okuyucu.close();

            // Kelimeleri ayıklamak ve bunları bir hash tablosuna yerleştirmek
            Map<String, Integer> kelimeFrekansi = new HashMap<>();
            String[] kelimeler = metin.toString().toLowerCase().split("\\s+");

            for (String kelime : kelimeler) {
                // Noktalama işaretlerini kaldır
                kelime = kelime.replaceAll("[^a-zA-ZğüşıöçĞÜŞİÖÇ]", "");

                // Kelime frekansını güncelle
                kelimeFrekansi.put(kelime, kelimeFrekansi.getOrDefault(kelime, 0) + 1);
            }

            // Farklı kelime uzunluklarını bul
            long farkliKelimeUzunluklari = kelimeFrekansi.keySet().stream().map(String::length).distinct().count();
            System.out.println("Farklı Kelime Uzunlukları: " + farkliKelimeUzunluklari);

            // En çok tekrar edilen kelimeyi bul
            String enCokTekrarEdilenKelime = "";
            int maksimumFrekans = 0;
            for (Map.Entry<String, Integer> girdi : kelimeFrekansi.entrySet()) {
                if (girdi.getValue() > maksimumFrekans) {
                    maksimumFrekans = girdi.getValue();
                    enCokTekrarEdilenKelime = girdi.getKey();
                }
            }

            System.out.println("En Çok Tekrar Edilen Kelime: " + enCokTekrarEdilenKelime + " (Frekans: " + maksimumFrekans + ")");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
    

