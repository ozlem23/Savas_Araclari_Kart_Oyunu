/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */
 import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Random;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.function.Predicate;
public class Oyun {
    private Oyuncu insan, Bilgisayar;
    private JFrame frame;
    private JPanel panel;
    private ArrayList<JButton> kartButonlari;
    private ArrayList<Savas_Araclari> secilenKartlar;
    private JLabel mesajLabel;
    private JButton oynatButton;
    private int turSayisi = 0;
    private int oyuncuSkor = 0, bilgisayarSkor =0;
    private JTextArea turSonuclari;
    private ArrayList<Savas_Araclari> insanKullanilmis;
    private ArrayList<Savas_Araclari> insanKullanilmamis;
    private ArrayList<Savas_Araclari> bilgisayarKullanilmis;
    private ArrayList<Savas_Araclari> bilgisayarKullanilmamis;
    private int obusSayaci = 1;
    private int ucakSayaci = 1;
    private int firkateynSayaci = 1;
    private int sihaSayaci = 1;
    private int sidaSayaci = 1;
    private int kfsSayaci = 1;
    private int seviyepuan;
    private int tursayimax;
    
    public Oyun() {
        insan = new Oyuncu(1, null, 0);
    Bilgisayar = new Oyuncu(1, "Bilgisayar", 0);
    kartButonlari = new ArrayList<>();
    secilenKartlar = new ArrayList<>();
    turSonuclari = new JTextArea();
    turSonuclari.setEditable(false);
    
   

        // JFrame oluşturuluyor
        frame = new JFrame("Savaş Kart Oyunu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(2000, 1000); // Ekran boyutunu ayarlayın
        frame.setLayout(new BorderLayout()); // Frame düzeni

        // Arka plan resmini yükleyin
        ImageIcon backgroundIcon = new ImageIcon("C:\\kartgirisekran.png");
        Image backgroundImage = backgroundIcon.getImage();

        // BackgroundPanel oluşturuyoruz
        panel = new BackgroundPanel(backgroundImage);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Başlık
        JLabel mesajLabel = new JLabel("İsim girin ve Oyunu Başlatın", SwingConstants.CENTER);
        mesajLabel.setForeground(Color.WHITE);
        mesajLabel.setFont((new Font("Arial", Font.PLAIN, 30)));
        mesajLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mesajLabel.setPreferredSize(new Dimension(900, 80));
        // İsim giriş alanı
        JTextField isimTextField = new JTextField(25);
        JButton baslatButton = new JButton("Oyunu Başlat");
        JTextField seviyepuanıtext = new JTextField(5);
        JTextField tursayi = new JTextField(5);
       //String seviye =seviyepuanıtext.getText();
       //int number = Integer.parseInt(seviye); 
        // Başlat düğmesi dinleyicisi
        baslatButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String isim = isimTextField.getText();
                String seviye =seviyepuanıtext.getText();
                 int number = Integer.parseInt(seviye); 
                 String tursayitext =tursayi.getText();
                 int sayi = Integer.parseInt(tursayitext); 
                 seviyepuan =number;
                if (isim.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Lütfen bir isim girin!");
                } else {
                    insan.setOyuncuAdi(isim);
                    seviyepuan=number;
                    tursayimax=sayi;
                    oyunuBaslat();
                }
            }
        });

        // Giriş paneli
        JPanel inputPanel = new JPanel();
        inputPanel.setOpaque(false); 
        JLabel mesajLabel1 = new JLabel("İsim girin:");
        JLabel mesajLabel2 = new JLabel("Seviye Puanı:");
        JLabel mesajLabel3 = new JLabel("Tur sayısı:");
        mesajLabel1.setForeground(Color.WHITE);
        mesajLabel2.setForeground(Color.WHITE);
        mesajLabel3.setForeground(Color.WHITE);
        inputPanel.add(mesajLabel1);
        inputPanel.add(isimTextField);
        inputPanel.add(mesajLabel2);
         inputPanel.add(seviyepuanıtext);
         inputPanel.add(mesajLabel3);
         inputPanel.add(tursayi);
        
        inputPanel.add(baslatButton);
        
        // Panel bileşenlerini ekleme
        panel.add(mesajLabel);
        panel.add(inputPanel);

        // Tur Sonuçları Scrollable TextArea
        JScrollPane scrollPane = new JScrollPane(turSonuclari);
        scrollPane.setPreferredSize(new Dimension(400, -1000)); // Scroll pane boyutu
        panel.add(scrollPane);

        // Frame üzerine panel ekleniyor
        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
    
