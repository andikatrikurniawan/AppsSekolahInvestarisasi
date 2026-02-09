package VIEW;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class MenuReport extends javax.swing.JFrame {
    private String userID;
    private String levelUser;
    private String namaUser;
    private Timer timer;
    public MenuReport(String userID, String namaUser, String levelUser) {
        initComponents();
        this.userID = userID;
        this.namaUser = namaUser;
        this.levelUser = levelUser;
        userName.setText(namaUser);
        setDate();
        setTitle("FROM REPORT");
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }
    
     private void setDate() {
        timer = new Timer(1000, new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent ae) {
                Calendar calender = Calendar.getInstance();
                Date now = new Date();
                SimpleDateFormat formatHari = new SimpleDateFormat("EEEE", new Locale("in","ID"));
                SimpleDateFormat formatTanggal = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
                String hari = formatHari.format(calender.getTime());
                String waktuTanggal = formatTanggal.format(now);
                lbl_tgglWaktu.setText(hari+", "+waktuTanggal);
            }
            
        });
        
        timer.start();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_kiri = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        userName = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        panel_barang = new javax.swing.JPanel();
        panel_barangDasar = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        barang = new javax.swing.JLabel();
        panel_TU = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        panel_transaksi = new javax.swing.JPanel();
        panel_transaksiDasar = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        transaksi = new javax.swing.JLabel();
        panel_siswa = new javax.swing.JPanel();
        panel_siswaDasar = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        siswa = new javax.swing.JLabel();
        panel_guruDasar = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        guru = new javax.swing.JLabel();
        panel_tugasDasar = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        petugas = new javax.swing.JLabel();
        panel_tugas = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        panel_dasar = new javax.swing.JPanel();
        panel_kanan = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lbl_tgglWaktu = new javax.swing.JLabel();
        btn_exit = new javax.swing.JButton();
        panel_utama = new javax.swing.JPanel();
        panel_main = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panel_kiri.setBackground(new java.awt.Color(255, 102, 102));

        jLabel1.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 255, 255));
        jLabel1.setText("SDN 14 CIRACAS");

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/admin.png"))); // NOI18N

        userName.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        userName.setForeground(new java.awt.Color(153, 255, 255));
        userName.setText("Profile");

        jLabel6.setText("-----------------------------");

        panel_barang.setBackground(new java.awt.Color(255, 102, 102));

        javax.swing.GroupLayout panel_barangLayout = new javax.swing.GroupLayout(panel_barang);
        panel_barang.setLayout(panel_barangLayout);
        panel_barangLayout.setHorizontalGroup(
            panel_barangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        panel_barangLayout.setVerticalGroup(
            panel_barangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 32, Short.MAX_VALUE)
        );

        panel_barangDasar.setBackground(new java.awt.Color(255, 102, 102));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/boxes.png"))); // NOI18N

        barang.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        barang.setForeground(new java.awt.Color(153, 255, 255));
        barang.setText("Barang");
        barang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                barangMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                barangMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                barangMouseExited(evt);
            }
        });

        javax.swing.GroupLayout panel_barangDasarLayout = new javax.swing.GroupLayout(panel_barangDasar);
        panel_barangDasar.setLayout(panel_barangDasarLayout);
        panel_barangDasarLayout.setHorizontalGroup(
            panel_barangDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_barangDasarLayout.createSequentialGroup()
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(barang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panel_barangDasarLayout.setVerticalGroup(
            panel_barangDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_barangDasarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panel_barangDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(barang, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        panel_TU.setBackground(new java.awt.Color(255, 102, 102));

        javax.swing.GroupLayout panel_TULayout = new javax.swing.GroupLayout(panel_TU);
        panel_TU.setLayout(panel_TULayout);
        panel_TULayout.setHorizontalGroup(
            panel_TULayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        panel_TULayout.setVerticalGroup(
            panel_TULayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 31, Short.MAX_VALUE)
        );

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/wk.png"))); // NOI18N

        panel_transaksi.setBackground(new java.awt.Color(255, 102, 102));

        javax.swing.GroupLayout panel_transaksiLayout = new javax.swing.GroupLayout(panel_transaksi);
        panel_transaksi.setLayout(panel_transaksiLayout);
        panel_transaksiLayout.setHorizontalGroup(
            panel_transaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 9, Short.MAX_VALUE)
        );
        panel_transaksiLayout.setVerticalGroup(
            panel_transaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 32, Short.MAX_VALUE)
        );

        panel_transaksiDasar.setBackground(new java.awt.Color(255, 102, 102));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/transaction.png"))); // NOI18N

        transaksi.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        transaksi.setForeground(new java.awt.Color(153, 255, 255));
        transaksi.setText("Transaksi");
        transaksi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                transaksiMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                transaksiMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                transaksiMouseExited(evt);
            }
        });

        javax.swing.GroupLayout panel_transaksiDasarLayout = new javax.swing.GroupLayout(panel_transaksiDasar);
        panel_transaksiDasar.setLayout(panel_transaksiDasarLayout);
        panel_transaksiDasarLayout.setHorizontalGroup(
            panel_transaksiDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_transaksiDasarLayout.createSequentialGroup()
                .addGap(1, 1, 1)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(transaksi)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panel_transaksiDasarLayout.setVerticalGroup(
            panel_transaksiDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_transaksiDasarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panel_transaksiDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(transaksi, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        panel_siswa.setBackground(new java.awt.Color(255, 102, 102));

        javax.swing.GroupLayout panel_siswaLayout = new javax.swing.GroupLayout(panel_siswa);
        panel_siswa.setLayout(panel_siswaLayout);
        panel_siswaLayout.setHorizontalGroup(
            panel_siswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        panel_siswaLayout.setVerticalGroup(
            panel_siswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 34, Short.MAX_VALUE)
        );

        panel_siswaDasar.setBackground(new java.awt.Color(255, 102, 102));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/student.png"))); // NOI18N

        siswa.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        siswa.setForeground(new java.awt.Color(153, 255, 255));
        siswa.setText("Siswa");
        siswa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                siswaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                siswaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                siswaMouseExited(evt);
            }
        });

        javax.swing.GroupLayout panel_siswaDasarLayout = new javax.swing.GroupLayout(panel_siswaDasar);
        panel_siswaDasar.setLayout(panel_siswaDasarLayout);
        panel_siswaDasarLayout.setHorizontalGroup(
            panel_siswaDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_siswaDasarLayout.createSequentialGroup()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(siswa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
        panel_siswaDasarLayout.setVerticalGroup(
            panel_siswaDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_siswaDasarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panel_siswaDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(siswa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel9)))
        );

        panel_guruDasar.setBackground(new java.awt.Color(255, 102, 102));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Guru.png"))); // NOI18N

        guru.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        guru.setForeground(new java.awt.Color(153, 255, 255));
        guru.setText("Guru");
        guru.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                guruMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                guruMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                guruMouseExited(evt);
            }
        });

        javax.swing.GroupLayout panel_guruDasarLayout = new javax.swing.GroupLayout(panel_guruDasar);
        panel_guruDasar.setLayout(panel_guruDasarLayout);
        panel_guruDasarLayout.setHorizontalGroup(
            panel_guruDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_guruDasarLayout.createSequentialGroup()
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(guru, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panel_guruDasarLayout.setVerticalGroup(
            panel_guruDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_guruDasarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panel_guruDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(guru, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        panel_tugasDasar.setBackground(new java.awt.Color(255, 102, 102));
        panel_tugasDasar.setPreferredSize(new java.awt.Dimension(76, 32));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/petugas.png"))); // NOI18N

        petugas.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        petugas.setForeground(new java.awt.Color(153, 255, 255));
        petugas.setText("Petugas");
        petugas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                petugasMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                petugasMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                petugasMouseExited(evt);
            }
        });

        javax.swing.GroupLayout panel_tugasDasarLayout = new javax.swing.GroupLayout(panel_tugasDasar);
        panel_tugasDasar.setLayout(panel_tugasDasarLayout);
        panel_tugasDasarLayout.setHorizontalGroup(
            panel_tugasDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_tugasDasarLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(petugas)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panel_tugasDasarLayout.setVerticalGroup(
            panel_tugasDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_tugasDasarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panel_tugasDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(petugas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        panel_tugas.setBackground(new java.awt.Color(255, 102, 102));
        panel_tugas.setPreferredSize(new java.awt.Dimension(10, 31));

        javax.swing.GroupLayout panel_tugasLayout = new javax.swing.GroupLayout(panel_tugas);
        panel_tugas.setLayout(panel_tugasLayout);
        panel_tugasLayout.setHorizontalGroup(
            panel_tugasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        panel_tugasLayout.setVerticalGroup(
            panel_tugasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/laptop.png"))); // NOI18N

        jLabel12.setBackground(new java.awt.Color(204, 204, 255));
        jLabel12.setFont(new java.awt.Font("Serif", 1, 10)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(204, 204, 255));
        jLabel12.setText("REPORT > DATA");

        javax.swing.GroupLayout panel_kiriLayout = new javax.swing.GroupLayout(panel_kiri);
        panel_kiri.setLayout(panel_kiriLayout);
        panel_kiriLayout.setHorizontalGroup(
            panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_kiriLayout.createSequentialGroup()
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jLabel1))
                    .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(panel_kiriLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panel_kiriLayout.createSequentialGroup()
                            .addGap(22, 22, 22)
                            .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel13)
                                .addGroup(panel_kiriLayout.createSequentialGroup()
                                    .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(panel_kiriLayout.createSequentialGroup()
                                            .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(panel_transaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(panel_barang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGap(5, 5, 5))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_kiriLayout.createSequentialGroup()
                                            .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(panel_TU, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(panel_siswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(panel_tugas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                    .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(panel_siswaDasar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(panel_barangDasar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(panel_transaksiDasar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(panel_guruDasar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(panel_tugasDasar, javax.swing.GroupLayout.DEFAULT_SIZE, 92, Short.MAX_VALUE))))))
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panel_kiriLayout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel12))
                            .addGroup(panel_kiriLayout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(userName, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        panel_kiriLayout.setVerticalGroup(
            panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_kiriLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2)
                    .addComponent(userName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 5, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panel_transaksiDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panel_transaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panel_barangDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panel_barang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(panel_siswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panel_siswaDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(panel_guruDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panel_TU, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panel_tugasDasar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel_tugas, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE))
                .addGap(380, 380, 380)
                .addComponent(jLabel13)
                .addGap(43, 43, 43))
        );

        getContentPane().add(panel_kiri, java.awt.BorderLayout.LINE_START);

        panel_dasar.setBackground(new java.awt.Color(255, 255, 255));

        panel_kanan.setBackground(new java.awt.Color(204, 204, 204));
        panel_kanan.setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 0, 0));

        jLabel5.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 255, 255));
        jLabel5.setText("REPORT");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/report (1).png"))); // NOI18N

        lbl_tgglWaktu.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        lbl_tgglWaktu.setForeground(new java.awt.Color(153, 255, 255));
        lbl_tgglWaktu.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_tgglWaktu.setText("Tanggal Dan Waktu");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 752, Short.MAX_VALUE)
                .addComponent(lbl_tgglWaktu)
                .addGap(19, 19, 19))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(lbl_tgglWaktu)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        panel_kanan.add(jPanel1, java.awt.BorderLayout.CENTER);

        btn_exit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/exit.png"))); // NOI18N
        btn_exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_exitActionPerformed(evt);
            }
        });

        panel_utama.setBackground(new java.awt.Color(255, 255, 255));
        panel_utama.setPreferredSize(new java.awt.Dimension(886, 504));
        panel_utama.setLayout(new java.awt.BorderLayout());

        panel_main.setBackground(new java.awt.Color(255, 255, 255));
        panel_main.setPreferredSize(new java.awt.Dimension(886, 504));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reportback.png"))); // NOI18N

        javax.swing.GroupLayout panel_mainLayout = new javax.swing.GroupLayout(panel_main);
        panel_main.setLayout(panel_mainLayout);
        panel_mainLayout.setHorizontalGroup(
            panel_mainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_mainLayout.createSequentialGroup()
                .addContainerGap(302, Short.MAX_VALUE)
                .addComponent(jLabel14)
                .addGap(202, 202, 202))
        );
        panel_mainLayout.setVerticalGroup(
            panel_mainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_mainLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 528, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(192, Short.MAX_VALUE))
        );

        panel_utama.add(panel_main, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout panel_dasarLayout = new javax.swing.GroupLayout(panel_dasar);
        panel_dasar.setLayout(panel_dasarLayout);
        panel_dasarLayout.setHorizontalGroup(
            panel_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_dasarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panel_kanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panel_dasarLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btn_exit, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addComponent(panel_utama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        panel_dasarLayout.setVerticalGroup(
            panel_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_dasarLayout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(btn_exit)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panel_kanan, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panel_utama, javax.swing.GroupLayout.DEFAULT_SIZE, 757, Short.MAX_VALUE))
        );

        getContentPane().add(panel_dasar, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void transaksiMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_transaksiMouseEntered
        panel_transaksiDasar.setBackground(new Color(255,0,0));
        panel_transaksi.setBackground(new Color(255,0,0));
    }//GEN-LAST:event_transaksiMouseEntered

    private void transaksiMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_transaksiMouseExited
       panel_transaksiDasar.setBackground(new Color(255,102,102));
        panel_transaksi.setBackground(new Color(255,102,102));
       
    }//GEN-LAST:event_transaksiMouseExited

    private void transaksiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_transaksiMouseClicked
        panel_transaksiDasar.setBackground(new Color(204,204,204));
        panel_transaksi.setBackground(new Color(204,204,204));
      
       panel_utama.removeAll();
       panel_utama.add(new LaporanTransaksi());
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_transaksiMouseClicked

    private void btn_exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_exitActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this,"Apakah Anda Yakin Ingin logout?","Konfirmasi",JOptionPane.YES_NO_OPTION);
      if(confirm == JOptionPane.YES_NO_OPTION){
          HomeDashbord menu = new HomeDashbord(userID, namaUser,levelUser);
                menu.setVisible(true);
                menu.pack();
                menu.setExtendedState(JFrame.MAXIMIZED_BOTH);
                this.dispose();
      }else{
          System.out.println(confirm == JOptionPane.NO_OPTION);
          MenuReport report =new MenuReport(userID, namaUser,levelUser);
                report.setVisible(true);
                report.pack();
                report.setExtendedState(JFrame.MAXIMIZED_BOTH);
                this.dispose();
      }
    }//GEN-LAST:event_btn_exitActionPerformed

    private void barangMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barangMouseEntered
        panel_barang.setBackground(new Color(255,0,0));
        panel_barangDasar.setBackground(new Color(255,0,0));
    }//GEN-LAST:event_barangMouseEntered

    private void barangMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barangMouseExited
        panel_barang.setBackground(new Color(255,102,102));
        panel_barangDasar.setBackground(new Color(255,102,102));
    }//GEN-LAST:event_barangMouseExited

    private void barangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barangMouseClicked
       panel_barangDasar.setBackground(new Color(204,204,204));
       panel_barang.setBackground(new Color(204,204,204));
       
       panel_utama.removeAll();
       panel_utama.add(new LaporanBarang());
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_barangMouseClicked

    private void siswaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_siswaMouseEntered
       panel_siswa.setBackground(new Color(255,0,0));
       panel_siswaDasar.setBackground(new Color(255,0,0));
    }//GEN-LAST:event_siswaMouseEntered

    private void siswaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_siswaMouseExited
        panel_siswa.setBackground(new Color(255,102,102));
        panel_siswaDasar.setBackground(new Color(255,102,102));
    }//GEN-LAST:event_siswaMouseExited

    private void siswaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_siswaMouseClicked
        panel_siswa.setBackground(new Color(204,204,204));
        panel_siswaDasar.setBackground(new Color(204,204,204));
        
       panel_utama.removeAll();
       panel_utama.add(new LaporanDataSiswa());
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_siswaMouseClicked

    private void guruMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_guruMouseEntered
        panel_TU.setBackground(new Color(255,0,0));
         panel_guruDasar.setBackground(new Color(255,0,0));
    }//GEN-LAST:event_guruMouseEntered

    private void guruMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_guruMouseExited
        panel_TU.setBackground(new Color(255,102,102));
         panel_guruDasar.setBackground(new Color(255,102,102));
    }//GEN-LAST:event_guruMouseExited

    private void guruMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_guruMouseClicked
       panel_TU.setBackground(new Color(204,204,204));
       panel_guruDasar.setBackground(new Color(204,204,204));
        
       panel_utama.removeAll();
       panel_utama.add(new LaporanDataGuru());
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_guruMouseClicked

    private void petugasMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_petugasMouseEntered
        panel_tugas.setBackground(new Color(255,0,0));
         panel_tugasDasar.setBackground(new Color(255,0,0));
    }//GEN-LAST:event_petugasMouseEntered

    private void petugasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_petugasMouseExited
        panel_tugas.setBackground(new Color(255,102,102));
         panel_tugasDasar.setBackground(new Color(255,102,102));
    }//GEN-LAST:event_petugasMouseExited

    private void petugasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_petugasMouseClicked
        panel_tugas.setBackground(new Color(204,204,204));
       panel_tugasDasar.setBackground(new Color(204,204,204));
        
       panel_utama.removeAll();
       panel_utama.add(new LaporanDataPetugas());
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_petugasMouseClicked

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MenuReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
               String userID = "ID_User";
                String namaUser ="Nama_User";
                String levelUser ="Level";
                new MenuReport(userID,namaUser,levelUser).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel barang;
    private javax.swing.JButton btn_exit;
    private javax.swing.JLabel guru;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lbl_tgglWaktu;
    private javax.swing.JPanel panel_TU;
    private javax.swing.JPanel panel_barang;
    private javax.swing.JPanel panel_barangDasar;
    private javax.swing.JPanel panel_dasar;
    private javax.swing.JPanel panel_guruDasar;
    private javax.swing.JPanel panel_kanan;
    private javax.swing.JPanel panel_kiri;
    private javax.swing.JPanel panel_main;
    private javax.swing.JPanel panel_siswa;
    private javax.swing.JPanel panel_siswaDasar;
    private javax.swing.JPanel panel_transaksi;
    private javax.swing.JPanel panel_transaksiDasar;
    private javax.swing.JPanel panel_tugas;
    private javax.swing.JPanel panel_tugasDasar;
    private javax.swing.JPanel panel_utama;
    private javax.swing.JLabel petugas;
    private javax.swing.JLabel siswa;
    private javax.swing.JLabel transaksi;
    private javax.swing.JLabel userName;
    // End of variables declaration//GEN-END:variables
}
