public class Mekanik {
    private String idMekanik;
    private String nama;

    public Mekanik(String idMekanik, String nama) {
        this.idMekanik = idMekanik;
        this.nama = nama;
    }

    public String getIdMekanik() {
        return idMekanik;
    }

    public String getNama() {
        return nama;
    }

    @Override
    public String toString() {
        return idMekanik + " - " + nama;
    }
}