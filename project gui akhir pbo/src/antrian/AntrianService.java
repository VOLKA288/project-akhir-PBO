package antrian;

import java.util.*;

public class AntrianService {

    private PriorityQueue<AntrianItem> antrian =
            new PriorityQueue<>(
                    Comparator.comparingInt(a -> a.getUser().getPrioritas())
            );
    private List<AntrianItem> riwayat = new ArrayList<>();

    private int nomor = 1;

    public AntrianItem tambah(User user) {
        int estimasi = switch (user.getLayanan()) {
            case "Akademik" -> 10;
            case "Perpustakaan" -> 7;
            default -> 5;
        };

        AntrianItem item = new AntrianItem(nomor++, user, estimasi);
        antrian.add(item);
        return item;
    }

    public AntrianItem panggil() {
        AntrianItem item = antrian.poll();
        if (item != null) {
            riwayat.add(item);
        }
        return item;
    }

    public boolean kosong() {
        return antrian.isEmpty();
    }

    public List<AntrianItem> getRiwayat() {
        return riwayat;
    }
}
