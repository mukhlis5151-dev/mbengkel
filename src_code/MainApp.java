import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SistemBengkel bengkel = new SistemBengkel();
        int pilihan = -1;

        while (pilihan != 0) {
            System.out.println("\n=== MBENGKEL - BENGKEL MOTOCARE MANDIRI ===");
            System.out.println("1. [Proses 1] Registrasi Pelanggan & Unit Motor Baru");
            System.out.println("2. [Proses 2] Buat Work Order Servis & Tambah Item");
            System.out.println("3. [Proses 3] Pembayaran & Cetak Nota Servis");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu [0-3]: ");
            pilihan = Integer.parseInt(input.nextLine());

            if (pilihan == 1) {
                System.out.println("\n>> [PROSES 1] REGISTRASI PELANGGAN & UNIT MOTOR");
                System.out.print("Plat Nomor Motor : ");
                String plat = input.nextLine();

                if (bengkel.cariMotor(plat) != null) {
                    System.out.println("Gagal: Plat nomor " + plat.toUpperCase() + " sudah terdaftar!");
                } else {
                    String idPelanggan = "PL-0" + (bengkel.getJumlahPelanggan() + 1);
                    System.out.print("Nama Pelanggan   : ");
                    String nama = input.nextLine();
                    System.out.print("No. Telepon      : ");
                    String noTelepon = input.nextLine();

                    Pelanggan pelangganBaru = new Pelanggan(idPelanggan, nama, noTelepon);

                    System.out.println("Jenis Motor:");
                    System.out.println("  1. Motor Matic");
                    System.out.println("  2. Motor Bebek");
                    System.out.print("Pilih Jenis Motor [1/2]: ");
                    int jenisMotor = Integer.parseInt(input.nextLine());

                    System.out.print("Merk/Tipe Motor  : ");
                    String merk = input.nextLine();
                    System.out.print("Tahun Produksi   : ");
                    int tahun = Integer.parseInt(input.nextLine());

                    if (jenisMotor == 1) {
                        System.out.print("Kapasitas Mesin (CC): ");
                        int cc = Integer.parseInt(input.nextLine());
                        Motor motorMatic = new MotorMatic(plat, merk, tahun, pelangganBaru, cc);
                        bengkel.tambahPelanggan(pelangganBaru);
                        bengkel.tambahMotor(motorMatic);
                        System.out.println("Registrasi berhasil: " + motorMatic);
                    } else if (jenisMotor == 2) {
                        System.out.println("Sistem Bahan Bakar:");
                        System.out.println("  1. Injeksi");
                        System.out.println("  2. Karburator");
                        System.out.print("Pilih Sistem Bahan Bakar [1/2]: ");
                        int pilihBBM = Integer.parseInt(input.nextLine());

                        String sistemBBM;
                        if (pilihBBM == 1) {
                            sistemBBM = "Injeksi";
                        } else {
                            sistemBBM = "Karburator";
                        }

                        Motor motorBebek = new MotorBebek(plat, merk, tahun, pelangganBaru, sistemBBM);
                        bengkel.tambahPelanggan(pelangganBaru);
                        bengkel.tambahMotor(motorBebek);
                        System.out.println("Registrasi berhasil: " + motorBebek);
                    } else {
                        System.out.println("Gagal: Pilihan jenis motor hanya 1 atau 2.");
                    }
                }

            } else if (pilihan == 2) {
                System.out.println("\n>> [PROSES 2] PEMBUATAN WORK ORDER SERVIS");
                for (int i = 0; i < bengkel.getJumlahMotor(); i++) {
                    System.out.println((i + 1) + ". " + bengkel.getDaftarMotor()[i]);
                }

                System.out.print("Masukkan Plat Nomor Motor: ");
                String plat = input.nextLine();
                Motor motorDipilih = bengkel.cariMotor(plat);

                if (motorDipilih == null) {
                    System.out.println("Gagal: Unit motor dengan plat tersebut tidak ditemukan.");
                } else {
                    boolean sedangDiproses = false;
                    for (int i = 0; i < bengkel.getJumlahOrder(); i++) {
                        WorkOrder w = bengkel.getDaftarOrder()[i];
                        if (w.getMotor().getPlatNomor().equalsIgnoreCase(plat) && w.getStatus().equals("PROSES")) {
                            sedangDiproses = true;
                        }
                    }

                    if (sedangDiproses) {
                        System.out.println("Gagal: Motor ini masih memiliki Work Order berstatus PROSES (selesaikan pembayaran di menu 3 terlebih dahulu).");
                    } else {
                        System.out.println("Daftar Mekanik:");
                        for (int i = 0; i < bengkel.getJumlahMekanik(); i++) {
                            Mekanik mk = bengkel.getDaftarMekanik()[i];
                            System.out.println("  " + (i + 1) + ". " + mk);
                        }
                        System.out.print("Pilih Nomor Mekanik: ");
                        int idxMekanik = Integer.parseInt(input.nextLine()) - 1;

                        if (idxMekanik < 0 || idxMekanik >= bengkel.getJumlahMekanik()) {
                            System.out.println("Gagal: Nomor mekanik tidak valid.");
                        } else {
                            Mekanik mekanikDipilih = bengkel.getDaftarMekanik()[idxMekanik];
                            String noOrder = "WO-2026-" + (bengkel.getJumlahOrder() + 1);
                            WorkOrder woBaru = new WorkOrder(noOrder, motorDipilih, mekanikDipilih);

                            woBaru.tambahItem("Servis Rutin (" + motorDipilih.getJenisMotor() + ")",
                                    "Jasa", motorDipilih.hitungBiayaDasarServis(), 1);

                            System.out.print("Tambah item jasa / sparepart tambahan? (y/n): ");
                            while (input.nextLine().equalsIgnoreCase("y")) {
                                System.out.print("Kategori Item [1. Jasa / 2. Sparepart]: ");
                                int pilihKategori = Integer.parseInt(input.nextLine());
                                String kategori;
                                if (pilihKategori == 1) {
                                    kategori = "Jasa";
                                } else {
                                    kategori = "Sparepart";
                                }

                                System.out.print("Nama Item         : ");
                                String namaItem = input.nextLine();
                                System.out.print("Harga Satuan (Rp) : ");
                                double hargaSatuan = Double.parseDouble(input.nextLine());
                                System.out.print("Jumlah (Qty)      : ");
                                int jumlah = Integer.parseInt(input.nextLine());

                                woBaru.tambahItem(new ItemLayanan(namaItem, kategori, hargaSatuan, jumlah));
                                System.out.print("Tambah item lagi? (y/n): ");
                            }

                            bengkel.tambahOrder(woBaru);
                            System.out.println("Work Order berhasil dibuat!");
                            woBaru.cetakDetail();
                        }
                    }
                }

            } else if (pilihan == 3) {
                System.out.println("\n>> [PROSES 3] PEMBAYARAN & CETAK NOTA SERVIS");
                if (bengkel.getJumlahOrder() == 0) {
                    System.out.println("Belum ada data Work Order.");
                } else {
                    System.out.println("Daftar Work Order:");
                    for (int i = 0; i < bengkel.getJumlahOrder(); i++) {
                        WorkOrder w = bengkel.getDaftarOrder()[i];
                        System.out.println("- " + w.getNoOrder() + " | Status: " + w.getStatus()
                                + " | Total: Rp " + w.hitungTotalAkhir());
                    }

                    System.out.print("Masukkan No. Order (contoh WO-2026-1): ");
                    String noOrder = input.nextLine();
                    WorkOrder woBayar = bengkel.cariOrder(noOrder);

                    if (woBayar == null) {
                        System.out.println("Gagal: Nomor Work Order tidak ditemukan.");
                    } else {
                        woBayar.cetakDetail();
                        if (woBayar.getStatus().equals("SELESAI - LUNAS")) {
                            System.out.println("Order ini sudah lunas.");
                        } else {
                            System.out.println("Metode Pembayaran:");
                            System.out.println("  1. Tunai (Cash)");
                            System.out.println("  2. QRIS");
                            System.out.print("Pilih Metode Pembayaran [1/2]: ");
                            int metode = Integer.parseInt(input.nextLine());

                            Pembayaran pembayaran;
                            if (metode == 1) {
                                System.out.print("Masukkan Uang Tunai Diterima (Rp): ");
                                double uang = Double.parseDouble(input.nextLine());
                                pembayaran = new PembayaranTunai(uang);
                            } else {
                                pembayaran = new PembayaranQRIS();
                            }

                            if (woBayar.selesaikanPembayaran(pembayaran)) {
                                woBayar.cetakDetail();
                            }
                        }
                    }
                }

            } else if (pilihan == 0) {
                System.out.println("Sistem ditutup. Terima kasih!");
            } else {
                System.out.println("Pilihan menu tidak tersedia.");
            }
        }
    }
}