public class PembayaranTunai implements Pembayaran {
    private double uangDiterima;
    private double kembalian;

    public PembayaranTunai(double uangDiterima) {
        this.uangDiterima = uangDiterima;
        this.kembalian = 0.0;
    }

    @Override
    public boolean prosesBayar(double totalTagihan) {
        if (uangDiterima >= totalTagihan) {
            kembalian = uangDiterima - totalTagihan;
            System.out.println("Pembayaran Tunai Berhasil! Kembalian: Rp " + kembalian);
            return true;
        } else {
            double kurang = totalTagihan - uangDiterima;
            System.out.println("Gagal: Uang tunai kurang Rp " + kurang + " dari total tagihan!");
            return false;
        }
    }

    @Override
    public String getMetodePembayaran() {
        return "Tunai (Cash)";
    }

    public double getUangDiterima() {
        return uangDiterima;
    }

    public double getKembalian() {
        return kembalian;
    }
}