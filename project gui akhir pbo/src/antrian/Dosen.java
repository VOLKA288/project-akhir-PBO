package antrian;

public class Dosen extends User {
    public Dosen(String nama, String layanan) {
        super(nama, layanan);
    }

    @Override
    public int getPrioritas() {
        return 1;
    }
}
