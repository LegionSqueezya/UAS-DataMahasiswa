/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package datamahasiswa;

import java.sql.Connection;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.text.NumberFormat;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;

public class MainFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());
    private javax.swing.table.DefaultTableModel tableModel;
    
    private static final String NAMA_PLACEHOLDER = "Masukkan Nama Anda....";
    private static final String NIM_PLACEHOLDER = "Masukkan NIM Anda....";
    private static final String ALAMAT_PLACEHOLDER = "Masukkan Alamat Anda....";
    
    
    public MainFrame() {
        initComponents();
        
        addPlaceholder(fieldNama, NAMA_PLACEHOLDER);
        addPlaceholder(fieldNim, NIM_PLACEHOLDER);
        addPlaceholder(fieldAlamat, ALAMAT_PLACEHOLDER);
        
        setupTable();
        
        tabelDataMahasiswa.setRowHeight(30);
        tabelDataMahasiswa.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        tabelDataMahasiswa.getTableHeader().setOpaque(false);
        tabelDataMahasiswa.getTableHeader().setBackground(new java.awt.Color(33, 150, 243));
        tabelDataMahasiswa.getTableHeader().setForeground(java.awt.Color.WHITE);
        tabelDataMahasiswa.setSelectionBackground(new java.awt.Color(255, 102, 102));
        tabelDataMahasiswa.setShowVerticalLines(false);
        
        clearForm();
        
        tabelDataMahasiswa.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tabelDataMahasiswa.getSelectedRow();
                
                if (selectedRow != -1) {
                    
                    String nama = tableModel.getValueAt(selectedRow, 0).toString();
                    String nim = tableModel.getValueAt(selectedRow, 1).toString();
                    String alamat = tableModel.getValueAt(selectedRow, 2).toString();
                    String jenis = tableModel.getValueAt(selectedRow, 3).toString();
                    String sks = tableModel.getValueAt(selectedRow, 4).toString();

                    fieldNama.setText(nama);
                    fieldNim.setText(nim);
                    fieldAlamat.setText(alamat);
                    comboJenis.setSelectedItem(jenis);
                    fieldSks.setText(sks);

                    fieldNama.setForeground(java.awt.Color.BLACK);
                    fieldNim.setForeground(java.awt.Color.BLACK);
                    fieldAlamat.setForeground(java.awt.Color.BLACK);
                    fieldSks.setForeground(java.awt.Color.BLACK);
                    
                    btnTambahkanData.setEnabled(false);
                    btnEditData.setEnabled(true);
                    btnHapusData.setEnabled(true);
                    btnBatal.setEnabled(true);
                }
            }
        });
        
        loadData();
    }
    
    private void loadData() {
        tableModel.setRowCount(0);
        java.sql.Connection koneksi = KoneksiDB.getKoneksi();
        if (koneksi == null) return;
        
        String query = "SELECT * FROM mahasiswa ORDER BY nim";
        
        try (java.sql.Statement stmt = koneksi.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery(query)) {
        
            while (rs.next()) {
                
                String nama = rs.getString("nama");
                String nim = rs.getString("nim");
                String alamat = rs.getString("alamat");
                String jenis = rs.getString("jenis_mahasiswa");
                int sks = rs.getInt("jumlah_sks");
                double biaya = rs.getDouble("biaya_kuliah");
                
                DecimalFormat kursIndonesia = (DecimalFormat) DecimalFormat.getCurrencyInstance(new Locale("id", "ID"));
                DecimalFormatSymbols formatRp = new DecimalFormatSymbols(new Locale("id", "ID"));
                formatRp.setCurrencySymbol("Rp. "); 
                formatRp.setMonetaryDecimalSeparator(',');
                formatRp.setGroupingSeparator('.');
                kursIndonesia.setDecimalFormatSymbols(formatRp);
                kursIndonesia.setMaximumFractionDigits(0);
                
                String biayaTerformat = kursIndonesia.format(biaya);
                
                tableModel.addRow(new Object[]{nama, nim, alamat, jenis, sks, biayaTerformat});
            }
        } catch (java.sql.SQLException ex) {
            logger.log(Level.SEVERE, "Gagal memuat data", ex);
        }   
    }
    
    private void addPlaceholder(javax.swing.JTextField textField, String placeholder) {
        final String placeholderText = placeholder;
        
        textField.setText(placeholderText);
        textField.setForeground(java.awt.Color.GRAY);
        
        textField.addFocusListener(new java.awt.event.FocusAdapter() {
            
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (textField.getText().equals(placeholderText)) {
                    textField.setText("");
                    textField.setForeground(java.awt.Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setText(placeholderText);
                    textField.setForeground(java.awt.Color.GRAY);
                }
            }
        });
    }
    
    private void setupTable() {
        // Tentukan nama-nama kolom
        String[] columnNames = {"NAMA", "NIM", "ALAMAT", "JENIS", "SKS", "BIAYA"};
        
        tableModel = new javax.swing.table.DefaultTableModel(columnNames, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    tabelDataMahasiswa.setModel(tableModel);
    }
    
    private void clearForm() {
        // 1. Kosongkan kembali text field ke status placeholder
        fieldNama.setText(NAMA_PLACEHOLDER);
        fieldNama.setForeground(java.awt.Color.GRAY);
        
        fieldNim.setText(NIM_PLACEHOLDER);
        fieldNim.setForeground(java.awt.Color.GRAY);
        
        fieldAlamat.setText(ALAMAT_PLACEHOLDER);
        fieldAlamat.setForeground(java.awt.Color.GRAY);
        
        fieldSks.setText("");
        fieldAlamat.setForeground(java.awt.Color.GRAY);
        
        comboJenis.setSelectedIndex(0);

        // 2. Hapus seleksi pada tabel
        tabelDataMahasiswa.clearSelection();

        // 3. Atur status tombol ke "Mode Tambah"
        btnTambahkanData.setEnabled(true); // Tombol Tambah AKTIF
        btnEditData.setEnabled(false);     // Tombol Edit MATI
        btnHapusData.setEnabled(false);    // Tombol Hapus MATI
        btnBatal.setEnabled(false);
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelUtama = new javax.swing.JPanel();
        judulUtama = new javax.swing.JLabel();
        namaMahasiswa = new javax.swing.JLabel();
        fieldNama = new javax.swing.JTextField();
        nimMahasiswa = new javax.swing.JLabel();
        fieldNim = new javax.swing.JTextField();
        alamatMahasiswa = new javax.swing.JLabel();
        fieldAlamat = new javax.swing.JTextField();
        jenisMahasiswa = new javax.swing.JLabel();
        comboJenis = new javax.swing.JComboBox<>();
        jumlahSks = new javax.swing.JLabel();
        fieldSks = new javax.swing.JTextField();
        btnTambahkanData = new javax.swing.JButton();
        btnEditData = new javax.swing.JButton();
        btnHapusData = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelDataMahasiswa = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelUtama.setBackground(new java.awt.Color(204, 255, 255));

        judulUtama.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        judulUtama.setForeground(new java.awt.Color(0, 0, 102));
        judulUtama.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        judulUtama.setText("SISTEM INFORMASI MAHASISWA");

        namaMahasiswa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        namaMahasiswa.setForeground(new java.awt.Color(0, 0, 102));
        namaMahasiswa.setText("Nama Mahasiswa");

        fieldNama.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        fieldNama.setForeground(new java.awt.Color(0, 0, 102));
        fieldNama.setText("Masukkan Nama Anda....");
        fieldNama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fieldNamaActionPerformed(evt);
            }
        });

        nimMahasiswa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nimMahasiswa.setForeground(new java.awt.Color(0, 0, 102));
        nimMahasiswa.setText("NIM");

        fieldNim.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        fieldNim.setForeground(new java.awt.Color(0, 0, 102));
        fieldNim.setText("Masukkan NIM Anda....");
        fieldNim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fieldNimActionPerformed(evt);
            }
        });

        alamatMahasiswa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        alamatMahasiswa.setForeground(new java.awt.Color(0, 0, 102));
        alamatMahasiswa.setText("Alamat");

        fieldAlamat.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        fieldAlamat.setForeground(new java.awt.Color(0, 0, 102));
        fieldAlamat.setText("Masukkan Alamat Anda....");
        fieldAlamat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fieldAlamatActionPerformed(evt);
            }
        });

        jenisMahasiswa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jenisMahasiswa.setForeground(new java.awt.Color(0, 0, 102));
        jenisMahasiswa.setText("Jenis Mahasiswa");

        comboJenis.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        comboJenis.setForeground(new java.awt.Color(0, 0, 102));
        comboJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Reguler", "Beasiswa", "Internasional" }));

        jumlahSks.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jumlahSks.setForeground(new java.awt.Color(0, 0, 102));
        jumlahSks.setText("Jumlah SKS");

        fieldSks.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        fieldSks.setForeground(new java.awt.Color(0, 0, 102));
        fieldSks.setText("0");

        btnTambahkanData.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnTambahkanData.setForeground(new java.awt.Color(0, 0, 102));
        btnTambahkanData.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/add.png"))); // NOI18N
        btnTambahkanData.setText("Tambahkan");
        btnTambahkanData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahkanDataActionPerformed(evt);
            }
        });

        btnEditData.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnEditData.setForeground(new java.awt.Color(0, 0, 102));
        btnEditData.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/edit.png"))); // NOI18N
        btnEditData.setText("Edit");
        btnEditData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditDataActionPerformed(evt);
            }
        });

        btnHapusData.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnHapusData.setForeground(new java.awt.Color(0, 0, 102));
        btnHapusData.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/delete.png"))); // NOI18N
        btnHapusData.setText("Hapus");
        btnHapusData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusDataActionPerformed(evt);
            }
        });

        btnBatal.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnBatal.setForeground(new java.awt.Color(0, 0, 102));
        btnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/cancel.png"))); // NOI18N
        btnBatal.setText("Batal");
        btnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalActionPerformed(evt);
            }
        });

        tabelDataMahasiswa.setForeground(new java.awt.Color(0, 0, 102));
        tabelDataMahasiswa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tabelDataMahasiswa.setSelectionBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setViewportView(tabelDataMahasiswa);

        javax.swing.GroupLayout panelUtamaLayout = new javax.swing.GroupLayout(panelUtama);
        panelUtama.setLayout(panelUtamaLayout);
        panelUtamaLayout.setHorizontalGroup(
            panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(judulUtama, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelUtamaLayout.createSequentialGroup()
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelUtamaLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnBatal)
                        .addGap(20, 20, 20)
                        .addComponent(btnHapusData)
                        .addGap(20, 20, 20)
                        .addComponent(btnTambahkanData))
                    .addGroup(panelUtamaLayout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelUtamaLayout.createSequentialGroup()
                                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelUtamaLayout.createSequentialGroup()
                                        .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(namaMahasiswa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(nimMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(30, 30, 30)
                                        .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(fieldNama)
                                            .addComponent(fieldNim, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelUtamaLayout.createSequentialGroup()
                                        .addComponent(alamatMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(30, 30, 30)
                                        .addComponent(fieldAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 101, Short.MAX_VALUE)
                                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelUtamaLayout.createSequentialGroup()
                                        .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jenisMahasiswa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jumlahSks, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(30, 30, 30)
                                        .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(comboJenis, 0, 200, Short.MAX_VALUE)
                                            .addComponent(fieldSks)))
                                    .addComponent(btnEditData, javax.swing.GroupLayout.Alignment.TRAILING))))))
                .addGap(30, 30, 30))
        );
        panelUtamaLayout.setVerticalGroup(
            panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelUtamaLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(judulUtama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(50, 50, 50)
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(namaMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(fieldNama, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jenisMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(nimMahasiswa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(fieldNim, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(fieldSks)
                    .addComponent(jumlahSks, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelUtamaLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(alamatMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(fieldAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(40, 40, 40))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelUtamaLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditData, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnHapusData, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnTambahkanData, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(50, 50, 50)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        getContentPane().add(panelUtama, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void fieldNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fieldNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fieldNamaActionPerformed

    private void fieldNimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fieldNimActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fieldNimActionPerformed

    private void fieldAlamatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fieldAlamatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fieldAlamatActionPerformed

    private void btnTambahkanDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahkanDataActionPerformed
        String nama = fieldNama.getText().trim();
        String nim = fieldNim.getText().trim();
        String alamat = fieldAlamat.getText().trim();
        String jenis = (String) comboJenis.getSelectedItem();
        String sksStr = fieldSks.getText().trim();

        // Validasi input
        if (nama.isEmpty() || nim.isEmpty() || sksStr.isEmpty() || alamat.isEmpty() || nama.equals(NAMA_PLACEHOLDER) || nim.equals(NIM_PLACEHOLDER) || alamat.equals(ALAMAT_PLACEHOLDER)) {
            
            javax.swing.JOptionPane.showMessageDialog(this, "Semua data wajib diisi dengan benar!", "Data Tidak Lengkap", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int sks = Integer.parseInt(sksStr);
            
            MahasiswaBase mhs;
            
            switch (jenis) {
                case "Reguler":
                    mhs = new MahasiswaReguler(nim, nama, alamat, sks);
                    break;
                case "Beasiswa":
                    mhs = new MahasiswaBeasiswa(nim, nama, alamat, sks);
                    break;
                case "Internasional":
                    mhs = new MahasiswaInternasional(nim, nama, alamat, sks);
                    break;
                default:
                    javax.swing.JOptionPane.showMessageDialog(this, "Pilih jenis mahasiswa!");
                    return;
            }
            
            double biaya = mhs.hitungBiayaKuliah();
            
            DecimalFormat kursIndonesia = (DecimalFormat) DecimalFormat.getCurrencyInstance(new Locale("id", "ID"));
            DecimalFormatSymbols formatRp = new DecimalFormatSymbols(new Locale("id", "ID"));
            formatRp.setCurrencySymbol("Rp. "); 
            formatRp.setMonetaryDecimalSeparator(',');
            formatRp.setGroupingSeparator('.');
            kursIndonesia.setDecimalFormatSymbols(formatRp);
            kursIndonesia.setMaximumFractionDigits(0);
            String biayaTampil = kursIndonesia.format(biaya);
            
            String pesanKonfirmasi = "Mohon periksa kembali data Anda:\n\n" + "Nama\t: " + nama + "\n" + "NIM\t: " + nim + "\n" + "Alamat\t: " + alamat + "\n" + "Jenis\t: " + jenis + "\n" + "SKS\t: " + sks + "\n" + "Tagihan\t: " + biayaTampil + "\n\n" + "Apakah data ini sudah benar?";
            
            int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(this, pesanKonfirmasi, "Validasi Akhir", javax.swing.JOptionPane.YES_NO_OPTION, javax.swing.JOptionPane.QUESTION_MESSAGE);
            
            if (konfirmasi != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }
            
            // Jika Ya, simpan ke DB
            java.sql.Connection koneksi = KoneksiDB.getKoneksi();
            String query = "INSERT INTO mahasiswa (nama, nim, alamat, jenis_mahasiswa, jumlah_sks, biaya_kuliah) VALUES (?, ?, ?, ?, ?, ?)";
        
            try (java.sql.PreparedStatement pstmt = koneksi.prepareStatement(query)) {
                pstmt.setString(1, mhs.getNama());
                pstmt.setString(2, mhs.getNim());
                pstmt.setString(3, mhs.getAlamat());
                pstmt.setString(4, jenis);
                pstmt.setInt(5, mhs.getJumlahSks());
                pstmt.setDouble(6, biaya);
            
                pstmt.executeUpdate();
                
                // Pesan Sukses
                javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
                loadData();
                clearForm();
            } 
        
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "SKS harus berupa angka!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            if ("23505".equals(ex.getSQLState())) {
                javax.swing.JOptionPane.showMessageDialog(this, "NIM sudah terdaftar!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            } else {
                ex.printStackTrace();
            }
        }        
    }//GEN-LAST:event_btnTambahkanDataActionPerformed

    private void btnEditDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditDataActionPerformed
        int selectedRow = tabelDataMahasiswa.getSelectedRow();
        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih baris data yang ingin diedit!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        String nimLama = tableModel.getValueAt(selectedRow, 1).toString();
    
        String namaBaru = fieldNama.getText().trim();
        String nimBaru = fieldNim.getText().trim();
        String alamatBaru = fieldAlamat.getText().trim();
        String jenisBaru = (String) comboJenis.getSelectedItem();
        String sksStr = fieldSks.getText().trim();

        if (namaBaru.isEmpty() || nimBaru.isEmpty() || sksStr.isEmpty() || alamatBaru.isEmpty() ||
            namaBaru.equals(NAMA_PLACEHOLDER) || nimBaru.equals(NIM_PLACEHOLDER) || alamatBaru.equals(ALAMAT_PLACEHOLDER)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Semua data harus diisi!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        int option = javax.swing.JOptionPane.showConfirmDialog(this, "Simpan perubahan?", "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);

        if (option == javax.swing.JOptionPane.YES_OPTION) {
            try {
                int sks = Integer.parseInt(sksStr);
            
                MahasiswaBase mhs;
                switch (jenisBaru) {
                    case "Reguler": mhs = new MahasiswaReguler(nimBaru, namaBaru, alamatBaru, sks); break;
                    case "Beasiswa": mhs = new MahasiswaBeasiswa(nimBaru, namaBaru, alamatBaru, sks); break;
                    case "Internasional": mhs = new MahasiswaInternasional(nimBaru, namaBaru, alamatBaru, sks); break;
                    default: return;
                }
                
                double biayaBaru = mhs.hitungBiayaKuliah();

                Connection koneksi = KoneksiDB.getKoneksi();
                String query = "UPDATE mahasiswa SET nama=?, nim=?, alamat=?, jenis_mahasiswa=?, jumlah_sks=?, biaya_kuliah=? WHERE nim=?";
            
                try (PreparedStatement pstmt = koneksi.prepareStatement(query)) {
                    pstmt.setString(1, mhs.getNama());
                    pstmt.setString(2, mhs.getNim());
                    pstmt.setString(3, mhs.getAlamat());
                    pstmt.setString(4, jenisBaru);
                    pstmt.setInt(5, mhs.getJumlahSks());
                    pstmt.setDouble(6, biayaBaru);
                    pstmt.setString(7, nimLama);
                
                    pstmt.executeUpdate();
                    javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!");
                    loadData();
                    clearForm();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                javax.swing.JOptionPane.showMessageDialog(this, "Gagal edit: " + ex.getMessage());
            }
        }
    }//GEN-LAST:event_btnEditDataActionPerformed

    private void btnHapusDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusDataActionPerformed
        int selectedRow = tabelDataMahasiswa.getSelectedRow();
        if (selectedRow == -1) {
             javax.swing.JOptionPane.showMessageDialog(this, "Pilih baris data yang ingin dihapus!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String nim = tableModel.getValueAt(selectedRow, 1).toString();

        int option = javax.swing.JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus data ini?", "Konfirmasi Hapus", javax.swing.JOptionPane.YES_NO_OPTION);

        if (option == javax.swing.JOptionPane.YES_OPTION) {
            Connection koneksi = KoneksiDB.getKoneksi();
            if (koneksi == null) return;
            
            String query = "DELETE FROM mahasiswa WHERE nim = ?";
            
            try (PreparedStatement pstmt = koneksi.prepareStatement(query)) {
                pstmt.setString(1, nim);
                pstmt.executeUpdate();
                
                javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil dihapus!", "Sukses", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                
                loadData();
                clearForm();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }//GEN-LAST:event_btnHapusDataActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        clearForm();
    }//GEN-LAST:event_btnBatalActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel alamatMahasiswa;
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnEditData;
    private javax.swing.JButton btnHapusData;
    private javax.swing.JButton btnTambahkanData;
    private javax.swing.JComboBox<String> comboJenis;
    private javax.swing.JTextField fieldAlamat;
    private javax.swing.JTextField fieldNama;
    private javax.swing.JTextField fieldNim;
    private javax.swing.JTextField fieldSks;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel jenisMahasiswa;
    private javax.swing.JLabel judulUtama;
    private javax.swing.JLabel jumlahSks;
    private javax.swing.JLabel namaMahasiswa;
    private javax.swing.JLabel nimMahasiswa;
    private javax.swing.JPanel panelUtama;
    private javax.swing.JTable tabelDataMahasiswa;
    // End of variables declaration//GEN-END:variables
}
