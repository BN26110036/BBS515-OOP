public class Resepsiyonist extends Calisan {
    private String vardiya;

    // ad ve maas burada tekrar tanımlanmadı, Calisan sınıfından miras geliyor
    public Resepsiyonist(String ad, double maas, String vardiya) {
        super(ad, maas); // önce Calisan'ın constructor'ı çalışır
        this.vardiya = vardiya;
    }

    @Override
    public void bilgileriYazdir() {
        super.bilgileriYazdir(); // ad ve maaşı üst sınıf yazdırıyor
        System.out.println("Görev: Resepsiyonist");
        System.out.println("Vardiya: " + vardiya);
    }
}
