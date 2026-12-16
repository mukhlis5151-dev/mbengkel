public abstract class Motor {
    private String platNomor;
    private String merk;
    private int tahunProduksi;
    private Pelanggan pemilik;

    public Motor(String platNomor, String merk, int tahunProduksi, Pelanggan pemilik) {
        this.platNomor = platNomor.toUpperCase();
        this.merk = merk;
        this.tahunProduksi = tahunProduksi;
        this.pemilik = pemilik;
    }

    public abstract double hitungBiayaDasarServis();
    public abstract String getJenisMotor();
    public abstract String getDetailTeknis();

    public String getPlatNomor() {
        return platNomor;
    }

    public String getMerk() {
        return merk;
    }

    public int getTahunProduksi() {
        return tahunProduksi;
    }

    public Pelanggan getPemilik() {
        return pemilik;
    }

    @Override
    public String toString() {
        return "[" + getJenisMotor() + "] " + merk + " (" + platNomor + ") | "
                + getDetailTeknis() + " - Pemilik: " + pemilik.getNama();
    }
}