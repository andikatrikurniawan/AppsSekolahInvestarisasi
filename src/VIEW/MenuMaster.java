package VIEW;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class MenuMaster extends javax.swing.JFrame {
    private String userID;
    private String levelUser;
    private String namaUser;
    private Timer timer;
public MenuMaster(String userID, String namaUser, String levelUser) {
        initComponents();
        this.userID = userID;
        this.namaUser = namaUser;
        this.levelUser = levelUser;
        userName.setText(namaUser);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        setTitle("FROM MASTER");
        setDate();
 }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_kiri = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        panel_guru = new javax.swing.JPanel();
        panel_guruDasar = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        guru = new javax.swing.JLabel();
        panel_TU = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        panel_siswa = new javax.swing.JPanel();
        panel_siswaDasar = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        siswa = new javax.swing.JLabel();
        panel_petugas = new javax.swing.JPanel();
        panel_petugasDasar = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        petugas = new javax.swing.JLabel();
        panel_TUDasar = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        TataUsaha = new javax.swing.JLabel();
        userName = new javax.swing.JLabel();
        panel_dash = new javax.swing.JPanel();
        panel_dashDasar = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        dash = new javax.swing.JLabel();
        panel_dasar = new javax.swing.JPanel();
        panel_kanan = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lbl_tgglWaktu = new javax.swing.JLabel();
        btn_exit = new javax.swing.JButton();
        panel_utama = new javax.swing.JPanel();
        panel_main = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        panel_kiri.setBackground(new java.awt.Color(102, 153, 255));

        jLabel1.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 255, 255));
        jLabel1.setText("SDN 14 CIRACAS");
        jLabel1.setVerifyInputWhenFocusTarget(false);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/admin.png"))); // NOI18N

        jLabel6.setText("---------------------------------");

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/laptop.png"))); // NOI18N

        jLabel12.setBackground(new java.awt.Color(204, 204, 255));
        jLabel12.setFont(new java.awt.Font("Serif", 1, 10)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(204, 204, 255));
        jLabel12.setText("MASTER > DATA");

        panel_guru.setBackground(new java.awt.Color(102, 153, 255));

        javax.swing.GroupLayout panel_guruLayout = new javax.swing.GroupLayout(panel_guru);
        panel_guru.setLayout(panel_guruLayout);
        panel_guruLayout.setHorizontalGroup(
            panel_guruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        panel_guruLayout.setVerticalGroup(
            panel_guruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 32, Short.MAX_VALUE)
        );

        panel_guruDasar.setBackground(new java.awt.Color(102, 153, 255));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Guru.png"))); // NOI18N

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
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(guru, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panel_guruDasarLayout.setVerticalGroup(
            panel_guruDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_guruDasarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panel_guruDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(guru, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        panel_TU.setBackground(new java.awt.Color(102, 153, 255));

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

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/uaa.png"))); // NOI18N

        panel_siswa.setBackground(new java.awt.Color(102, 153, 255));

        javax.swing.GroupLayout panel_siswaLayout = new javax.swing.GroupLayout(panel_siswa);
        panel_siswa.setLayout(panel_siswaLayout);
        panel_siswaLayout.setHorizontalGroup(
            panel_siswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 9, Short.MAX_VALUE)
        );
        panel_siswaLayout.setVerticalGroup(
            panel_siswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 32, Short.MAX_VALUE)
        );

        panel_siswaDasar.setBackground(new java.awt.Color(102, 153, 255));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/student.png"))); // NOI18N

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
            .addGroup(panel_siswaDasarLayout.createSequentialGroup()
                .addGap(1, 1, 1)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(siswa)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panel_siswaDasarLayout.setVerticalGroup(
            panel_siswaDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_siswaDasarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panel_siswaDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(siswa, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        panel_petugas.setBackground(new java.awt.Color(102, 153, 255));

        javax.swing.GroupLayout panel_petugasLayout = new javax.swing.GroupLayout(panel_petugas);
        panel_petugas.setLayout(panel_petugasLayout);
        panel_petugasLayout.setHorizontalGroup(
            panel_petugasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        panel_petugasLayout.setVerticalGroup(
            panel_petugasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 34, Short.MAX_VALUE)
        );

        panel_petugasDasar.setBackground(new java.awt.Color(102, 153, 255));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/petugas.png"))); // NOI18N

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

        javax.swing.GroupLayout panel_petugasDasarLayout = new javax.swing.GroupLayout(panel_petugasDasar);
        panel_petugasDasar.setLayout(panel_petugasDasarLayout);
        panel_petugasDasarLayout.setHorizontalGroup(
            panel_petugasDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_petugasDasarLayout.createSequentialGroup()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(petugas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
        panel_petugasDasarLayout.setVerticalGroup(
            panel_petugasDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_petugasDasarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panel_petugasDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(petugas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel9)))
        );

        panel_TUDasar.setBackground(new java.awt.Color(102, 153, 255));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/gudang.png"))); // NOI18N

        TataUsaha.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        TataUsaha.setForeground(new java.awt.Color(153, 255, 255));
        TataUsaha.setText("Barang");
        TataUsaha.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TataUsahaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                TataUsahaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TataUsahaMouseExited(evt);
            }
        });

        javax.swing.GroupLayout panel_TUDasarLayout = new javax.swing.GroupLayout(panel_TUDasar);
        panel_TUDasar.setLayout(panel_TUDasarLayout);
        panel_TUDasarLayout.setHorizontalGroup(
            panel_TUDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_TUDasarLayout.createSequentialGroup()
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TataUsaha)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panel_TUDasarLayout.setVerticalGroup(
            panel_TUDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_TUDasarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panel_TUDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(TataUsaha, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        userName.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        userName.setForeground(new java.awt.Color(153, 255, 255));
        userName.setText("Profile");

        panel_dash.setBackground(new java.awt.Color(102, 153, 255));
        panel_dash.setPreferredSize(new java.awt.Dimension(9, 32));

        javax.swing.GroupLayout panel_dashLayout = new javax.swing.GroupLayout(panel_dash);
        panel_dash.setLayout(panel_dashLayout);
        panel_dashLayout.setHorizontalGroup(
            panel_dashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 9, Short.MAX_VALUE)
        );
        panel_dashLayout.setVerticalGroup(
            panel_dashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 32, Short.MAX_VALUE)
        );

        panel_dashDasar.setBackground(new java.awt.Color(102, 153, 255));
        panel_dashDasar.setPreferredSize(new java.awt.Dimension(70, 32));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/dashboard.png"))); // NOI18N

        dash.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        dash.setForeground(new java.awt.Color(153, 255, 255));
        dash.setText("Dashbord");
        dash.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dashMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dashMouseExited(evt);
            }
        });

        javax.swing.GroupLayout panel_dashDasarLayout = new javax.swing.GroupLayout(panel_dashDasar);
        panel_dashDasar.setLayout(panel_dashDasarLayout);
        panel_dashDasarLayout.setHorizontalGroup(
            panel_dashDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_dashDasarLayout.createSequentialGroup()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(dash)
                .addGap(0, 16, Short.MAX_VALUE))
        );
        panel_dashDasarLayout.setVerticalGroup(
            panel_dashDasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_dashDasarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel3))
            .addComponent(dash, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panel_kiriLayout = new javax.swing.GroupLayout(panel_kiri);
        panel_kiri.setLayout(panel_kiriLayout);
        panel_kiriLayout.setHorizontalGroup(
            panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_kiriLayout.createSequentialGroup()
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jLabel13))
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panel_kiriLayout.createSequentialGroup()
                                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(panel_siswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(panel_guru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(5, 5, 5))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_kiriLayout.createSequentialGroup()
                                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(panel_TU, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(panel_petugas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(panel_petugasDasar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(panel_guruDasar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(panel_siswaDasar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(panel_TUDasar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_kiriLayout.createSequentialGroup()
                .addGap(0, 23, Short.MAX_VALUE)
                .addComponent(panel_dash, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(panel_dashDasar, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26))
            .addGroup(panel_kiriLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel12))
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panel_kiriLayout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(userName, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel1))))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panel_kiriLayout.setVerticalGroup(
            panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_kiriLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2))
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(userName)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addGap(24, 24, 24)
                .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addComponent(panel_dashDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panel_siswaDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(panel_siswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panel_guruDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(panel_guru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(panel_petugas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(panel_petugasDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addGroup(panel_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(panel_TUDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(panel_TU, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 108, Short.MAX_VALUE)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(58, 58, 58))
                    .addGroup(panel_kiriLayout.createSequentialGroup()
                        .addComponent(panel_dash, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        getContentPane().add(panel_kiri, java.awt.BorderLayout.LINE_START);

        panel_dasar.setBackground(new java.awt.Color(255, 255, 255));

        panel_kanan.setBackground(new java.awt.Color(204, 204, 204));
        panel_kanan.setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(0, 51, 153));

        jLabel5.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 255, 255));
        jLabel5.setText("MASTER");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/mastericon.png"))); // NOI18N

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 666, Short.MAX_VALUE)
                .addComponent(lbl_tgglWaktu)
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_tgglWaktu, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        panel_kanan.add(jPanel1, java.awt.BorderLayout.CENTER);

        btn_exit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/csoso.png"))); // NOI18N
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

        javax.swing.GroupLayout panel_mainLayout = new javax.swing.GroupLayout(panel_main);
        panel_main.setLayout(panel_mainLayout);
        panel_mainLayout.setHorizontalGroup(
            panel_mainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 932, Short.MAX_VALUE)
        );
        panel_mainLayout.setVerticalGroup(
            panel_mainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 505, Short.MAX_VALUE)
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
                .addComponent(panel_utama, javax.swing.GroupLayout.DEFAULT_SIZE, 505, Short.MAX_VALUE))
        );

        getContentPane().add(panel_dasar, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void siswaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_siswaMouseEntered
        panel_siswaDasar.setBackground(new Color(0,51,153));
        panel_siswa.setBackground(new Color(0,51,153));
    }//GEN-LAST:event_siswaMouseEntered

    private void siswaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_siswaMouseExited
       panel_siswaDasar.setBackground(new Color(102,153,255));
        panel_siswa.setBackground(new Color(102,153,255));
       
    }//GEN-LAST:event_siswaMouseExited

    private void siswaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_siswaMouseClicked
        panel_siswaDasar.setBackground(new Color(204,204,204));
        panel_siswa.setBackground(new Color(204,204,204));
      
       panel_utama.removeAll();
       panel_utama.add(new FromSiswa());
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_siswaMouseClicked

    private void btn_exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_exitActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this,"Apakah Anda Yakin Ingin Ke Menu?","Konfirmasi",JOptionPane.YES_NO_OPTION);
      if(confirm == JOptionPane.YES_NO_OPTION){
          HomeDashbord menu =new HomeDashbord(userID, namaUser,levelUser);
                menu.setVisible(true);
                menu.pack();
                menu.setExtendedState(JFrame.MAXIMIZED_BOTH);
                this.dispose();
      }else{
          System.out.println(confirm == JOptionPane.NO_OPTION);
          MenuMaster master =new MenuMaster(userID, namaUser,levelUser);
                master.setVisible(true);
                master.pack();
                master.setExtendedState(JFrame.MAXIMIZED_BOTH);
                this.dispose();
      }
    }//GEN-LAST:event_btn_exitActionPerformed

    private void guruMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_guruMouseEntered
        panel_guru.setBackground(new Color(0,51,153));
        panel_guruDasar.setBackground(new Color(0,51,153));
    }//GEN-LAST:event_guruMouseEntered

    private void guruMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_guruMouseExited
        panel_guru.setBackground(new Color(102,153,255));
        panel_guruDasar.setBackground(new Color(102,153,255));
    }//GEN-LAST:event_guruMouseExited

    private void guruMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_guruMouseClicked
       panel_guruDasar.setBackground(new Color(204,204,204));
       panel_guru.setBackground(new Color(204,204,204));
       
       panel_utama.removeAll();
       panel_utama.add(new FromGuru());
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_guruMouseClicked

    private void petugasMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_petugasMouseEntered
       panel_petugas.setBackground(new Color(0,51,153));
       panel_petugasDasar.setBackground(new Color(0,51,153));
    }//GEN-LAST:event_petugasMouseEntered

    private void petugasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_petugasMouseExited
        panel_petugas.setBackground(new Color(102,153,255));
        panel_petugasDasar.setBackground(new Color(102,153,255));
    }//GEN-LAST:event_petugasMouseExited

    private void petugasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_petugasMouseClicked
        panel_petugas.setBackground(new Color(204,204,204));
        panel_petugasDasar.setBackground(new Color(204,204,204));
        
       panel_utama.removeAll();
       panel_utama.add(new FromPetugas());
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_petugasMouseClicked

    private void TataUsahaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TataUsahaMouseEntered
        panel_TU.setBackground(new Color(0,51,153));
         panel_TUDasar.setBackground(new Color(0,51,153));
    }//GEN-LAST:event_TataUsahaMouseEntered

    private void TataUsahaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TataUsahaMouseExited
        panel_TU.setBackground(new Color(102,153,255));
         panel_TUDasar.setBackground(new Color(102,153,255));
    }//GEN-LAST:event_TataUsahaMouseExited

    private void TataUsahaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TataUsahaMouseClicked
       panel_TU.setBackground(new Color(204,204,204));
       panel_TUDasar.setBackground(new Color(204,204,204));
        
       panel_utama.removeAll();
       panel_utama.add(new FromBarang());
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_TataUsahaMouseClicked

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
       panel_utama.removeAll();
       panel_utama.add(new FromDashbordMaster(userID));
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_formWindowOpened

    private void dashMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashMouseEntered
         panel_dash.setBackground(new Color(0,51,153));
         panel_dashDasar.setBackground(new Color(0,51,153));
    }//GEN-LAST:event_dashMouseEntered

    private void dashMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashMouseExited
       panel_dash.setBackground(new Color(102,153,255));
         panel_dashDasar.setBackground(new Color(102,153,255));
    }//GEN-LAST:event_dashMouseExited

    private void dashMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashMouseClicked
        panel_dash.setBackground(new Color(204,204,204));
       panel_dashDasar.setBackground(new Color(204,204,204));
        
       panel_utama.removeAll();
       panel_utama.add(new FromDashbordMaster(userID));
       panel_utama.repaint();
       panel_utama.revalidate();
    }//GEN-LAST:event_dashMouseClicked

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
            java.util.logging.Logger.getLogger(MenuMaster.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuMaster.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuMaster.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuMaster.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                String userID = "ID_User";
                String namaUser ="Nama_User";
                String levelUser ="Level";
                new MenuMaster(userID,namaUser,levelUser).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel TataUsaha;
    private javax.swing.JButton btn_exit;
    private javax.swing.JLabel dash;
    private javax.swing.JLabel guru;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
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
    private javax.swing.JPanel panel_TUDasar;
    private javax.swing.JPanel panel_dasar;
    private javax.swing.JPanel panel_dash;
    private javax.swing.JPanel panel_dashDasar;
    private javax.swing.JPanel panel_guru;
    private javax.swing.JPanel panel_guruDasar;
    private javax.swing.JPanel panel_kanan;
    private javax.swing.JPanel panel_kiri;
    private javax.swing.JPanel panel_main;
    private javax.swing.JPanel panel_petugas;
    private javax.swing.JPanel panel_petugasDasar;
    private javax.swing.JPanel panel_siswa;
    private javax.swing.JPanel panel_siswaDasar;
    private javax.swing.JPanel panel_utama;
    private javax.swing.JLabel petugas;
    private javax.swing.JLabel siswa;
    private javax.swing.JLabel userName;
    // End of variables declaration//GEN-END:variables

    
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
}
