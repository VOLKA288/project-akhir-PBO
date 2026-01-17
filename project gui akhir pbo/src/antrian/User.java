package antrian;

public abstract class User {
    protected String nama;
    protected String layanan;

    public User(String nama, String layanan) {
        this.nama = nama;
        this.layanan = layanan;
    }

    public String getNama() {
        return nama;
    }

    public String getLayanan() {
        return layanan;
    }

    public abstract int getPrioritas();
}
