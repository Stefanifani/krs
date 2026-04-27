package com.mycompany.krs.login;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardAdmin extends JFrame {
    private String username;
    private String nama;
    
    private final Color BG_BIRU_MUDA = new Color(239, 246, 255);
    private final Color HEADER_BIRU_TUA = new Color(58, 139, 176);
    private final Color TOMBOL_BIRU = new Color(58, 139, 176);
    private final Color PUTIH = Color.WHITE;
    
    // Components
    private JLabel lblTotalMahasiswa, lblTotalDosen, lblTotalMataKuliah;
    private JTable mahasiswaTable, dosenTable, mataKuliahTable;
    private DefaultTableModel mahasiswaModel, dosenModel, mataKuliahModel;
    
    public DashboardAdmin(String username, String nama) {
        this.username = username;
        this.nama = nama;
        initComponents();
        setLocationRelativeTo(null);
        loadDataInfo();
        loadDataMahasiswa();
        loadDataDosen();
        loadDataMataKuliah();
    }

    DashboardAdmin() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    private void initComponents() {
        setTitle("Dashboard Admin - KRS");
        setSize(1050, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // --- HEADER PANEL ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(HEADER_BIRU_TUA);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblNama = new JLabel("SELAMAT DATANG, ADMIN " + nama.toUpperCase());
        lblNama.setFont(new Font("Arial", Font.BOLD, 18));
        lblNama.setForeground(PUTIH);
        lblNama.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblUsername = new JLabel("Username: " + username);
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        lblUsername.setForeground(PUTIH);
        lblUsername.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        headerPanel.add(lblNama);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(lblUsername);
        
        // --- MAIN PANEL ---
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(BG_BIRU_MUDA);
        
        // --- INFORMASI SISTEM (KOTAK TENGAH) ---
        JPanel infoPanel = createCardPanel("INFORMASI SISTEM", HEADER_BIRU_TUA);
        infoPanel.setLayout(new BorderLayout());

        // Wrapper agar kotak-kotak biru berada di tengah
        JPanel boxesWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 15));
        boxesWrapper.setBackground(PUTIH);
        
        JPanel totalMhsPanel = createInfoBox("TOTAL MAHASISWA", TOMBOL_BIRU);
        lblTotalMahasiswa = createInfoBoxValue("0");
        totalMhsPanel.add(lblTotalMahasiswa);
        
        JPanel totalDosenPanel = createInfoBox("TOTAL DOSEN", TOMBOL_BIRU);
        lblTotalDosen = createInfoBoxValue("0");
        totalDosenPanel.add(lblTotalDosen);
        
        JPanel totalMKPanel = createInfoBox("TOTAL MATA KULIAH", TOMBOL_BIRU);
        lblTotalMataKuliah = createInfoBoxValue("0");
        totalMKPanel.add(lblTotalMataKuliah);
        
        boxesWrapper.add(totalMhsPanel);
        boxesWrapper.add(totalDosenPanel);
        boxesWrapper.add(totalMKPanel);
        
        infoPanel.add(boxesWrapper, BorderLayout.CENTER);
        
        // --- DATA MAHASISWA ---
        JPanel mahasiswaPanel = createCardPanel("DATA MAHASISWA", HEADER_BIRU_TUA);
        String[] mahasiswaColumns = {"NIM", "Nama Mahasiswa", "Semester", "Jurusan", "Email"};
        mahasiswaModel = new DefaultTableModel(mahasiswaColumns, 0);
        mahasiswaTable = new JTable(mahasiswaModel);
        mahasiswaTable.setRowHeight(25);
        JScrollPane mahasiswaScroll = new JScrollPane(mahasiswaTable);
        mahasiswaScroll.setPreferredSize(new Dimension(950, 150));
        
        JPanel mahasiswaButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        mahasiswaButtonPanel.setBackground(PUTIH);
        
        JButton btnTambahMhs = createStyledButton("Tambah Mahasiswa");
        btnTambahMhs.addActionListener(e -> tambahMahasiswa());
        JButton btnEditMhs = createStyledButton("Edit Mahasiswa");
        btnEditMhs.addActionListener(e -> editMahasiswa());
        JButton btnHapusMhs = createStyledButton("Hapus Mahasiswa");
        btnHapusMhs.addActionListener(e -> hapusMahasiswa());
        
        mahasiswaButtonPanel.add(btnTambahMhs);
        mahasiswaButtonPanel.add(btnEditMhs);
        mahasiswaButtonPanel.add(btnHapusMhs);
        
        mahasiswaPanel.add(mahasiswaScroll, BorderLayout.CENTER);
        mahasiswaPanel.add(mahasiswaButtonPanel, BorderLayout.SOUTH);
        
        // --- DATA DOSEN ---
        JPanel dosenPanel = createCardPanel("DATA DOSEN", HEADER_BIRU_TUA);
        String[] dosenColumns = {"NIDN", "Nama Dosen", "Jurusan", "Email"};
        dosenModel = new DefaultTableModel(dosenColumns, 0);
        dosenTable = new JTable(dosenModel);
        dosenTable.setRowHeight(25);
        JScrollPane dosenScroll = new JScrollPane(dosenTable);
        dosenScroll.setPreferredSize(new Dimension(950, 150));
        
        JPanel dosenButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        dosenButtonPanel.setBackground(PUTIH);
        
        JButton btnTambahDosen = createStyledButton("Tambah Dosen");
        btnTambahDosen.addActionListener(e -> tambahDosen());
        JButton btnEditDosen = createStyledButton("Edit Dosen");
        btnEditDosen.addActionListener(e -> editDosen());
        JButton btnHapusDosen = createStyledButton("Hapus Dosen");
        btnHapusDosen.addActionListener(e -> hapusDosen());
        
        dosenButtonPanel.add(btnTambahDosen);
        dosenButtonPanel.add(btnEditDosen);
        dosenButtonPanel.add(btnHapusDosen);
        
        dosenPanel.add(dosenScroll, BorderLayout.CENTER);
        dosenPanel.add(dosenButtonPanel, BorderLayout.SOUTH);
        
        // --- DATA MATA KULIAH ---
        JPanel mkPanel = createCardPanel("DATA MATA KULIAH", HEADER_BIRU_TUA);
        String[] mkColumns = {"Kode MK", "Mata Kuliah", "SKS", "Semester", "Dosen Pengajar"};
        mataKuliahModel = new DefaultTableModel(mkColumns, 0);
        mataKuliahTable = new JTable(mataKuliahModel);
        mataKuliahTable.setRowHeight(25);
        JScrollPane mkScroll = new JScrollPane(mataKuliahTable);
        mkScroll.setPreferredSize(new Dimension(950, 150));
        
        JPanel mkButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        mkButtonPanel.setBackground(PUTIH);
        
        JButton btnTambahMK = createStyledButton("Tambah Mata Kuliah");
        btnTambahMK.addActionListener(e -> tambahMataKuliah());
        JButton btnEditMK = createStyledButton("Edit Mata Kuliah");
        btnEditMK.addActionListener(e -> editMataKuliah());
        JButton btnHapusMK = createStyledButton("Hapus Mata Kuliah");
        btnHapusMK.addActionListener(e -> hapusMataKuliah());
        
        mkButtonPanel.add(btnTambahMK);
        mkButtonPanel.add(btnEditMK);
        mkButtonPanel.add(btnHapusMK);
        
        mkPanel.add(mkScroll, BorderLayout.CENTER);
        mkPanel.add(mkButtonPanel, BorderLayout.SOUTH);
        
        // --- LOGOUT ---
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        logoutPanel.setBackground(BG_BIRU_MUDA);
        JButton btnLogout = new JButton("LOGOUT");
        btnLogout.setBackground(TOMBOL_BIRU);
        btnLogout.setForeground(PUTIH);
        btnLogout.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogout.setPreferredSize(new Dimension(150, 40));
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(e -> logout());
        logoutPanel.add(btnLogout);
        
        // Add all to Main Panel
        mainPanel.add(infoPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(mahasiswaPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(dosenPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(mkPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(logoutPanel);
        
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    // --- HELPER METHODS UNTUK UI ---
    
    private JPanel createCardPanel(String title, Color color) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PUTIH);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // JUDUL DI TENGAH
        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setForeground(color);
        lblTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        panel.add(lblTitle, BorderLayout.NORTH);
        return panel;
    }
    
    private JPanel createInfoBox(String title, Color color) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(color);
        panel.setPreferredSize(new Dimension(220, 100));
        panel.setMaximumSize(new Dimension(220, 100));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 12));
        lblTitle.setForeground(PUTIH);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(lblTitle);
        panel.add(Box.createVerticalStrut(10));
        
        return panel;
    }
    
    private JLabel createInfoBoxValue(String value) {
        JLabel label = new JLabel(value);
        label.setFont(new Font("Arial", Font.BOLD, 28));
        label.setForeground(PUTIH);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(TOMBOL_BIRU);
        btn.setForeground(PUTIH);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        return btn;
    }

    // --- LOGIC DATA (Sama seperti sebelumnya) ---

    private void loadDataInfo() {
        lblTotalMahasiswa.setText("5");
        lblTotalDosen.setText("4");
        lblTotalMataKuliah.setText("6");
    }
    
    private void loadDataMahasiswa() {
        mahasiswaModel.addRow(new Object[]{"20240001", "Budi Santoso", "Semester 4", "Teknik Informatika", "budi@student.com"});
        mahasiswaModel.addRow(new Object[]{"20240002", "Siti Aminah", "Semester 4", "Teknik Informatika", "siti@student.com"});
        mahasiswaModel.addRow(new Object[]{"20240003", "Ahmad Prasetyo", "Semester 2", "Sistem Informasi", "ahmad@student.com"});
        mahasiswaModel.addRow(new Object[]{"20240004", "Dewi Lestari", "Semester 6", "Teknik Informatika", "dewi@student.com"});
        mahasiswaModel.addRow(new Object[]{"20240005", "Rizki Firmansyah", "Semester 4", "Sistem Informasi", "rizki@student.com"});
    }
    
    private void loadDataDosen() {
        dosenModel.addRow(new Object[]{"19900101", "Dr. Ahmad Wijaya", "Teknik Informatika", "ahmad@dosen.com"});
        dosenModel.addRow(new Object[]{"19900102", "Dr. Siti Aminah", "Teknik Informatika", "siti@dosen.com"});
        dosenModel.addRow(new Object[]{"19900103", "Dr. Budi Santoso", "Sistem Informasi", "budi@dosen.com"});
        dosenModel.addRow(new Object[]{"19900104", "Dr. Dewi Lestari", "Sistem Informasi", "dewi@dosen.com"});
    }
    
    private void loadDataMataKuliah() {
        mataKuliahModel.addRow(new Object[]{"IF-101", "Pemrograman Dasar", 3, "Semester 1", "Dr. Budi Santoso"});
        mataKuliahModel.addRow(new Object[]{"IF-102", "Basis Data", 3, "Semester 2", "Dr. Siti Aminah"});
        mataKuliahModel.addRow(new Object[]{"IF-103", "Web Dasar", 2, "Semester 2", "Dr. Ahmad Wijaya"});
        mataKuliahModel.addRow(new Object[]{"IF-201", "Pemrograman Berorientasi Objek", 3, "Semester 3", "Dr. Budi Santoso"});
        mataKuliahModel.addRow(new Object[]{"IF-202", "Jaringan Komputer", 3, "Semester 4", "Dr. Siti Aminah"});
        mataKuliahModel.addRow(new Object[]{"IF-203", "Basis Data Lanjut", 2, "Semester 4", "Dr. Ahmad Wijaya"});
    }

    private void tambahMahasiswa() {
        // Implementasi dialog tambah mahasiswa (sama dengan kode sebelumnya)
    }

    private void editMahasiswa() {
        // Implementasi dialog edit mahasiswa (sama dengan kode sebelumnya)
    }

    private void hapusMahasiswa() {
        // Implementasi hapus (sama dengan kode sebelumnya)
    }

    private void tambahDosen() {}
    private void editDosen() {}
    private void hapusDosen() {}
    private void tambahMataKuliah() {}
    private void editMataKuliah() {}
    private void hapusMataKuliah() {}

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin logout?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            // new Login().setVisible(true); // Pastikan kelas Login ada
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DashboardAdmin("admin123", "Diana").setVisible(true);
        });
    }
}