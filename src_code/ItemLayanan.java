public class ItemLayanan {
    private String namaItem;
    private String kategori;
    private double hargaSatuan;
    private int jumlah;

    public ItemLayanan(String namaItem, String kategori, double hargaSatuan, int jumlah) {
        this.namaItem = namaItem;
        this.kategori = kategori;

        if (hargaSatuan < 0) {
            this.hargaSatuan = 0.0;
        } else {
            this.hargaSatuan = hargaSatuan;
        }

        if (jumlah <= 0) {
            this.jumlah = 1;
        } else {
            this.jumlah = jumlah;
        }
    }

    public double hitungSubtotalItem() {
        return hargaSatuan * jumlah;
    }

    public String getNamaItem() {
        return namaItem;
    }

    public String getKategori() {
        return kategori;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public int getJumlah() {
        return jumlah;
    }

    @Override
    public String toString() {
        return "- [" + kategori + "] " + namaItem + " x" + jumlah + " : Rp " + hitungSubtotalItem();
    }
}