public void kartSayisiniKontrolEt() {
    // Eğer oyuncunun kart sayısı 1 veya daha az ise ona 2 kart verilir
    if (insan.kartListesi.size() == 1) {
        Kart_Olustur(insan, insan.skor);
        Kart_Olustur(insan, insan.skor);
        JOptionPane.showMessageDialog(frame, "Oyuncunun 1 veya daha az kartı kaldı, ona 2 yeni kart verildi.");
    }
    if (Bilgisayar.kartListesi.size() == 1) {
        Kart_Olustur(Bilgisayar, Bilgisayar.skor);
        Kart_Olustur(Bilgisayar, Bilgisayar.skor);
        JOptionPane.showMessageDialog(frame, "Bilgisayarın 1 veya daha az kartı kaldı, ona 2 yeni kart verildi.");
    }

    // Eğer oyuncunun skoru 20 veya daha yüksekse, yeni kartlar seçilebilir hale gelir
    if (insan.skor >= 20) {
        Kart_Olustur(insan, insan.skor); // Ekstra kart oluşturulabilir
        JOptionPane.showMessageDialog(frame, "Oyuncunun skoru 20'yi geçti, yeni kartlar seçilebilir!");
    }

    // Eğer oyun bitme noktasına gelirse, oyunu sonlandır
    if (insan.kartListesi.isEmpty()) {
        JOptionPane.showMessageDialog(frame, "Tüm kartlarınızı kaybettiniz! Oyun sona erdi.");
        oyunSonuKontrol();
    }
    if (Bilgisayar.kartListesi.isEmpty()) {
        JOptionPane.showMessageDialog(frame, "Bilgisayarın kartları bitti! Oyun sona erdi.");
        oyunSonuKontrol();
    }
}
public void turSonuKartEkle() {
    if (insan.getKartListesi().size() <= 1) {
        Kart_Olustur(insan, insan.skor);
        Kart_Olustur(insan, insan.skor);
        JOptionPane.showMessageDialog(frame, "Oyuncunun kart sayısı azaldı! Yeni kartlar ekleniyor.");
    }
    if (Bilgisayar.getKartListesi().size() <= 1) {
        Kart_Olustur(Bilgisayar, Bilgisayar.skor);
        Kart_Olustur(Bilgisayar, Bilgisayar.skor);
        JOptionPane.showMessageDialog(frame, "Bilgisayarın kart sayısı azaldı! Yeni kartlar ekleniyor.");
    }
    kartSayisiniKontrolEt(); // Eksik kartları tamamla
    Kartlari_cizdir(); // Güncellenen kartları göster
}

    public void oyunuBaslat() {
    oyuncuSkor = 0;
    bilgisayarSkor = 0;
    turSayisi = 0;
    secilenKartlar.clear();
    insan.kartListesi.clear();
    Bilgisayar.kartListesi.clear();

    // İlk turda kartlar ekleniyor
    for (int i = 0; i < 6; i++) {
        Kart_Olustur(insan, insan.skor);
        Kart_Olustur(Bilgisayar, Bilgisayar.skor);
    }

    Kartlari_cizdir();
    frame.revalidate();
frame.repaint();

    oynatButton.setEnabled(false);
}
    public void Kartlari_cizdir() {
    panel.removeAll(); // Paneli temizle
    panel.setLayout(new BorderLayout()); // Genel düzen için BorderLayout kullanıyoruz

    // Panel tanımlamaları
    JPanel oyuncuKartPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10)); // Oyuncunun kartları
    JPanel bilgisayarKartPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10)); // Bilgisayarın kartları
    JPanel ortaPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20)); // Kıyaslama alanı

    // Panel arka plan ve düzenleme
    ortaPanel.setBackground(new Color(200, 226, 200)); 
    bilgisayarKartPanel.setBackground(new Color(155, 163, 112)); 
    oyuncuKartPanel.setBackground(new Color(155, 163, 112));

    oyuncuKartPanel.setBorder(BorderFactory.createTitledBorder("Oyuncunun Kartları"));
    bilgisayarKartPanel.setBorder(BorderFactory.createTitledBorder("Bilgisayarın Kartları"));

    // Oyuncunun kartlarını ekle
    for (Savas_Araclari kart : insan.getKartListesi()) {
        String kartAdi = kart.getKartAdi(); // Kart adı (uçak1, obus1 gibi)
        int saldiriDegeri = kart.getVurus();
        int dayaniklilikDegeri = kart.getDayaniklilik();
        int SeviyePuani_i = kart.getSeviyePuani();

        JButton kartButton = new JButton("<html>" + kartAdi + "<br>Saldırı: " + saldiriDegeri + "<br>Dayanıklılık: " + dayaniklilikDegeri + "<br>SeviyePuanı: " + SeviyePuani_i + "</html>");
        kartButton.setPreferredSize(new Dimension(120, 150));
        kartButton.setFont(new Font("Arial", Font.BOLD, 12));
        kartButton.setBackground(new Color(80, 80, 26));
        kartButton.setForeground(Color.WHITE);

        // Kart seçme işlemi
        kartButton.addActionListener(e -> {
            if (secilenKartlar.size() < 3) {
                secilenKartlar.add(kart); // Kartı seçilen kartlar listesine ekle
                kartButton.setEnabled(false); // Kartı devre dışı bırak
            }
            if (secilenKartlar.size() == 3) { 
                oynatButton.setEnabled(true); // Oynat butonunu aktif et
                guncelleKarsilasma(ortaPanel); // Orta paneli güncelle
            }
        });
        oyuncuKartPanel.add(kartButton);
    }

    // Bilgisayarın kartlarını ekle
    for (Object kart : Bilgisayar.getKartListesi()) {
        //Savas_Araclari savasAraciKart = (Savas_Araclari) kart;
        //String kartAdi = savasAraciKart.getClass().getSimpleName();
        //int saldiriDegeri = savasAraciKart.getVurus();
        //int dayaniklilikDegeri = savasAraciKart.getDayaniklilik();
       // int SeviyePuani_i = savasAraciKart.getSeviyePuani();

        JLabel kartLabel = new JLabel("<html>" + "Bilgisayar Kartı" + "</html>");
        kartLabel.setPreferredSize(new Dimension(120, 150));
        kartLabel.setOpaque(true);
        kartLabel.setBackground(new Color(44, 63, 56));
        kartLabel.setHorizontalAlignment(SwingConstants.CENTER);
        kartLabel.setForeground(Color.WHITE);
        bilgisayarKartPanel.add(kartLabel);
    }
    oynatButton = new JButton("Oyna");
