public class SistemBengkel {
    private Pelanggan[] daftarPelanggan;
    private int jumlahPelanggan;

    private Motor[] daftarMotor;
    private int jumlahMotor;

    private Mekanik[] daftarMekanik;
    private int jumlahMekanik;

    private WorkOrder[] daftarOrder;
    private int jumlahOrder;

    public SistemBengkel() {
        daftarPelanggan = new Pelanggan[50];
        jumlahPelanggan = 0;

        daftarMotor = new Motor[50];
        jumlahMotor = 0;

        daftarMekanik = new Mekanik[10];
        jumlahMekanik = 0;

        daftarOrder = new WorkOrder[50];
        jumlahOrder = 0;

        inisialisasiDataAwal();
    }

    private void inisialisasiDataAwal() {
        Mekanik m1 = new Mekanik("MK-01", "Cak Budi");
        Mekanik m2 = new Mekanik("MK-02", "Mas Andi");
        daftarMekanik[jumlahMekanik] = m1;
        jumlahMekanik++;
        daftarMekanik[jumlahMekanik] = m2;
        jumlahMekanik++;

        Pelanggan p1 = new Pelanggan("PL-01", "Rina Wijaya", "08123456789");
        Pelanggan p2 = new Pelanggan("PL-02", "Doni Kusuma", "08567891234");
        tambahPelanggan(p1);
        tambahPelanggan(p2);

        Motor motor1 = new MotorMatic("L 1234 AB", "Honda Vario 160", 2023, p1, 160);
        Motor motor2 = new MotorBebek("L 5678 XY", "Yamaha Jupiter Z1", 2021, p2, "Injeksi");
        tambahMotor(motor1);
        tambahMotor(motor2);

        WorkOrder wo1 = new WorkOrder("WO-2026-1", motor1, m1);
        wo1.tambahItem("Servis Rutin (" + motor1.getJenisMotor() + ")", "Jasa", motor1.hitungBiayaDasarServis(), 1);
        wo1.tambahItem("Oli Mesin Matic SPX2", "Sparepart", 65000, 1);
        tambahOrder(wo1);

        WorkOrder wo2 = new WorkOrder("WO-2026-2", motor2, m2);
        wo2.tambahItem("Servis Rutin (" + motor2.getJenisMotor() + ")", "Jasa", motor2.hitungBiayaDasarServis(), 1);
        wo2.tambahItem("Ban Luar Belakang Tubeless", "Sparepart", 220000, 1);
        tambahOrder(wo2);
    }

    public boolean tambahPelanggan(Pelanggan p) {
        if (jumlahPelanggan < daftarPelanggan.length) {
            daftarPelanggan[jumlahPelanggan] = p;
            jumlahPelanggan++;
            return true;
        }
        return false;
    }

    public boolean tambahMotor(Motor m) {
        if (jumlahMotor < daftarMotor.length) {
            daftarMotor[jumlahMotor] = m;
            jumlahMotor++;
            return true;
        }
        return false;
    }

    public boolean tambahOrder(WorkOrder wo) {
        if (jumlahOrder < daftarOrder.length) {
            daftarOrder[jumlahOrder] = wo;
            jumlahOrder++;
            return true;
        }
        return false;
    }

    public Motor cariMotor(String plat) {
        for (int i = 0; i < jumlahMotor; i++) {
            if (daftarMotor[i].getPlatNomor().equalsIgnoreCase(plat)) {
                return daftarMotor[i];
            }
        }
        return null;
    }

    public WorkOrder cariOrder(String noOrder) {
        for (int i = 0; i < jumlahOrder; i++) {
            if (daftarOrder[i].getNoOrder().equalsIgnoreCase(noOrder)) {
                return daftarOrder[i];
            }
        }
        return null;
    }

    public double hitungTotalPendapatanLunas() {
        double totalPendapatan = 0.0;
        for (int i = 0; i < jumlahOrder; i++) {
            if (daftarOrder[i].getStatus().equals("SELESAI - LUNAS")) {
                totalPendapatan += daftarOrder[i].hitungTotalAkhir();
            }
        }
        return totalPendapatan;
    }

    public Pelanggan[] getDaftarPelanggan() {
        return daftarPelanggan;
    }

    public int getJumlahPelanggan() {
        return jumlahPelanggan;
    }

    public Motor[] getDaftarMotor() {
        return daftarMotor;
    }

    public int getJumlahMotor() {
        return jumlahMotor;
    }

    public Mekanik[] getDaftarMekanik() {
        return daftarMekanik;
    }

    public int getJumlahMekanik() {
        return jumlahMekanik;
    }

    public WorkOrder[] getDaftarOrder() {
        return daftarOrder;
    }

    public int getJumlahOrder() {
        return jumlahOrder;
    }
}