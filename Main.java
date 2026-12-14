public class Main {
  public static void main(String[] args) {
    // 1. Başlık Satırı (Kendi adınızı ve öğrenci numaranızı giriniz)
    System.out.println("BPR215 Ödev 1 | MehmetCemErkan | 250053439");
    System.out.println("==========================================================");

    // 2. Tarayıcı Geçmişi Senaryosu
    System.out.println("\n--- TARAYICI GEÇMİŞİ SENARYOSU ---");
    BrowserHistory browser = new BrowserHistory("https://www.google.com");
    browser.printState();

    browser.visit("https://www.github.com");
    browser.printState();

    browser.visit("https://docs.oracle.com");
    browser.printState();

    browser.visit("https://stackoverflow.com");
    browser.printState();

    browser.visit("https://www.wikipedia.org");
    browser.printState();

    System.out.println("\n[İki kez geri gidiliyor]");
    browser.back();
    browser.printState();

    browser.back();
    browser.printState();

    System.out.println("\n[Bir kez ileri gidiliyor]");
    browser.forward();
    browser.printState();

    System.out.println("\n[Yeni sayfa ziyaret ediliyor - İleri yığını temizlenmeli]");
    browser.visit("https://www.youtube.com");
    browser.printState();

    System.out.println("\n[Geri gidilemeyene kadar back() çağrılıyor]");
    while (browser.back()) {
      browser.printState();
    }
    System.out.println("Geri gidilecek başka sayfa kalmadı.");
    browser.printState();

    System.out.println("\n[Geçersiz URL (http://) testi]");
    try {
      browser.visit("http://guvensizsite.com");
    } catch (IllegalArgumentException e) {
      System.out.println("Hata yakalandı: " + e.getMessage());
    }
    browser.printState();

    // 3. İndirme Yöneticisi Senaryosu
    System.out.println("\n--- İNDİRME YÖNETİCİSİ SENARYOSU ---");
    DownloadManager manager = new DownloadManager();
    manager.printState();

    System.out.println("\n[İlk 6 indirme ekleniyor - Kapasite 4'ten 8'e çıkacak]");
    manager.add(new Download("analiz.pdf", 12));
    manager.printState();

    manager.add(new Download("bütçe.xlsx", 5));
    manager.printState();

    manager.add(new Download("sunum.pptx", 28));
    manager.printState();

    manager.add(new Download("video.mp4", 150));
    manager.printState();

    manager.add(new Download("arsiv.zip", 85));
    manager.printState();

    manager.add(new Download("kodlar.java", 2));
    manager.printState();

    System.out.println("\n[3 indirme işleniyor]");
    manager.processNext();
    manager.printState();

    manager.processNext();
    manager.printState();

    manager.processNext();
    manager.printState();

    System.out.println("\n[3 yeni indirme daha ekleniyor - Dairesel başa dönme durumu]");
    manager.add(new Download("rapor.docx", 18));
    manager.printState();

    manager.add(new Download("veri.csv", 40));
    manager.printState();

    manager.add(new Download("yedek.tar", 210));
    manager.printState();

    System.out.println("\n[Kalan tüm indirmeler işleniyor]");
    while (manager.getPendingMb() > 0) {
      manager.processNext();
      manager.printState();
    }

    System.out.println("\n[Boş kuyrukta processNext() çağrılıyor]");
    manager.processNext();
    manager.printState();
  }
}
