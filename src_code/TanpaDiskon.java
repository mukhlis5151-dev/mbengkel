public class TanpaDiskon implements DiskonStrategy {
    @Override
    public double hitungDiskon(double subtotal) {
        return 0.0;
    }

    @Override
    public String getKeterangan() {
        return "Tidak ada potongan diskon";
    }
}