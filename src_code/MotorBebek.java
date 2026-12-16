public class MotorBebek extends Motor {
    private String sistemBahanBakar;

    public MotorBebek(String platNomor, String merk, int tahunProduksi, Pelanggan pemilik, String sistemBahanBakar) {
        super(platNomor, merk, tahunProduksi, pemilik);
        this.sistemBahanBakar = sistemBahanBakar;
    }

    @Override
    public double hitungBiayaDasarServis() {
        if (sistemBahanBakar.equalsIgnoreCase("Karburator")) {
            return 50000.0;
        } else {
            return 45000.0;
        }
    }

    @Override
    public String getJenisMotor() {
        return "Motor Bebek";
    }

    @Override
    public String getDetailTeknis() {
        return "Sistem " + sistemBahanBakar;
    }

    public String getSistemBahanBakar() {
        return sistemBahanBakar;
    }
}