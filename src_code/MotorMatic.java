public class MotorMatic extends Motor {
    private int kapasitasCC;

    public MotorMatic(String platNomor, String merk, int tahunProduksi, Pelanggan pemilik, int kapasitasCC) {
        super(platNomor, merk, tahunProduksi, pemilik);
        this.kapasitasCC = kapasitasCC;
    }

    @Override
    public double hitungBiayaDasarServis() {
        if (kapasitasCC >= 150) {
            return 75000.0;
        } else {
            return 60000.0;
        }
    }

    @Override
    public String getJenisMotor() {
        return "Motor Matic";
    }

    @Override
    public String getDetailTeknis() {
        return kapasitasCC + " cc";
    }

    public int getKapasitasCC() {
        return kapasitasCC;
    }
}