oynatButton.setEnabled(false); // Başlangıçta devre dışı
oynatButton.addActionListener(e -> kartlariKiyasla()); // Butona tıklanma olayı
panel.add(oynatButton, BorderLayout.EAST); 

    // Orta paneli ekle (Eşleştirme alanı)
    ortaPanel.setBorder(BorderFactory.createTitledBorder("Seçilen Kartlar"));
    panel.add(ortaPanel, BorderLayout.CENTER);

    // Panelleri ekle
    panel.add(oyuncuKartPanel, BorderLayout.SOUTH);
    panel.add(bilgisayarKartPanel, BorderLayout.NORTH);

    // Paneli güncelle
    frame.revalidate();
    frame.repaint();
}



    public void Kart_Olustur(Oyuncu oyuncu, int skor) {
        String[] list = skor < 20
                ? new String[]{"Ucak", "Obus", "Firkateyn"}
                : new String[]{"Ucak", "Obus", "Firkateyn", "Siha", "Sida", "KFS"};
        Random random = new Random();
        String aracTuru = list[random.nextInt(list.length)];

        // Kart ismini tür ve sayaç numarasıyla oluşturuyoruz
        String kartAdi = "";
        switch (aracTuru) {
            case "Ucak":
                kartAdi = "Ucak" + ucakSayaci++;  // Ucak1, Ucak2 gibi
                break;
            case "Obus":
                kartAdi = "Obus" + obusSayaci++;  // Obus1, Obus2 gibi
                break;
            case "Firkateyn":
                kartAdi = "Firkateyn" + firkateynSayaci++;  // Firkateyn1, Firkateyn2 gibi
                break;
            case "Siha":
                kartAdi = "Siha" + sihaSayaci++;  // Siha1, Siha2 gibi
                break;
            case "Sida":
                kartAdi = "Sida" + sidaSayaci++;  // Sida1, Sida2 gibi
                break;
            case "KFS":
                kartAdi = "KFS" + kfsSayaci++;  // KFS1, KFS2 gibi
                break;
        }

        // Kart oluşturma ve listelere ekleme
        Savas_Araclari arac = switch (aracTuru) {
            case "Ucak" -> new Ucak(kartAdi);
            case "Obus" -> new Obus(kartAdi);
            case "KFS" -> new KFS(kartAdi);
            case "Firkateyn" -> new Firkateyn(kartAdi);
            case "Siha" -> new Siha(kartAdi);
            case "Sida" -> new Sida(kartAdi);
            default -> null;
        };
        arac.setSeviyePuani(seviyepuan);
        // Kart adı setter metodu ile set edilip kart listesine ekleniyor
        arac.setKartAdi(kartAdi);  // Kart adı doğrudan atandı
        oyuncu.kartListesi.add((Savas_Araclari) arac);
        System.out.println("Kart oluşturuldu: " + arac.getKartAdi());  // Kart adını al ve yazdır
        
    }

    public void guncelleKarsilasma(JPanel ortaPanel) {
    ortaPanel.removeAll(); // Orta paneli temizle
    for (int i = 0; i < secilenKartlar.size(); i++) {
        // Kartları SavasAraclari türüne cast et
        Savas_Araclari oyuncuKart = (Savas_Araclari) secilenKartlar.get(i);
        Savas_Araclari bilgisayarKart = (Savas_Araclari) Bilgisayar.kartListesi.get(i);

        // Saldırı değerlerini hesapla (avantajlar dahil)
        int oyuncuSaldiri = oyuncuKart.hesaplaSaldiri(bilgisayarKart); // Oyuncunun kartının saldırı gücünü hesapla
        int bilgisayarSaldiri = bilgisayarKart.hesaplaSaldiri(oyuncuKart);  // getSeviyePuani metodunu doğru şekilde çağır
        int oyuncuDayaniklilik = oyuncuKart.getDayaniklilik();
        int bilgisayarDayaniklilik = bilgisayarKart.getDayaniklilik();
        int SeviyePuani_b = bilgisayarKart.getSeviyePuani();
        int SeviyePuani_i = oyuncuKart.getSeviyePuani();
        // Oyuncu kartı için JLabel oluştur
        JLabel oyuncuKartLabel = new JLabel("<html>" + oyuncuKart.getKartAdi() + "<br>Saldırı: " + oyuncuSaldiri  +"<br>Dayanıklılık: " + oyuncuDayaniklilik +"<br>SeviyePuanı: " + SeviyePuani_i + "</html>");
        oyuncuKartLabel.setPreferredSize(new Dimension(150, 200));
        oyuncuKartLabel.setOpaque(true);
        oyuncuKartLabel.setBackground(new Color(100, 50, 10)); // Kırmızı arka plan
        oyuncuKartLabel.setForeground(Color.WHITE); // Yazı rengini beyaz yap

        // Bilgisayar kartı için JLabel oluştur
        JLabel bilgisayarKartLabel = new JLabel("<html>" + bilgisayarKart.getKartAdi() + "<br>Saldırı: " + bilgisayarSaldiri+ "<br>Dayanıklılık: " + bilgisayarDayaniklilik  +"<br>SeviyePuanı: " + SeviyePuani_b + "</html>");
        bilgisayarKartLabel.setPreferredSize(new Dimension(150, 200));
        bilgisayarKartLabel.setOpaque(true);
        bilgisayarKartLabel.setBackground(new Color(80, 100, 10)); // Lacivert arka plan
        bilgisayarKartLabel.setForeground(Color.WHITE); // Yazı rengini beyaz yap

        // Orta paneline kartları ekle
        ortaPanel.add(oyuncuKartLabel);
        ortaPanel.add(new JLabel("VS")); // Karşılaştırma için
        ortaPanel.add(bilgisayarKartLabel);
    }
    frame.revalidate();
    frame.repaint();
}
    // Kart karşılaştırma fonksiyonu
   public void kartlariKiyasla() {
    if (secilenKartlar.size() == 3) { // Oyuncunun seçtiği 3 kart ve bilgisayarın 3 kartı karşılaştırılacak
        int oyuncuSkorArtisi = 0;
        int bilgisayarSkorArtisi = 0;

        for (int i = 0; i < 3; i++) {
            Savas_Araclari oyuncuKart = (Savas_Araclari) secilenKartlar.get(i);
            Savas_Araclari bilgisayarKart = (Savas_Araclari) Bilgisayar.kartListesi.get(i);

            int oyuncuSaldiri = oyuncuKart.hesaplaSaldiri(bilgisayarKart);
            int bilgisayarSaldiri = bilgisayarKart.hesaplaSaldiri(oyuncuKart);

            // Kartların dayanıklılığını güncelle
            bilgisayarKart.setDayaniklilik(bilgisayarKart.getDayaniklilik() - oyuncuSaldiri);
            oyuncuKart.setDayaniklilik(oyuncuKart.getDayaniklilik() - bilgisayarSaldiri);

            if (bilgisayarKart.getDayaniklilik() <= 0 && oyuncuKart.getDayaniklilik() > 0) {
                int kazanc = Math.max(10, bilgisayarKart.getSeviyePuani());
                oyuncuKart.setSeviyePuani(oyuncuKart.getSeviyePuani() + kazanc);
                oyuncuSkorArtisi += kazanc;
            }

            if (oyuncuKart.getDayaniklilik() <= 0 && bilgisayarKart.getDayaniklilik() > 0) {
                int kazanc = Math.max(10, oyuncuKart.getSeviyePuani());
                bilgisayarKart.setSeviyePuani(bilgisayarKart.getSeviyePuani() + kazanc);
                bilgisayarSkorArtisi += kazanc;
            }
        }

        // Tur sonrası skor güncellenmesi
        oyuncuSkor += oyuncuSkorArtisi;
        bilgisayarSkor += bilgisayarSkorArtisi;


        kartlariTemizle(); // Elenen kartları temizle

        // Her turda bir kart ekleme
        Kart_Olustur(insan, oyuncuSkor);
        Kart_Olustur(Bilgisayar, bilgisayarSkor);

        Kartlari_cizdir(); // Güncellenen kartları tekrar çiz
        secilenKartlar.clear(); // Seçilen kartları temizle

        turSayisi++; // Tur sayısını artır
        JOptionPane.showMessageDialog(frame, String.format("Tur %d Sonucu:\nOyuncu Skoru: %d\nBilgisayar Skoru: %d",turSayisi, oyuncuSkor, bilgisayarSkor));

        oynatButton.setEnabled(false); // Yeni tur için butonu devre dışı bırak

        if (oyunSonuKontrol()) return;
    } else {
        JOptionPane.showMessageDialog(frame, "Lütfen 3 kart seçiniz!");
    }
}
  public void kartlariTemizle() {
    // Oyuncunun kartları için kontrol
    boolean oyuncuKartElendi = insan.kartListesi.removeIf(kart -> {
        Savas_Araclari savasKart = (Savas_Araclari) kart;
        boolean elendi = savasKart.getDayaniklilik() <= 0;
        if (elendi) {
            // Elenen kartın seviye puanını al
            int rakipSeviyePuani = Bilgisayar.kartListesi.stream()
                                                           .mapToInt(k -> ((Savas_Araclari) k).getSeviyePuani())
                                                           .sum();
            // Seviye puanını 10'dan küçükse 10 puan olarak ekle
            int kazanc = Math.max(10, rakipSeviyePuani);  // Rakipten kazanç
            oyuncuSkor += kazanc;  // Kazanç oyuncunun skoruna ekleniyor
            savasKart.setSeviyePuani(savasKart.getSeviyePuani() + kazanc);  // Oyuncunun seviye puanı arttırılıyor
            System.out.println("Oyuncunun bir kartı elendi: " + savasKart.getClass().getSimpleName());
        }
        return elendi;
    });

    // Bilgisayarın kartları için kontrol
    boolean bilgisayarKartElendi = Bilgisayar.kartListesi.removeIf(new Predicate<Savas_Araclari>() {
        @Override
        public boolean test(Savas_Araclari kart) {
            Savas_Araclari savasKart = (Savas_Araclari) kart;
            boolean elendi = savasKart.getDayaniklilik() <= 0;
            if (elendi) {
                // Elenen kartın seviye puanını al
                int rakipSeviyePuani = insan.kartListesi.stream()
                        .mapToInt(k -> ((Savas_Araclari) k).getSeviyePuani())
                        .sum();
                // Seviye puanını 10'dan küçükse 10 puan olarak ekle
                int kazanc = Math.max(10, rakipSeviyePuani);  // Rakipten kazanç
                bilgisayarSkor += kazanc;  // Kazanç bilgisayarın skoruna ekleniyor
                savasKart.setSeviyePuani(savasKart.getSeviyePuani() + kazanc);  // Bilgisayarın seviye puanı arttırılıyor
                System.out.println("TUR: " +turSayisi+"Bilgisayarın bir kartı elendi: " + savasKart.getClass().getSimpleName());
            }
            return elendi;
        }
    });

    // Eğer herhangi bir kart elendiyse, kartları yeniden çiz
    if (oyuncuKartElendi || bilgisayarKartElendi) {
        Kartlari_cizdir(); // Görsel güncelleme
    }
}
   public boolean oyunSonuKontrol() {
    // Eğer oyuncunun kartları bitti
    if (insan.kartListesi.isEmpty()) {
        JOptionPane.showMessageDialog(frame, "Bilgisayar kazandı! Final Skoru: " + bilgisayarSkor);
        Kartlari_cizdir(); // Kartları yeniden çizdir
        return yenidenOyna(); // Yeni oyun başlat
    } 
    // Eğer bilgisayarın kartları bitti
    else if (Bilgisayar.kartListesi.isEmpty()) {
        Kartlari_cizdir(); // Kartları yeniden çizdir
        JOptionPane.showMessageDialog(frame, insan.getOyuncuAdi() + " kazandı! Final Skoru: " + oyuncuSkor);
        return yenidenOyna(); // Yeni oyun başlat
    } 
    // 5 tur sona erdiğinde
    else if (turSayisi >= tursayimax) {
        if (oyuncuSkor > bilgisayarSkor) {
            Kartlari_cizdir(); // Kartları yeniden çizdir
            JOptionPane.showMessageDialog(frame, insan.getOyuncuAdi() + " kazandı! Final Skoru: " + oyuncuSkor);
        } else if (bilgisayarSkor > oyuncuSkor) {
            Kartlari_cizdir(); // Kartları yeniden çizdir
            JOptionPane.showMessageDialog(frame, "Bilgisayar kazandı! Final Skoru: " + bilgisayarSkor);
        } else {
            Kartlari_cizdir(); // Kartları yeniden çizdir
            JOptionPane.showMessageDialog(frame, "Beraberlik! Skorlar eşit!");
        }
        return yenidenOyna(); // Yeni oyun başlat
    }
    return false;
}

    public boolean yenidenOyna() {
        int cevap = JOptionPane.showConfirmDialog(frame, "Tekrar oynamak ister misiniz?", "Oyun Bitti", JOptionPane.YES_NO_OPTION);
        if (cevap == JOptionPane.YES_OPTION) {
            Oyun Oyun; // Yeni oyun başlat
            Oyun = new Oyun();
            return true;
        } else {
            System.exit(0); // Uygulamadan çık
            return false;
        }
    }

    public void turSonucYazdir() {
        turSayisi++; 
// Tur sayısını artırmayı unutmayalım
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("savas_dosyasi.txt", true))) {
            writer.write("Tur: " + turSayisi + "\n");
            writer.write("Oyuncu Skoru: " + oyuncuSkor + "\n");
            writer.write("Bilgisayar Skoru: " + bilgisayarSkor + "\n");
            writer.write("Oyuncu Kartları: " + insan.kartListesi.size() + "\n");
            writer.write("Bilgisayar Kartları: " + Bilgisayar.kartListesi.size() + "\n");
            writer.write("-----------------------------\n");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Tur sonucu dosyaya yazılamadı! Hata: " + e.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }
public void kartlariGoster(Oyuncu oyuncu) {
    StringBuilder builder = new StringBuilder();
    builder.append("Kart Listesi:\n");
    for (Savas_Araclari kart : oyuncu.getKartListesi()) { // getKartListesi() kullanıyoruz
        builder.append(String.format("Tur: %s, Vuruş: %d, Dayanıklılık: %d, Seviye: %d\n",
                kart.getClass().getSimpleName(), kart.getVurus(), kart.getDayaniklilik(), kart.getSeviyePuani()));
    }
    JOptionPane.showMessageDialog(frame, builder.toString());
}



    public static void main(String[] args) {
        SwingUtilities.invokeLater(Oyun::new);
    }
}