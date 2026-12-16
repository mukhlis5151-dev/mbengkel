public class WorkOrder {
    private String noOrder;
    private Motor motor;
    private Mekanik mekanik;
    private ItemLayanan[] daftarItem;
    private int jumlahItem;
    private DiskonStrategy diskonStrategy;
    private String status;
    private String metodeBayar;

    public WorkOrder(String noOrder, Motor motor, Mekanik mekanik) {
        this.noOrder = noOrder;
        this.motor = motor;
        this.mekanik = mekanik;
        this.daftarItem = new ItemLayanan[50];
        this.jumlahItem = 0;
        this.diskonStrategy = new TanpaDiskon();
        this.status = "PROSES";
        this.metodeBayar = "-";
    }

    public void tambahItem(ItemLayanan item) {
        if (jumlahItem < daftarItem.length) {
            daftarItem[jumlahItem] = item;
            jumlahItem++;
            evaluasiPromo();
        }
    }

    public void tambahItem(String namaItem, String kategori, double hargaSatuan, int jumlah) {
        tambahItem(new ItemLayanan(namaItem, kategori, hargaSatuan, jumlah));
    }

    private void evaluasiPromo() {
        DiskonMinimalTransaksi aturanPromo = new DiskonMinimalTransaksi();
        if (hitungSubtotal() >= aturanPromo.getBatasMinimal()) {
            this.diskonStrategy = aturanPromo;
        } else {
            this.diskonStrategy = new TanpaDiskon();
        }
    }

    public double hitungSubtotal() {
        double total = 0.0;
        for (int i = 0; i < jumlahItem; i++) {
            total += daftarItem[i].hitungSubtotalItem();
        }
        return total;
    }

    public double hitungDiskon() {
        return diskonStrategy.hitungDiskon(hitungSubtotal());
    }

    public double hitungTotalAkhir() {
        return hitungSubtotal() - hitungDiskon();
    }

    public boolean selesaikanPembayaran(Pembayaran pembayaran) {
        if (status.equals("SELESAI - LUNAS")) {
            System.out.println("Order ini sudah dibayar sebelumnya.");
            return false;
        }
        double tagihan = hitungTotalAkhir();
        if (pembayaran.prosesBayar(tagihan)) {
            this.status = "SELESAI - LUNAS";
            this.metodeBayar = pembayaran.getMetodePembayaran();
            return true;
        }
        return false;
    }

    public String getNoOrder() {
        return noOrder;
    }

    public Motor getMotor() {
        return motor;
    }

    public Mekanik getMekanik() {
        return mekanik;
    }

    public String getStatus() {
        return status;
    }

    public int getJumlahItem() {
        return jumlahItem;
    }

    public void cetakDetail() {
        System.out.println("==========================================================");
        System.out.println("             NOTA SERVIS BENGKEL MOTOCARE MANDIRI         ");
        System.out.println("==========================================================");
        System.out.println("No. Order  : " + noOrder + " | Status: " + status);
        System.out.println("Pelanggan  : " + motor.getPemilik());
        System.out.println("Unit Motor : " + motor.getMerk() + " (" + motor.getPlatNomor() + ") - " + motor.getDetailTeknis());
        System.out.println("Mekanik    : " + mekanik.getNama());
        System.out.println("----------------------------------------------------------");
        for (int i = 0; i < jumlahItem; i++) {
            System.out.println((i + 1) + ". " + daftarItem[i]);
        }
        System.out.println("----------------------------------------------------------");
        System.out.println("Subtotal   : Rp " + hitungSubtotal());
        System.out.println("Keterangan : " + diskonStrategy.getKeterangan() + " (-Rp " + hitungDiskon() + ")");
        System.out.println("TOTAL BAYAR: Rp " + hitungTotalAkhir());
        System.out.println("Pembayaran : " + metodeBayar);
        System.out.println("==========================================================\n");
    }
}