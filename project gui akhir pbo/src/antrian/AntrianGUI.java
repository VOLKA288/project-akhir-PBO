package antrian;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import javax.swing.table.TableRowSorter;
import javax.swing.RowSorter;
import javax.swing.SortOrder;

public class AntrianGUI extends JFrame {

    private JTextField txtNama;
    private JComboBox<String> cbUser;
    private JComboBox<String> cbLayanan;
    private JTable tableAntrian;
    private JTable tableRiwayat;
    private DefaultTableModel modelAntrian;
    private DefaultTableModel modelRiwayat;
    private AntrianService service = new AntrianService();

    public AntrianGUI() {
        setTitle("Antrian Layanan Kampus");
        setSize(900, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

    /*== HEADER == */
        JLabel title = new JLabel("SISTEM ANTRIAN LAYANAN KAMPUS", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        JPanel header = new JPanel();
        header.setBackground(new Color(45, 118, 232));
        header.add(title);

        add(header, BorderLayout.NORTH);

        /* == FORM INPUT == */
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Input Data"));

        txtNama = new JTextField();
        cbUser = new JComboBox<>(new String[]{"Mahasiswa", "Dosen", "Tamu"});
        cbLayanan = new JComboBox<>(new String[]{"Akademik", "Perpustakaan", "TU"});

        JButton btnTambah = new JButton("+ Tambah");
        JButton btnPanggil = new JButton("-> Panggil");

        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("Jenis User"));
        form.add(cbUser);
        form.add(new JLabel("Layanan"));
        form.add(cbLayanan);
        form.add(btnTambah);
        form.add(btnPanggil);

        add(form, BorderLayout.WEST);

        /* == TABLE ANTRIAN == */
        modelAntrian = new DefaultTableModel(
                new String[]{"No", "Nama", "User", "Layanan", "Estimasi", "Prioritas"}, 0
        );
        tableAntrian = new JTable(modelAntrian);

        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(modelAntrian);
        sorter.setSortKeys(
                java.util.List.of(
                        new RowSorter.SortKey(5, SortOrder.ASCENDING)
                )
        );
        tableAntrian.setRowSorter(sorter);

        /* == TABLE RIWAYAT == */
        modelRiwayat = new DefaultTableModel(
                new String[]{"No", "Nama", "User", "Layanan", "Estimasi", "Status"}, 0
        );
        tableRiwayat = new JTable(modelRiwayat);

        JPanel panelAntrian = new JPanel(new BorderLayout());
        panelAntrian.setBorder(BorderFactory.createTitledBorder("Antrian Aktif"));
        panelAntrian.add(new JScrollPane(tableAntrian));

        JPanel panelRiwayat = new JPanel(new BorderLayout());
        panelRiwayat.setBorder(BorderFactory.createTitledBorder("Riwayat Layanan"));
        panelRiwayat.add(new JScrollPane(tableRiwayat));

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                panelAntrian,
                panelRiwayat
        );
        splitPane.setDividerLocation(230);

        add(splitPane, BorderLayout.CENTER);

        /* == EVENT == */
        btnTambah.addActionListener(e -> tambah());
        btnPanggil.addActionListener(e -> panggil());
    }

    /* == LOGIC == */

    private void tambah() {
        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama wajib diisi!");
            return;
        }

        String jenis = cbUser.getSelectedItem().toString();
        String layanan = cbLayanan.getSelectedItem().toString();

        User user = switch (jenis) {
            case "Dosen" -> new Dosen(nama, layanan);
            case "Tamu" -> new Tamu(nama, layanan);
            default -> new Mahasiswa(nama, layanan);
        };

        AntrianItem item = service.tambah(user);

        modelAntrian.addRow(new Object[]{
                item.getNomor(),
                user.getNama(),
                jenis,
                user.getLayanan(),
                item.getEstimasiMenit(),
                user.getPrioritas()
        });

        txtNama.setText("");
    }

    private void panggil() {
        if (service.kosong()) {
            JOptionPane.showMessageDialog(this, "Antrian kosong!");
            return;
        }

        AntrianItem item = service.panggil();
        User user = item.getUser();

        // hapus dari tabel antrian
        for (int i = 0; i < modelAntrian.getRowCount(); i++) {
            if ((int) modelAntrian.getValueAt(i, 0) == item.getNomor()) {
                modelAntrian.removeRow(i);
                break;
            }
        }

        // tambah ke riwayat
        modelRiwayat.addRow(new Object[]{
                item.getNomor(),
                user.getNama(),
                user.getClass().getSimpleName(),
                user.getLayanan(),
                item.getEstimasiMenit(),
                "Selesai"
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AntrianGUI().setVisible(true));
    }
}
