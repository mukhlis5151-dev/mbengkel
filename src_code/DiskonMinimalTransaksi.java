public class DiskonMinimalTransaksi implements DiskonStrategy {
    private double batasMinimal = 250000.0;
    private double persentaseDiskon = 0.10;

    public double getBatasMinimal() {
        return batasMinimal;
    }

    @Override
    public double hitungDiskon(double subtotal) {
        if (subtotal >= batasMinimal) {
            return subtotal * persentaseDiskon;
        }
        return 0.0;
    }

    @Override
    public String getKeterangan() {
        return "Promo Servis Hemat 10% (Min. Rp 250.000)";
    }
}