package antrian;

public class Tamu extends User {
    public Tamu(String nama, String layanan) {
        super(nama, layanan);
    }

    @Override
    public int getPrioritas() {
        return 3;
    }
}
