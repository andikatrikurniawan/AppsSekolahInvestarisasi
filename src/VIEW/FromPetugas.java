package VIEW;
import java.sql.Connection;
import Connect.Koneksi;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class FromPetugas extends javax.swing.JPanel {
    private static Connection conn;
    
    public FromPetugas() {
        initComponents();
        conn = Koneksi.getConnection();
        this.getData();
    }
     private void getData() {
         DefaultTableModel model = (DefaultTableModel) tbl_petugas.getModel();
        model.setRowCount(0);
        
        try{
            String sql ="SELECT * FROM petugas";
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  ID     = rs.getString("ID_Petugas");
                String Nama    = rs.getString("Nama_Petugas");
                String Umur = rs.getString("Umur");
                String JenisKelamin  = rs.getString("Jenis_Kelamin");
                String kerja = rs.getString("Pekerjaan");
                String alamat = rs.getString("Alamat");
                
                Object[] rowData = {ID,Nama,Umur,JenisKelamin,kerja,alamat};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
        }catch(Exception e){
            Logger.getLogger(FromPetugas.class.getName()).log(Level.SEVERE,null,e);
        }
        btn_delete.setVisible(false);
        btn_refresh.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        RB_kelamin = new javax.swing.ButtonGroup();
        panelMain = new javax.swing.JPanel();
        panelView = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_petugas = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btn_tambah = new javax.swing.JButton();
        btn_delete = new javax.swing.JButton();
        btn_refresh = new javax.swing.JButton();
        cari = new javax.swing.JTextField();
        panelAdd = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        txt_id = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txt_nama = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        RB_laki = new javax.swing.JRadioButton();
        RB_perempuan = new javax.swing.JRadioButton();
        jLabel20 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        ta_alamat = new javax.swing.JTextArea();
        txt_umur = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        cb_pekerjaan = new javax.swing.JComboBox<>();
        btn_save = new javax.swing.JButton();
        btn_batal = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(886, 504));
        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(886, 504));
        panelMain.setLayout(new java.awt.CardLayout());

        panelView.setBackground(new java.awt.Color(255, 255, 255));
        panelView.setPreferredSize(new java.awt.Dimension(886, 504));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/laptop.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Serif", 1, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 255));
        jLabel2.setText("MASTER > PETUGAS");

        tbl_petugas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID Petugas", "Nama Petugas", "Umur", "Jenis Kelamin", "Pekerjaan", "Alamat"
            }
        ));
        tbl_petugas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_petugasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_petugas);

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 255));
        jLabel3.setText("Data Petugas");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/petugas.png"))); // NOI18N

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_2.png"))); // NOI18N

        btn_tambah.setBackground(new java.awt.Color(0, 51, 204));
        btn_tambah.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_tambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/tambah.png"))); // NOI18N
        btn_tambah.setText("Tambah");
        btn_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tambahActionPerformed(evt);
            }
        });

        btn_delete.setBackground(new java.awt.Color(255, 0, 0));
        btn_delete.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/delete.png"))); // NOI18N
        btn_delete.setText("Hapus");
        btn_delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_deleteActionPerformed(evt);
            }
        });

        btn_refresh.setBackground(new java.awt.Color(255, 102, 102));
        btn_refresh.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_refresh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reset.png"))); // NOI18N
        btn_refresh.setText("Refresh");
        btn_refresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_refreshActionPerformed(evt);
            }
        });

        cari.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        cari.setForeground(new java.awt.Color(204, 204, 204));
        cari.setText("Cari");
        cari.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cariMouseClicked(evt);
            }
        });
        cari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cariKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout panelViewLayout = new javax.swing.GroupLayout(panelView);
        panelView.setLayout(panelViewLayout);
        panelViewLayout.setHorizontalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelViewLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 846, Short.MAX_VALUE)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2))
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addGap(9, 9, 9)
                                .addComponent(btn_tambah)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btn_delete)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btn_refresh)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cari, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(20, 20, 20)))
                .addGap(20, 20, 20))
        );
        panelViewLayout.setVerticalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel4))
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btn_tambah, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_delete, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cari, javax.swing.GroupLayout.Alignment.TRAILING)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );

        panelMain.add(panelView, "card2");

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(886, 504));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/laptop.png"))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Serif", 1, 10)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(204, 204, 255));
        jLabel7.setText("MASTER > PETUGAS");

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/petugas.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 51, 255));
        jLabel8.setText("Tambah Data Petugas");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(51, 51, 255));
        jLabel16.setText("ID");

        txt_id.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_id.setForeground(new java.awt.Color(51, 51, 51));
        txt_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_idActionPerformed(evt);
            }
        });

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(51, 51, 255));
        jLabel17.setText("Nama");

        txt_nama.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_nama.setForeground(new java.awt.Color(51, 51, 51));
        txt_nama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_namaKeyTyped(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(51, 51, 255));
        jLabel18.setText("Umur");

        jLabel19.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(51, 51, 255));
        jLabel19.setText("Jenis Kelamin");

        RB_kelamin.add(RB_laki);
        RB_laki.setFont(new java.awt.Font("Serif", 3, 12)); // NOI18N
        RB_laki.setForeground(new java.awt.Color(153, 153, 153));
        RB_laki.setSelected(true);
        RB_laki.setText("Laki - Laki");

        RB_kelamin.add(RB_perempuan);
        RB_perempuan.setFont(new java.awt.Font("Serif", 3, 12)); // NOI18N
        RB_perempuan.setForeground(new java.awt.Color(153, 153, 153));
        RB_perempuan.setText("Perempuan");

        jLabel20.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(51, 51, 255));
        jLabel20.setText("Alamat");

        ta_alamat.setColumns(20);
        ta_alamat.setForeground(new java.awt.Color(51, 51, 51));
        ta_alamat.setRows(5);
        jScrollPane2.setViewportView(ta_alamat);

        txt_umur.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_umur.setForeground(new java.awt.Color(51, 51, 51));
        txt_umur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_umurKeyTyped(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(51, 51, 255));
        jLabel23.setText("Pekerjaan");

        cb_pekerjaan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pekerjaan*", "Tata Usaha", "Satpam", "Pembersih", "Penjaga Perpustakaan", "Teknisi" }));

        btn_save.setBackground(new java.awt.Color(51, 51, 255));
        btn_save.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_save.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/save.png"))); // NOI18N
        btn_save.setText("Simpan");
        btn_save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_saveActionPerformed(evt);
            }
        });

        btn_batal.setBackground(new java.awt.Color(255, 153, 153));
        btn_batal.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_batal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_3.png"))); // NOI18N
        btn_batal.setText("Batal");
        btn_batal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_batalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelAddLayout = new javax.swing.GroupLayout(panelAdd);
        panelAdd.setLayout(panelAddLayout);
        panelAddLayout.setHorizontalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel23)
                            .addComponent(cb_pekerjaan, javax.swing.GroupLayout.PREFERRED_SIZE, 798, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(RB_laki)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(RB_perempuan))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelAddLayout.createSequentialGroup()
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel16)
                                            .addComponent(jLabel18))
                                        .addGap(20, 20, 20))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                                        .addComponent(jLabel17)
                                        .addGap(18, 18, 18)))
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(txt_nama, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_id, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_umur, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 757, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 58, Short.MAX_VALUE))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7)
                        .addGap(20, 20, 20))))
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(btn_save)
                .addGap(18, 18, 18)
                .addComponent(btn_batal)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panelAddLayout.setVerticalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_batal))
                .addGap(10, 10, 10)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_id, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_nama, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_umur, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(RB_laki)
                    .addComponent(RB_perempuan))
                .addGap(18, 18, 18)
                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cb_pekerjaan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        panelMain.add(panelAdd, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btn_tambahMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_tambahMouseClicked

    }//GEN-LAST:event_btn_tambahMouseClicked

    private void btn_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambahActionPerformed
      panelMain.removeAll();
      panelMain.add(panelAdd);
      panelMain.repaint();
      panelMain.revalidate();
      
      txt_id.setText(setIDPetugas());
      if(btn_tambah.getText().equals("Edit")){
          dataTabel();
          btn_save.setText("Edit");
      }

    }//GEN-LAST:event_btn_tambahActionPerformed

    private void btn_saveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_saveMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_saveMouseClicked

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        if(btn_save.getText().equals("Tambah")){
            btn_save.setText("Simpan");
        }else if(btn_save.getText().equals("Simpan")){
            insertData();
        }else if(btn_save.getText().equals("Edit")){
            updateData();
        }
        txt_id.setText(setIDPetugas());
    }//GEN-LAST:event_btn_saveActionPerformed

    private void txt_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_idActionPerformed

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_refreshActionPerformed
       panelMain.removeAll();
       panelMain.add(new FromPetugas());
       panelMain.repaint();
       panelMain.revalidate();
    }//GEN-LAST:event_btn_refreshActionPerformed

    private void btn_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batalActionPerformed
        panelMain.removeAll();
        panelMain.add(new FromPetugas());
        panelMain.repaint();
        panelMain.revalidate();
    }//GEN-LAST:event_btn_batalActionPerformed

    private void tbl_petugasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_petugasMouseClicked
      if(btn_tambah.getText().equals("Tambah")){
          btn_tambah.setText("Edit");
          btn_delete.setVisible(true);
          btn_refresh.setVisible(true);
      }
    }//GEN-LAST:event_tbl_petugasMouseClicked

    private void btn_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_deleteActionPerformed
      int baris = tbl_petugas.getSelectedRow();
      int confirm = JOptionPane.showConfirmDialog(this,"Apakah Anda Yakin Ingin Menghapus Data Ini?","Konfirmasi",JOptionPane.YES_NO_OPTION);
      if(confirm == JOptionPane.YES_NO_OPTION){
          String id = tbl_petugas.getValueAt(baris, 0).toString();
         
          try{
              String sql ="DELETE FROM Petugas WHERE ID_Petugas=?";
              PreparedStatement st = conn.prepareStatement(sql);
              st.setString(1,id);
              
              int rowDelete = st.executeUpdate();
              if(rowDelete > 0){
                  JOptionPane.showMessageDialog(this,"Data Berhasil Di hapus ");
                  resetForm();
                  getData();
                  showPanel();
                }else{
                  JOptionPane.showMessageDialog(this,"Data Gagal Di hapus ");
              }
          }catch(Exception e){
                 JOptionPane.showMessageDialog(this, e.getMessage());
          }
        }else{
          btn_delete.setVisible(true);
          btn_refresh.setVisible(true);
      }
      
    }//GEN-LAST:event_btn_deleteActionPerformed

    private void cariKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cariKeyTyped
        searchData();
    }//GEN-LAST:event_cariKeyTyped

    private void cariMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cariMouseClicked
        cari.setText("");
    }//GEN-LAST:event_cariMouseClicked

    private void txt_namaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_namaKeyTyped
        if (evt.getKeyChar()== evt.VK_ENTER)txt_umur.requestFocus();
    }//GEN-LAST:event_txt_namaKeyTyped

    private void txt_umurKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_umurKeyTyped
         if (evt.getKeyChar()== evt.VK_ENTER)ta_alamat.requestFocus();
    }//GEN-LAST:event_txt_umurKeyTyped
    private String setIDPetugas(){
        String urutan = null;
        Date now = new Date();
        SimpleDateFormat noFormat = new SimpleDateFormat("yyMM");
        String no = noFormat.format(now);
        
         String sql = "SELECT RIGHT(ID_Petugas, 3) AS Nomor " + 
                     "FROM petugas " + "WHERE ID_Petugas LIKE 'PT" + no + "%' " +
                     "ORDER BY ID_Petugas DESC " + 
                     "LIMIT 1";
        try(PreparedStatement st = conn.prepareStatement(sql)){
            ResultSet rs = st.executeQuery();
            if(rs.next()){
                int nomor = Integer.parseInt(rs.getString("Nomor")) +1;
                urutan = "PT" + no + String.format("%03d", nomor);
            }else{
                urutan = "PT" + no + "001";
            }
        }catch(SQLException e){
            java.util.logging.Logger.getLogger(FromPetugas.class.getName()).log(Level.SEVERE, null, e);
        }
        return urutan;
    }
    
    private void resetForm() {
       txt_id.setText("");
       txt_nama.setText(""); 
       txt_umur.setText("");
       RB_kelamin.clearSelection();
       cb_pekerjaan.setSelectedIndex(0);
       ta_alamat.setText("");
     
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup RB_kelamin;
    private javax.swing.JRadioButton RB_laki;
    private javax.swing.JRadioButton RB_perempuan;
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_delete;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JTextField cari;
    private javax.swing.JComboBox<String> cb_pekerjaan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel panelAdd;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.JTextArea ta_alamat;
    private javax.swing.JTable tbl_petugas;
    private javax.swing.JTextField txt_id;
    private javax.swing.JTextField txt_nama;
    private javax.swing.JTextField txt_umur;
    // End of variables declaration//GEN-END:variables

    private void showPanel(){
       panelMain.removeAll();
       panelMain.add(new FromPetugas());
       panelMain.repaint();
       panelMain.revalidate();
    }
     public boolean validasiNama(){
        boolean valid = false;
        String id = txt_id.getText();
        String nama = txt_nama.getText();
        
        String sql = "SELECT Nama_Petugas FROM petugas WHERE ID_Petugas!='"+ id +"' AND Nama_Petugas LIKE BINARY '"+ nama +"'";
        try(PreparedStatement pst = conn.prepareStatement(sql)){
            ResultSet rs = pst.executeQuery();
            if(rs.next()){
                JOptionPane.showMessageDialog(this, "Nama Tersebut Sudah Ada\nSilahkan Input Nama Yang Berbeda","Peringatan",JOptionPane.WARNING_MESSAGE);
                 resetForm();
            }else{
                valid = true;
            }
        }catch(Exception e){
            Logger.getLogger(FromSiswa.class.getName()).log(Level.SEVERE,null,e);
        }
        return valid;
    }
    private void insertData() {
        String ID = txt_id.getText();
       String Nama = txt_nama.getText();
       String Umur = txt_umur.getText();
       String gender = "";
       if(RB_laki.isSelected()){
           gender="Laki-Laki";
       }else if(RB_perempuan.isSelected()){
           gender="Perempuan";
       }
       int pekerjaan = cb_pekerjaan.getSelectedIndex(); 
       String alamat = ta_alamat.getText();
       
       
       if(ID.isEmpty() || Nama.isEmpty() || Umur.isEmpty()|| gender.isEmpty() || alamat.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
       if(!validasiNama()){
           return;
       }
       try{
           String sql = "INSERT INTO Petugas values(?,?,?,?,?,?)";
           PreparedStatement st = conn.prepareStatement(sql);
           st.setString(1,txt_id.getText());
           st.setString(2, txt_nama.getText());
           st.setString(3,txt_umur.getText());
           st.setString(4, gender);
           st.setInt(5, pekerjaan);
           st.setString(6, ta_alamat.getText());
           
           st.execute();
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Simpan");
            resetForm();
            getData();
       }catch(Exception e){
           Logger.getLogger(FromPetugas.class.getName()).log(Level.SEVERE,null,e);
       }
    }

    private void dataTabel() {
          panelView.setVisible(true);
          panelAdd.setVisible(true);
          
          int row = tbl_petugas.getSelectedRow();
          jLabel8.setText("Edit Data Petugas");
          
          txt_id.setEnabled(false);
          
          txt_id.setText(tbl_petugas.getValueAt(row, 0).toString());
           txt_nama.setText(tbl_petugas.getValueAt(row, 1).toString());
            txt_umur.setText(tbl_petugas.getValueAt(row, 2).toString());
            String gender = tbl_petugas.getValueAt(row, 3).toString();
            if(gender.equals("Laki - Laki")){
                RB_laki.setSelected(true);
            }else if(gender.equals("Perempuan")){
                RB_perempuan.setSelected(true);
            }
            cb_pekerjaan.setSelectedItem(tbl_petugas.getValueAt(row, 4).toString());
            ta_alamat.setText(tbl_petugas.getValueAt(row, 5).toString());
    }

    
    private void updateData() {
       String ID = txt_id.getText();
       String Nama = txt_nama.getText();
       String Umur = txt_umur.getText();
        String gender = "";
       if(RB_laki.isSelected()){
           gender="Laki-Laki";
       }else if(RB_perempuan.isSelected()){
           gender="Perempuan";
       }
       int pekerjaan = cb_pekerjaan.getSelectedIndex(); 
       String alamat = ta_alamat.getText();
       
       if(ID.isEmpty() || Nama.isEmpty() || Umur.isEmpty()|| gender.isEmpty() || alamat.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
       try{
           String sql = "UPDATE Petugas SET Nama_Petugas=?, Umur=?, Jenis_Kelamin=?, Pekerjaan=?, Alamat=? WHERE ID_Petugas=?";
           PreparedStatement st = conn.prepareStatement(sql);
           st.setString(1, Nama);
           st.setString(2, Umur);
           st.setString(3,gender);
           st.setInt(4, pekerjaan);
           st.setString(5, alamat);
           st.setString(6, ID);
           int rowUpdate = st.executeUpdate();
           if(rowUpdate > 0){
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Update");
            resetForm();
            getData();
            showPanel();
           }
            
       }catch(Exception e){
           Logger.getLogger(FromPetugas.class.getName()).log(Level.SEVERE,null,e);
       }
    }

    private void searchData() {
      DefaultTableModel model = (DefaultTableModel) tbl_petugas.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT * FROM Petugas WHERE ID_Petugas LiKE ? OR Nama_Petugas LIKE ? OR Jenis_Kelamin LIKE ? OR Pekerjaan LIKE ? OR Alamat LIKE ?";
            PreparedStatement st = conn.prepareStatement(sql);
             st.setString(1,"%" + search + "%");
             st.setString(2,"%" + search + "%");
             st.setString(3,"%" + search + "%");
             st.setString(4,"%" + search + "%");
             st.setString(5,"%" + search + "%");
//             st.setString(6,"%" + cari + "%");
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                 String  ID     = rs.getString("ID_Petugas");
                String Nama    = rs.getString("Nama_Petugas");
                String Umur = rs.getString("Umur");
                String JenisKelamin  = rs.getString("Jenis_Kelamin");
                String kerja = rs.getString("Pekerjaan");
                String Alamat = rs.getString("Alamat");
                
                Object[] rowCari = {ID,Nama,Umur,JenisKelamin,kerja,Alamat};
                model.addRow(rowCari);
        }
            rs.close();
            st.close();
       }catch (Exception e){
           Logger.getLogger(FromPetugas.class.getName()).log(Level.SEVERE,null,e);
       }         
    }

    
}
