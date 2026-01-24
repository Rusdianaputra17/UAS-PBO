package view;

import controller.BarangController;
import model.Barang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FormBarang extends JFrame {

    JTextField txtKode, txtNama, txtStok, txtHarga;
    JComboBox<String> cbKategori;
    JTable table;
    DefaultTableModel model;

    BarangController controller = new BarangController();
    int selectedId;

    public FormBarang() {
        // Cek session admin
        if (FormLogin.sessionAdmin == null) {
            JOptionPane.showMessageDialog(this, "Anda harus login terlebih dahulu!");
            new FormLogin().setVisible(true);
            dispose();
            return;
        }

        setTitle("Sistem Inventaris Barang");
        setSize(750, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel l1 = new JLabel("Kode Barang");
        JLabel l2 = new JLabel("Nama Barang");
        JLabel l3 = new JLabel("Kategori");
        JLabel l4 = new JLabel("Stok");
        JLabel l5 = new JLabel("Harga");

        txtKode = new JTextField();
        txtNama = new JTextField();
        txtStok = new JTextField();
        txtHarga = new JTextField();

        cbKategori = new JComboBox<>(new String[]{"Elektronik", "ATK", "Makanan"});

        JButton btnInput = new JButton("Input");
        JButton btnUpdate = new JButton("Update");
        JButton btnHapus = new JButton("Hapus");
        JButton btnLogout = new JButton("Logout");

        l1.setBounds(20, 20, 100, 25);
        txtKode.setBounds(130, 20, 150, 25);
        l2.setBounds(20, 50, 100, 25);
        txtNama.setBounds(130, 50, 150, 25);
        l3.setBounds(20, 80, 100, 25);
        cbKategori.setBounds(130, 80, 150, 25);
        l4.setBounds(20, 110, 100, 25);
        txtStok.setBounds(130, 110, 150, 25);
        l5.setBounds(20, 140, 100, 25);
        txtHarga.setBounds(130, 140, 150, 25);

        btnInput.setBounds(20, 180, 80, 30);
        btnUpdate.setBounds(110, 180, 80, 30);
        btnHapus.setBounds(200, 180, 80, 30);
        btnLogout.setBounds(20, 220, 80, 30);

        model = new DefaultTableModel(
                new String[]{"ID", "Kode", "Nama", "Kategori", "Stok", "Harga"}, 0
        );
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(300, 20, 420, 300);

        add(l1); add(txtKode);
        add(l2); add(txtNama);
        add(l3); add(cbKategori);
        add(l4); add(txtStok);
        add(l5); add(txtHarga);
        add(btnInput); add(btnUpdate); add(btnHapus); add(btnLogout);
        add(sp);

        loadData();

        // Input Barang
        btnInput.addActionListener(e -> {
            if (txtKode.getText().isEmpty() || txtNama.getText().isEmpty() ||
            txtStok.getText().isEmpty() || txtHarga.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi sebelum input data!");
            return; // hentikan proses input
            }
            try {
                Barang b = new Barang();
                b.setKodeBarang(txtKode.getText());
                b.setNamaBarang(txtNama.getText());
                b.setKategori(cbKategori.getSelectedItem().toString());
                b.setStok(Integer.parseInt(txtStok.getText()));
                b.setHarga(Double.parseDouble(txtHarga.getText()));
                controller.insert(b);
                loadData();
                clearForm();

                JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Stok dan Harga harus berupa angka!");
            }
        });

        // Update barang
        btnUpdate.addActionListener(e -> {
            if (selectedId == 0) {
                JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu sebelum melakukan update!");
                return;
            }
            try {
                Barang b = new Barang();
                b.setId(selectedId);
                b.setKodeBarang(txtKode.getText());
                b.setNamaBarang(txtNama.getText());
                b.setKategori(cbKategori.getSelectedItem().toString());
                b.setStok(Integer.parseInt(txtStok.getText()));
                b.setHarga(Double.parseDouble(txtHarga.getText()));
                controller.update(b);
                loadData();
                clearForm();
                JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Stok dan Harga harus berupa angka!");
            }
        });

        // Hapus barang
        btnHapus.addActionListener(e -> {
            if (selectedId == 0) {
                JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu sebelum menghapus!");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, "Apakah yakin ingin menghapus?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                controller.delete(selectedId);
                clearForm();
                loadData();
            }
        });

        // Logout
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Apakah yakin ingin logout?", "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                FormLogin.sessionAdmin = null; 
                dispose(); 
                new FormLogin().setVisible(true); 
            }
        });

        // Pilih baris tabel
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                selectedId = Integer.parseInt(model.getValueAt(row, 0).toString());
                txtKode.setText(model.getValueAt(row, 1).toString());
                txtNama.setText(model.getValueAt(row, 2).toString());
                cbKategori.setSelectedItem(model.getValueAt(row, 3).toString());
                txtStok.setText(model.getValueAt(row, 4).toString());
                txtHarga.setText(model.getValueAt(row, 5).toString());
            }
        });
    }

    void loadData() {
        model.setRowCount(0);
        List<Barang> list = controller.getAll();
        for (Barang b : list) {
            model.addRow(new Object[]{
                    b.getId(),
                    b.getKodeBarang(),
                    b.getNamaBarang(),
                    b.getKategori(),
                    b.getStok(),
                    b.getHarga()
            });
        }
    }

    void clearForm() {
        txtKode.setText("");
        txtNama.setText("");
        txtStok.setText("");
        txtHarga.setText("");
        cbKategori.setSelectedIndex(0);
        selectedId = 0;
        table.clearSelection();
        txtKode.requestFocus();
    }
}
