import javax.swing.*;
import java.awt.*;

public class TiketGUI extends JFrame {
    private final JTextField namaField = new JTextField(20);
    private final JTextField eventField = new JTextField(20);
    private final JTextField hargaField = new JTextField(20);
    private final JComboBox<String> jenisBox = new JComboBox<>(new String[]{"Konser", "Bioskop"});
    private final JTextField detailField = new JTextField(20);
    private final JTextArea hasilArea = new JTextArea(8, 30);

    public TiketGUI() {
        setTitle("Aplikasi Tiket");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        form.add(new JLabel("Jenis Tiket"));
        form.add(jenisBox);
        form.add(new JLabel("Nama"));
        form.add(namaField);
        form.add(new JLabel("Event"));
        form.add(eventField);
        form.add(new JLabel("Harga"));
        form.add(hargaField);
        form.add(new JLabel("Artis / Studio"));
        form.add(detailField);

        JButton tombol = new JButton("Tampilkan");
        tombol.addActionListener(e -> tampilkanTiket());

        hasilArea.setEditable(false);

        JPanel atas = new JPanel(new BorderLayout(10, 10));
        atas.add(form, BorderLayout.CENTER);
        atas.add(tombol, BorderLayout.SOUTH);

        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(hasilArea), BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void tampilkanTiket() {
        String nama = namaField.getText().trim();
        String event = eventField.getText().trim();
        String detail = detailField.getText().trim();

        if (nama.isEmpty() || event.isEmpty() || hargaField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama, event, dan harga harus diisi.");
            return;
        }

        double harga;
        try {
            harga = Double.parseDouble(hargaField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka.");
            return;
        }

        if (harga < 0) {
            JOptionPane.showMessageDialog(this, "Harga tidak boleh negatif!");
            return;
        }

        Tiket tiket;
        if ("Konser".equals(jenisBox.getSelectedItem())) {
            tiket = new TiketKonser(nama, event, harga, detail);
        } else {
            tiket = new TiketBioskop(nama, event, harga, detail);
        }

        hasilArea.setText(tiket.tampilkanInfo());
    }
}
