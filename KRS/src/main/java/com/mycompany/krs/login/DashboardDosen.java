package com.mycompany.krs.login;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardDosen extends JFrame {
    private String nidn;
    private String nama;
    
    private final Color BG_BIRU_MUDA = new Color(239, 246, 255);
    private final Color HEADER_BIRU_TUA = new Color(58, 139, 176);
    private final Color TOMBOL_BIRU = new Color(58, 139, 176);
    private final Color PUTIH = Color.WHITE;
    
    private JLabel lblTotalMahasiswa, lblTotalMataKuliah, lblTotalPertemuan;
    private JLabel lblTotalKRSDisetujui, lblTotalKRSPending;
    private JTable mahasiswaTable, jadwalTable, krsTable;
    private DefaultTableModel mahasiswaModel, jadwalModel, krsModel;
    
    public DashboardDosen(String nidn, String nama) {
        this.nidn = nidn;
        this.nama = nama;
        initComponents();
        setLocationRelativeTo(null);
        loadDataInfo();
        loadDataMahasiswa();
        loadDataJadwal();
        loadDataKRS();
    }
    
    private void initComponents() {
        setTitle("Dashboard Dosen - KRS");
        setSize(1000, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // --- HEADER ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(HEADER_BIRU_TUA);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblNamaHeader = new JLabel("SELAMAT DATANG, DOSEN " + nama.toUpperCase());
        lblNamaHeader.setFont(new Font("Arial", Font.BOLD, 18));
        lblNamaHeader.setForeground(PUTIH);
        lblNamaHeader.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblNidnHeader = new JLabel("NIDN: " + nidn);
        lblNidnHeader.setFont(new Font("Arial", Font.PLAIN, 14));
        lblNidnHeader.setForeground(PUTIH);
        lblNidnHeader.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        headerPanel.add(lblNamaHeader);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(lblNidnHeader);
        
        // --- MAIN PANEL ---
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(BG_BIRU_MUDA);
        
        // STATS CARDS
        JPanel statsPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        statsPanel.setOpaque(false);
        statsPanel.add(createStatusBox("MAHASISWA", lblTotalMahasiswa = new JLabel("0")));
        statsPanel.add(createStatusBox("MATA KULIAH", lblTotalMataKuliah = new JLabel("0")));
        statsPanel.add(createStatusBox("PERTEMUAN", lblTotalPertemuan = new JLabel("0")));
        statsPanel.add(createStatusBox("DISETUJUI", lblTotalKRSDisetujui = new JLabel("0")));
        statsPanel.add(createStatusBox("PENDING", lblTotalKRSPending = new JLabel("0")));
        
        // --- TABLES SECTION ---
        
        // 1. MAHASISWA BIMBINGAN
        JPanel mhsPanel = createCardPanel("MAHASISWA BIMBINGAN", HEADER_BIRU_TUA);
        mahasiswaModel = new DefaultTableModel(new String[]{"NIM", "Nama Mahasiswa", "Semester", "Jurusan"}, 0);
        mahasiswaTable = new JTable(mahasiswaModel);
        mahasiswaTable.setRowHeight(25);
        JScrollPane mhsScroll = new JScrollPane(mahasiswaTable);
        mhsScroll.setPreferredSize(new Dimension(900, 150));
        mhsScroll.getViewport().setBackground(PUTIH);
        mhsPanel.add(mhsScroll, BorderLayout.CENTER);
        
        // 2. JADWAL MENGAJAR
        JPanel jadwalPanel = createCardPanel("JADWAL MENGAJAR", HEADER_BIRU_TUA);
        jadwalModel = new DefaultTableModel(new String[]{"Hari", "Jam", "Mata Kuliah", "Kelas", "Ruang"}, 0);
        jadwalTable = new JTable(jadwalModel);
        jadwalTable.setRowHeight(25);
        JScrollPane jadwalScroll = new JScrollPane(jadwalTable);
        jadwalScroll.setPreferredSize(new Dimension(900, 150));
        jadwalScroll.getViewport().setBackground(PUTIH);
        jadwalPanel.add(jadwalScroll, BorderLayout.CENTER);
        
        // 3. PERSETUJUAN KRS
        JPanel krsPanel = createCardPanel("PERSETUJUAN KRS MAHASISWA", HEADER_BIRU_TUA);
        krsModel = new DefaultTableModel(new String[]{"NIM", "Nama", "Kode MK", "Mata Kuliah", "SKS", "Status"}, 0);
        krsTable = new JTable(krsModel);
        krsTable.setRowHeight(25);
        JScrollPane krsScroll = new JScrollPane(krsTable);
        krsScroll.setPreferredSize(new Dimension(900, 180));
        krsScroll.getViewport().setBackground(PUTIH);
        
        JPanel krsButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        krsButtons.setBackground(PUTIH);
        JButton btnSetujui = createStyledButton("SETUJUI KRS");
        JButton btnTolak = createStyledButton("TOLAK KRS");
        btnSetujui.addActionListener(e -> setujuiKRS());
        btnTolak.addActionListener(e -> tolakKRS());
        krsButtons.add(btnSetujui);
        krsButtons.add(btnTolak);
        
        krsPanel.add(krsScroll, BorderLayout.CENTER);
        krsPanel.add(krsButtons, BorderLayout.SOUTH);
        
        // --- LOGOUT ---
        JPanel logoutPanel = new JPanel();
        logoutPanel.setOpaque(false);
        // Teks diubah menjadi "LOGOUT" saja
        JButton btnLogout = createStyledButton("LOGOUT");
        btnLogout.setPreferredSize(new Dimension(150, 40));
        btnLogout.addActionListener(e -> dispose());
        logoutPanel.add(btnLogout);
        
        // ADD TO MAIN
        mainPanel.add(statsPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(mhsPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(jadwalPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(krsPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(logoutPanel);
        
        JScrollPane mainScroll = new JScrollPane(mainPanel);
        mainScroll.setBorder(null);
        mainScroll.getVerticalScrollBar().setUnitIncrement(16);
        
        add(headerPanel, BorderLayout.NORTH);
        add(mainScroll, BorderLayout.CENTER);
    }
    
    // --- STYLING METHODS ---
    private JPanel createCardPanel(String title, Color color) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(PUTIH);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        JLabel l = new JLabel(title, SwingConstants.CENTER); 
        l.setFont(new Font("Arial", Font.BOLD, 14));
        l.setForeground(color);
        l.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        p.add(l, BorderLayout.NORTH);
        return p;
    }
    
    private JPanel createStatusBox(String title, JLabel valueLabel) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(TOMBOL_BIRU);
        p.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));
        JLabel t = new JLabel(title);
        t.setFont(new Font("Arial", Font.BOLD, 10));
        t.setForeground(PUTIH);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 22));
        valueLabel.setForeground(PUTIH);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        p.add(t); p.add(Box.createVerticalStrut(5)); p.add(valueLabel);
        return p;
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(TOMBOL_BIRU);
        btn.setForeground(PUTIH);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        return btn;
    }
    
    // --- LOAD DATA ---
    private void loadDataInfo() {
        lblTotalMahasiswa.setText("45");
        lblTotalMataKuliah.setText("6");
        lblTotalPertemuan.setText("96");
    }
    
    private void loadDataMahasiswa() {
        mahasiswaModel.addRow(new Object[]{"20240001", "Budi Santoso", "Semester 4", "Teknik Informatika"});
        mahasiswaModel.addRow(new Object[]{"20240002", "Siti Aminah", "Semester 4", "Teknik Informatika"});
        mahasiswaModel.addRow(new Object[]{"20240003", "Andi Wijaya", "Semester 2", "Sistem Informasi"});
        mahasiswaModel.addRow(new Object[]{"20240004", "Dewi Lestari", "Semester 6", "Teknik Informatika"});
        mahasiswaModel.addRow(new Object[]{"20240005", "Rizki Pratama", "Semester 4", "Sistem Informasi"});
        mahasiswaModel.addRow(new Object[]{"20240006", "Eka Saputra", "Semester 2", "Teknik Informatika"});
        mahasiswaModel.addRow(new Object[]{"20240007", "Sarah Meilani", "Semester 6", "Teknik Informatika"});
        mahasiswaModel.addRow(new Object[]{"20240008", "Fajar Ramadhan", "Semester 2", "Sistem Informasi"});
    }
    
    private void loadDataJadwal() {
        jadwalModel.addRow(new Object[]{"Senin", "08:00 - 10:30", "Pemrograman Dasar", "IF-A", "LAB-1"});
        jadwalModel.addRow(new Object[]{"Selasa", "10:00 - 12:30", "Basis Data", "IF-B", "R-202"});
        jadwalModel.addRow(new Object[]{"Rabu", "13:00 - 15:30", "Web Dasar", "SI-A", "R-301"});
        jadwalModel.addRow(new Object[]{"Kamis", "08:00 - 10:30", "PBO", "IF-A", "LAB-2"});
        jadwalModel.addRow(new Object[]{"Jumat", "09:00 - 11:30", "Jaringan Komputer", "IF-C", "R-104"});
        jadwalModel.addRow(new Object[]{"Sabtu", "08:00 - 10:00", "Kecerdasan Buatan", "IF-A", "R-401"});
    }
    
    private void loadDataKRS() {
        krsModel.addRow(new Object[]{"20240001", "Budi Santoso", "IF-101", "Dasar Progres", 3, "Pending"});
        krsModel.addRow(new Object[]{"20240002", "Siti Aminah", "IF-103", "Web Dasar", 2, "Pending"});
        krsModel.addRow(new Object[]{"20240003", "Andi Wijaya", "IF-101", "Dasar Progres", 3, "Pending"});
        krsModel.addRow(new Object[]{"20240004", "Dewi Lestari", "IF-202", "Jaringan", 3, "Disetujui"});
        krsModel.addRow(new Object[]{"20240005", "Rizki Pratama", "IF-103", "Web Dasar", 2, "Disetujui"});
        krsModel.addRow(new Object[]{"20240006", "Eka Saputra", "IF-101", "Dasar Progres", 3, "Pending"});
        krsModel.addRow(new Object[]{"20240007", "Sarah Meilani", "IF-204", "Sistem Operasi", 3, "Pending"});
        updateKrsCounts();
    }
    
    private void updateKrsCounts() {
        int setuju = 0, pending = 0;
        for (int i = 0; i < krsModel.getRowCount(); i++) {
            if (krsModel.getValueAt(i, 5).equals("Disetujui")) setuju++;
            else pending++;
        }
        lblTotalKRSDisetujui.setText(String.valueOf(setuju));
        lblTotalKRSPending.setText(String.valueOf(pending));
    }
    
    private void setujuiKRS() {
        int row = krsTable.getSelectedRow();
        if (row != -1) {
            krsModel.setValueAt("Disetujui", row, 5);
            updateKrsCounts();
            JOptionPane.showMessageDialog(this, "KRS Berhasil Disetujui!");
        } else {
            JOptionPane.showMessageDialog(this, "Pilih baris mahasiswa dulu!");
        }
    }
    
    private void tolakKRS() {
        int row = krsTable.getSelectedRow();
        if (row != -1) {
            krsModel.removeRow(row);
            updateKrsCounts();
            JOptionPane.showMessageDialog(this, "KRS Telah Ditolak/Dihapus.");
        } else {
            JOptionPane.showMessageDialog(this, "Pilih baris mahasiswa dulu!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DashboardDosen("19880102202201", "Dr. Ahmad Wijaya, M. Kom").setVisible(true);
        });
    }
}