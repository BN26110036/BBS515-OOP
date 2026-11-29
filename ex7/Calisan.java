public class Calisan {
    protected String ad;
    protected double maas;

    // Parametreli constructor
    public Calisan(String ad, double maas) {
        this.ad = ad;
        this.maas = maas;
    }

    // Ortak bilgileri (ad ve maaş) yazdırır
    public void bilgileriYazdir() {
        System.out.println("Çalışan: " + ad);
        System.out.println("Maaş: " + maas);
    }
}
