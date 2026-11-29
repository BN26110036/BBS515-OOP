public class Main {
    public static void main(String[] args) {
        // 1) Resepsiyonist nesnesi
        Resepsiyonist resepsiyonist = new Resepsiyonist("Ayşe Demir", 32000.0, "Gündüz");

        // 2) TemizlikGorevlisi nesnesi
        TemizlikGorevlisi temizlikGorevlisi = new TemizlikGorevlisi("Mehmet Kaya", 28000.0, "3. Kat");

        // 3) İlk nesnenin bilgileri
        resepsiyonist.bilgileriYazdir();

        // 4) Ayırıcı çizgi
        System.out.println("------------------------");

        // 5) İkinci nesnenin bilgileri
        temizlikGorevlisi.bilgileriYazdir();
    }
}
