package com.mycompany.booking_lapangan1.view;

import com.mycompany.booking_lapangan1.model.Lapangan;
import com.mycompany.booking_lapangan1.controller.LapanganController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class LapanganView extends JFrame {
    private final LapanganController controller = new LapanganController();
    JTextField txtNama = new JTextField();
    JTextField txtJenis = new JTextField();
    JTextField txtJamMulai = new JTextField();
    JTextField txtJamSelesai = new JTextField();
    JTable table = new JTable();
    DefaultTableModel model;
    
    private Long selectedId = null;

    // DEFINISI WARNA
    private final Color COLOR_PRIMARY = new Color(41, 128, 185);
    private final Color COLOR_SUCCESS = new Color(39, 174, 96);
    private final Color COLOR_WARNING = new Color(243, 156, 18);
    private final Color COLOR_DANGER = new Color(231, 76, 60);
    private final Color COLOR_BACKGROUND = new Color(236, 240, 241);
    private final Color COLOR_FORM = new Color(255, 255, 255);
    private final Color COLOR_TABLE_HEADER = new Color(52, 73, 94);
    private final Color COLOR_TABLE_ROW1 = new Color(255, 255, 255);
    private final Color COLOR_TABLE_ROW2 = new Color(245, 247, 250);

    public LapanganView() {
        try {
            setTitle("Booking Lapangan - CRUD");
            setSize(800, 550);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLayout(new BorderLayout(10, 10));
            
            getContentPane().setBackground(COLOR_BACKGROUND);

            // ========== FORM INPUT ==========
            JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
            formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15),
                BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(COLOR_PRIMARY, 2),
                    "Form Input Data Lapangan",
                    0, 0, new Font("Arial", Font.BOLD, 14), COLOR_PRIMARY
                )
            ));
            formPanel.setBackground(COLOR_FORM);

            // Style Labels
            JLabel lblNama = new JLabel("Nama Lapangan:");
            JLabel lblJenis = new JLabel("Jenis Lapangan:");
            JLabel lblJamMulai = new JLabel("Jam Mulai (HH.MM):");
            JLabel lblJamSelesai = new JLabel("Jam Selesai (HH.MM):");
            
            Font labelFont = new Font("Arial", Font.BOLD, 12);
            lblNama.setFont(labelFont);
            lblJenis.setFont(labelFont);
            lblJamMulai.setFont(labelFont);
            lblJamSelesai.setFont(labelFont);
            
            lblNama.setForeground(COLOR_TABLE_HEADER);
            lblJenis.setForeground(COLOR_TABLE_HEADER);
            lblJamMulai.setForeground(COLOR_TABLE_HEADER);
            lblJamSelesai.setForeground(COLOR_TABLE_HEADER);

            // Style Text Fields
            Font textFont = new Font("Arial", Font.PLAIN, 12);
            txtNama.setFont(textFont);
            txtJenis.setFont(textFont);
            txtJamMulai.setFont(textFont);
            txtJamSelesai.setFont(textFont);
            
            txtNama.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ));
            txtJenis.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ));
            txtJamMulai.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ));
            txtJamSelesai.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ));

            // Placeholder untuk format jam
            txtJamMulai.setToolTipText("Contoh: 14.00");
            txtJamSelesai.setToolTipText("Contoh: 17.00");

            formPanel.add(lblNama);
            formPanel.add(txtNama);
            formPanel.add(lblJenis);
            formPanel.add(txtJenis);
            formPanel.add(lblJamMulai);
            formPanel.add(txtJamMulai);
            formPanel.add(lblJamSelesai);
            formPanel.add(txtJamSelesai);

            // ========== TOMBOL ==========
            JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
            buttonPanel.setBackground(COLOR_FORM);
            
            JButton btnSave = createStyledButton("Simpan", COLOR_SUCCESS);
            JButton btnUpdate = createStyledButton("Update", COLOR_WARNING);
            JButton btnDelete = createStyledButton("Hapus", COLOR_DANGER);
            
            buttonPanel.add(btnSave);
            buttonPanel.add(btnUpdate);
            buttonPanel.add(btnDelete);
            
            formPanel.add(new JLabel(""));
            formPanel.add(buttonPanel);

            add(formPanel, BorderLayout.NORTH);

            // ========== TABLE ==========
            model = new DefaultTableModel(new Object[]{"ID", "Nama", "Jenis Lapangan", "Jam Booking"}, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            table.setModel(model);
            table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            table.setRowHeight(30);
            table.setFont(new Font("Arial", Font.PLAIN, 12));
            table.setSelectionBackground(COLOR_PRIMARY);
            table.setSelectionForeground(Color.WHITE);
            table.setGridColor(new Color(200, 200, 200));
            
            // Header Table
            table.getTableHeader().setBackground(COLOR_TABLE_HEADER);
            table.getTableHeader().setForeground(Color.WHITE);
            table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
            table.getTableHeader().setPreferredSize(new Dimension(0, 35));
            
            // Warna Baris Bergantian
            table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    if (!isSelected) {
                        c.setBackground(row % 2 == 0 ? COLOR_TABLE_ROW1 : COLOR_TABLE_ROW2);
                    }
                    return c;
                }
            });

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 15, 15, 15),
                BorderFactory.createLineBorder(COLOR_PRIMARY, 1)
            ));
            add(scrollPane, BorderLayout.CENTER);

            loadData();

            // ========== EVENT LISTENERS ==========
            
            // Klik row tabel untuk edit
            table.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                    int row = table.getSelectedRow();
                    selectedId = Long.parseLong(model.getValueAt(row, 0).toString());
                    txtNama.setText(model.getValueAt(row, 1).toString());
                    txtJenis.setText(model.getValueAt(row, 2).toString());
                    
                    // Parse jam booking (format: "14.00 - 17.00")
                    String jamBooking = model.getValueAt(row, 3).toString();
                    String[] jamSplit = jamBooking.split(" - ");
                    if (jamSplit.length == 2) {
                        txtJamMulai.setText(jamSplit[0].trim());
                        txtJamSelesai.setText(jamSplit[1].trim());
                    }
                }
            });

            // BUTTON: SIMPAN
            btnSave.addActionListener(e -> {
                try {
                    if (txtNama.getText().trim().isEmpty()) {
                        showErrorDialog("Nama tidak boleh kosong!");
                        return;
                    }
                    
                    if (!isValidTimeFormat(txtJamMulai.getText()) || !isValidTimeFormat(txtJamSelesai.getText())) {
                        showErrorDialog("Format jam salah! Gunakan format HH.MM (contoh: 14.00)");
                        return;
                    }
                    
                    String jamBooking = txtJamMulai.getText().trim() + " - " + txtJamSelesai.getText().trim();
                    
                    controller.saveLapangan(
                        txtNama.getText().trim(),
                        txtJenis.getText().trim(),
                        jamBooking
                    );
                    
                    showSuccessDialog("Data berhasil disimpan!");
                    clearForm();
                    loadData();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    showErrorDialog("Error: " + ex.getMessage());
                }
            });

            // BUTTON: UPDATE
            btnUpdate.addActionListener(e -> {
                try {
                    if (selectedId == null) {
                        showWarningDialog("Pilih data yang ingin diupdate!");
                        return;
                    }
                    
                    if (txtNama.getText().trim().isEmpty()) {
                        showErrorDialog("Nama tidak boleh kosong!");
                        return;
                    }
                    
                    if (!isValidTimeFormat(txtJamMulai.getText()) || !isValidTimeFormat(txtJamSelesai.getText())) {
                        showErrorDialog("Format jam salah! Gunakan format HH.MM (contoh: 14.00)");
                        return;
                    }
                    
                    String jamBooking = txtJamMulai.getText().trim() + " - " + txtJamSelesai.getText().trim();
                    
                    Lapangan l = new Lapangan();
                    l.setId(selectedId);
                    l.setNama(txtNama.getText().trim());
                    l.setJenis(txtJenis.getText().trim());
                    l.setJamBooking(jamBooking);
                    
                    controller.updateLapangan(l);
                    
                    showSuccessDialog("Data berhasil diupdate!");
                    clearForm();
                    loadData();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    showErrorDialog("Error: " + ex.getMessage());
                }
            });

            // BUTTON: HAPUS
            btnDelete.addActionListener(e -> {
                try {
                    int row = table.getSelectedRow();
                    if (row < 0) {
                        showWarningDialog("Pilih data yang ingin dihapus!");
                        return;
                    }
                    
                    int confirm = JOptionPane.showConfirmDialog(
                        this, 
                        "Yakin ingin menghapus data ini?", 
                        "Konfirmasi Hapus", 
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                    );
                    
                    if (confirm == JOptionPane.YES_OPTION) {
                        Long id = Long.parseLong(model.getValueAt(row, 0).toString());
                        controller.deleteLapangan(id);
                        showSuccessDialog("Data berhasil dihapus!");
                        clearForm();
                        loadData();
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    showErrorDialog("Error: " + ex.getMessage());
                }
            });

            setLocationRelativeTo(null);
            setVisible(true);
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "ERROR di Constructor LapanganView: " + e.getMessage());
        }
    }

    // ========== HELPER METHODS ==========
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(100, 35));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor);
            }
        });
        
        return btn;
    }
    
    private boolean isValidTimeFormat(String time) {
        // Validasi format HH.MM (contoh: 14.00, 08.30)
        String regex = "^([0-1]?[0-9]|2[0-3])\\.[0-5][0-9]$";
        return time.trim().matches(regex);
    }

    private void loadData() {
        try {
            model.setRowCount(0);
            List<Lapangan> list = controller.getAll();
            
            for (Lapangan l : list) {
                model.addRow(new Object[]{
                    l.getId(),
                    l.getNama(),
                    l.getJenis(),
                    l.getJamBooking()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            showErrorDialog("ERROR loadData(): " + e.getMessage());
        }
    }
    
    private void clearForm() {
        txtNama.setText("");
        txtJenis.setText("");
        txtJamMulai.setText("");
        txtJamSelesai.setText("");
        selectedId = null;
        table.clearSelection();
    }
    
    private void showSuccessDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Sukses", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    private void showWarningDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }
}