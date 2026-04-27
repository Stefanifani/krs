package com.mycompany.krs.login;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardMhs extends JFrame {
    private String nim;
    private String nama;
    
    private final Color BG_BIRU_MUDA = new Color(239, 246, 255);
    private final Color HEADER_BIRU_TUA = new Color(58, 139, 176);
    private final Color TOMBOL_BIRU = new Color(58, 139, 176);
    private final Color PUTIH = Color.WHITE;
    
    private JLabel lblSemester, lblIPK, lblDosenPembimbing;
    private JLabel lblTotalKRS, lblDisetujui, lblDipending;
    private JTable krsTable, jadwalTable;
    private DefaultTableModel krsModel, jadwalModel;
    
    public DashboardMhs(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        initComponents();
        setLocationRelativeTo(null);
        loadDataAkademik();
        loadDataKRS();
        loadDataJadwal();
    }
    
    private void initComponents() {
        setTitle("Dashboard Mahasiswa - KRS");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // --- HEADER ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(HEADER_BIRU_TUA);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblNama = new JLabel("SELAMAT DATANG, " + nama.toUpperCase());
        lblNama.setFont(new Font("Arial", Font.BOLD, 18));
        lblNama.setForeground(PUTIH);
        lblNama.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblNim = new JLabel("NIM: " + nim);
        lblNim.setFont(new Font("Arial", Font.PLAIN, 14));
        lblNim.setForeground(PUTIH);
        lblNim.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        headerPanel.add(lblNama);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(lblNim);
        
        // --- MAIN PANEL ---
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(BG_BIRU_MUDA);
        
        // --- INFORMASI AKADEMIK (DENGAN TITIK DUA SEJAJAR) ---
        JPanel infoPanel = createCardPanel("INFORMASI AKADEMIK", HEADER_BIRU_TUA);
        JPanel isiInfo = new JPanel(new GridBagLayout());
        isiInfo.setBackground(PUTIH);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Baris Semester
        gbc.gridy = 0; 
        gbc.gridx = 0; isiInfo.add(createInfoLabel("Semester"), gbc);
        gbc.gridx = 1; isiInfo.add(new JLabel(":"), gbc);
        gbc.gridx = 2; gbc.weightx = 1.0;
        lblSemester = createInfoValue("Loading...");
        isiInfo.add(lblSemester, gbc);

        // Baris IPK
        gbc.gridy = 1; gbc.weightx = 0;
        gbc.gridx = 0; isiInfo.add(createInfoLabel("IPK"), gbc);
        gbc.gridx = 1; isiInfo.add(new JLabel(":"), gbc);
        gbc.gridx = 2; gbc.weightx = 1.0;
        lblIPK = createInfoValue("Loading...");
        isiInfo.add(lblIPK, gbc);

        // Baris Dosen
        gbc.gridy = 2; gbc.weightx = 0;
        gbc.gridx = 0; isiInfo.add(createInfoLabel("Dosen Pembimbing"), gbc);
        gbc.gridx = 1; isiInfo.add(new JLabel(":"), gbc);
        gbc.gridx = 2; gbc.weightx = 1.0;
        lblDosenPembimbing = createInfoValue("Loading...");
        isiInfo.add(lblDosenPembimbing, gbc);
        
        infoPanel.add(isiInfo, BorderLayout.CENTER);
        
        // --- STATUS BOXES ---
        JPanel statusPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        statusPanel.setOpaque(false);
        
        JPanel totalPanel = createInfoBox("TOTAL KRS", TOMBOL_BIRU);
        lblTotalKRS = createInfoBoxValue("0");
        totalPanel.add(lblTotalKRS);
        
        JPanel disetujuiPanel = createInfoBox("DISETUJUI", TOMBOL_BIRU);
        lblDisetujui = createInfoBoxValue("0");
        disetujuiPanel.add(lblDisetujui);
        
        JPanel pendingPanel = createInfoBox("DIPENDING", TOMBOL_BIRU);
        lblDipending = createInfoBoxValue("0");
        pendingPanel.add(lblDipending);
        
        statusPanel.add(totalPanel);
        statusPanel.add(disetujuiPanel);
        statusPanel.add(pendingPanel);
        
        JPanel infoContainer = new JPanel(new BorderLayout());
        infoContainer.setBackground(PUTIH);
        infoContainer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        infoContainer.add(infoPanel, BorderLayout.CENTER);
        infoContainer.add(statusPanel, BorderLayout.SOUTH);
        
        // --- TABLE KRS ---
        JPanel krsPanel = createCardPanel("DATA KRS TERBARU", HEADER_BIRU_TUA);
        krsModel = new DefaultTableModel(new String[]{"Kode MK", "Mata Kuliah", "SKS", "Status"}, 0);
        krsTable = new JTable(krsModel);
        krsTable.setRowHeight(25);
        
        JScrollPane krsScroll = new JScrollPane(krsTable);
        krsScroll.setPreferredSize(new Dimension(850, 100)); // Pas ukuran tabel
        krsScroll.getViewport().setBackground(PUTIH); 
        
        krsPanel.add(krsScroll, BorderLayout.CENTER);
        
        JButton btnTambahKRS = new JButton("Tambah KRS");
        btnTambahKRS.setBackground(TOMBOL_BIRU);
        btnTambahKRS.setForeground(PUTIH);
        btnTambahKRS.setFocusPainted(false);
        btnTambahKRS.addActionListener(e -> tambahKRS());
        krsPanel.add(btnTambahKRS, BorderLayout.SOUTH);
        
        // --- TABLE JADWAL ---
        JPanel jadwalPanel = createCardPanel("JADWAL KULIAH", HEADER_BIRU_TUA);
        jadwalModel = new DefaultTableModel(new String[]{"Hari", "Jam", "Mata Kuliah", "Ruang", "Dosen"}, 0);
        jadwalTable = new JTable(jadwalModel);
        jadwalTable.setRowHeight(25);
        
        JScrollPane jadwalScroll = new JScrollPane(jadwalTable);
        jadwalScroll.setPreferredSize(new Dimension(850, 100)); // Pas ukuran tabel
        jadwalScroll.getViewport().setBackground(PUTIH);
        
        jadwalPanel.add(jadwalScroll, BorderLayout.CENTER);
        
        // --- LOGOUT ---
        JPanel logoutPanel = new JPanel();
        logoutPanel.setBackground(BG_BIRU_MUDA);
        JButton btnLogout = new JButton("LOGOUT");
        btnLogout.setBackground(TOMBOL_BIRU);
        btnLogout.setForeground(PUTIH);
        btnLogout.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogout.setPreferredSize(new Dimension(150, 40));
        btnLogout.addActionListener(e -> dispose());
        logoutPanel.add(btnLogout);
        
        mainPanel.add(infoContainer);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(krsPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(jadwalPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(logoutPanel);
        
        JScrollPane mainScroll = new JScrollPane(mainPanel);
        mainScroll.setBorder(null);
        
        add(headerPanel, BorderLayout.NORTH);
        add(mainScroll, BorderLayout.CENTER);
    }
    
    private void tambahKRS() {
        String[] pilihanMatkul = {
            "IF-201 | Pemrograman Berorientasi Objek (3 SKS)",
            "IF-202 | Jaringan Komputer (3 SKS)",
            "IF-203 | Basis Data Lanjut (2 SKS)"
        };

        String selected = (String) JOptionPane.showInputDialog(this, "Pilih Mata Kuliah:", 
                "Tambah KRS", JOptionPane.QUESTION_MESSAGE, null, pilihanMatkul, pilihanMatkul[0]);

        if (selected != null) {
            String[] parts = selected.split(" \\| ");
            String kode = parts[0];
            String sisanya = parts[1];
            String namaMK = sisanya.substring(0, sisanya.indexOf(" ("));
            String sksStr = sisanya.substring(sisanya.indexOf("(") + 1, sisanya.indexOf(" SKS"));
            
            krsModel.addRow(new Object[]{kode, namaMK, sksStr, "Pending"});
            lblTotalKRS.setText(String.valueOf(Integer.parseInt(lblTotalKRS.getText()) + 1));
            lblDipending.setText(String.valueOf(Integer.parseInt(lblDipending.getText()) + 1));
        }
    }
    
    private JPanel createCardPanel(String title, Color color) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PUTIH);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitle.setForeground(color);
        lblTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panel.add(lblTitle, BorderLayout.NORTH);
        return panel;
    }
    
    private JLabel createInfoLabel(String text) {
        return new JLabel(text) {{ setFont(new Font("Arial", Font.BOLD, 13)); }};
    }
    
    private JLabel createInfoValue(String text) {
        return new JLabel(text) {{ setFont(new Font("Arial", Font.PLAIN, 13)); }};
    }
    
    private JPanel createInfoBox(String title, Color color) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(color);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Arial", Font.BOLD, 12));
        lbl.setForeground(PUTIH);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lbl);
        panel.add(Box.createVerticalStrut(5));
        return panel;
    }
    
    private JLabel createInfoBoxValue(String value) {
        JLabel label = new JLabel(value);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setForeground(PUTIH);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }
    
    private void loadDataAkademik() {
        lblSemester.setText("Ganjil 2024/2025");
        lblIPK.setText("3.75 (A)");
        lblDosenPembimbing.setText("Dr. Ahmad Wijaya, M.Kom.");
        lblTotalKRS.setText("2"); lblDisetujui.setText("2"); lblDipending.setText("0");
    }
    
    private void loadDataKRS() {
        krsModel.addRow(new Object[]{"IF-101", "Pemrograman Dasar", 3, "Disetujui"});
        krsModel.addRow(new Object[]{"IF-102", "Basis Data", 3, "Disetujui"});
    }
    
    private void loadDataJadwal() {
        jadwalModel.addRow(new Object[]{"Senin", "08:00 - 10:30", "Pemrograman Dasar", "A-101", "Dr. Budi"});
        jadwalModel.addRow(new Object[]{"Selasa", "10:00 - 12:30", "Basis Data", "B-202", "Dr. Siti"});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardMhs("123456", "Andi").setVisible(true));
    }
}