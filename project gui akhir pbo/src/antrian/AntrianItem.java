package antrian;

public class AntrianItem {
    private int nomor;
    private User user;
    private int estimasiMenit;

    public AntrianItem(int nomor, User user, int estimasiMenit) {
        this.nomor = nomor;
        this.user = user;
        this.estimasiMenit = estimasiMenit;
    }

    public int getNomor() {
        return nomor;
    }

    public User getUser() {
        return user;
    }

    public int getEstimasiMenit() {
        return estimasiMenit;
    }
}
