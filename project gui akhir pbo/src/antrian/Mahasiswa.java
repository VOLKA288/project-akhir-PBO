package antrian;

public class Mahasiswa extends User {
    public Mahasiswa(String nama, String layanan) {
        super(nama, layanan);
    }

    @Override
    public int getPrioritas() {
        return 2;
    }
}
