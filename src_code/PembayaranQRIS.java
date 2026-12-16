public class PembayaranQRIS implements Pembayaran {
    @Override
    public boolean prosesBayar(double totalTagihan) {
        if (totalTagihan <= 0) {
            System.out.println("Gagal: Total tagihan tidak valid!");
            return false;
        }
        System.out.println("Pembayaran QRIS sebesar Rp " + totalTagihan + " BERHASIL!");
        return true;
    }

    @Override
    public String getMetodePembayaran() {
        return "QRIS";
    }
}