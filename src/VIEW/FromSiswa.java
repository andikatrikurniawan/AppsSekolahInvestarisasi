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
public class FromSiswa extends javax.swing.JPanel {
    private static Connection conn;
    
public FromSiswa() {
        initComponents();
        conn = Koneksi.getConnection();
        this.getData();
}
private void getData() {
         DefaultTableModel model = (DefaultTableModel) tbl_siswa.getModel();
        model.setRowCount(0);
        
        try{
            String sql ="SELECT * FROM tb_siswa";
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  ID     = rs.getString("ID_Siswa");
                String Nama    = rs.getString("Nama_Siswa");
                String Kls     = rs.getString("Kelas");
                String Umur = rs.getString("Umur");
                String JenisKelamin  = rs.getString("Jenis_Kelamin");
                String TgglLahir = rs.getString("Tanggal_Lahir");
                String Alamat = rs.getString("Alamat");
                
                
                Object[] rowData = {ID,Nama,Kls,Umur,JenisKelamin,TgglLahir,Alamat};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
        }catch(Exception e){
            Logger.getLogger(FromSiswa.class.getName()).log(Level.SEVERE,null,e);
        }
        btn_Delete.setVisible(false);
        btn_Refresh.setVisible(false);
 }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        RB_kelamin = new javax.swing.ButtonGroup();
        dateChooser = new com.raven.datechooser.DateChooser();
        panelMain = new javax.swing.JPanel();
        panelSiswa = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_siswa = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btn_tambah = new javax.swing.JButton();
        btn_Delete = new javax.swing.JButton();
        btn_Refresh = new javax.swing.JButton();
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
        txt_tanggal = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        RB_laki = new javax.swing.JRadioButton();
        RB_perempuan = new javax.swing.JRadioButton();
        jLabel20 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        ta_alamat = new javax.swing.JTextArea();
        jLabel21 = new javax.swing.JLabel();
        btn_date = new javax.swing.JButton();
        txt_umur = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        cb_kelas = new javax.swing.JComboBox<>();
        btn_save = new javax.swing.JButton();
        btn_batal = new javax.swing.JButton();

        dateChooser.setForeground(new java.awt.Color(102, 102, 255));
        dateChooser.setDateFormat("yyyy-MM-dd");
        dateChooser.setTextRefernce(txt_tanggal);

        setPreferredSize(new java.awt.Dimension(886, 504));
        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(886, 504));
        panelMain.setLayout(new java.awt.CardLayout());

        panelSiswa.setBackground(new java.awt.Color(255, 255, 255));
        panelSiswa.setPreferredSize(new java.awt.Dimension(886, 504));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/laptop.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Serif", 1, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 255));
        jLabel2.setText("MASTER > SISWA");

        tbl_siswa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID Siswa", "Nama Siswa", "Kelas", "Umur", "Jenis Kelamin", "Tanggal Lahir", "Alamat"
            }
        ));
        tbl_siswa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_siswaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_siswa);

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 255));
        jLabel3.setText("Data Siswa");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/student.png"))); // NOI18N

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_2.png"))); // NOI18N

        btn_tambah.setBackground(new java.awt.Color(0, 51, 204));
        btn_tambah.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        btn_tambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/tambah.png"))); // NOI18N
        btn_tambah.setText("Tambah");
        btn_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tambahActionPerformed(evt);
            }
        });

        btn_Delete.setBackground(new java.awt.Color(255, 0, 51));
        btn_Delete.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        btn_Delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/delete.png"))); // NOI18N
        btn_Delete.setText("Hapus");
        btn_Delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_DeleteActionPerformed(evt);
            }
        });

        btn_Refresh.setBackground(new java.awt.Color(255, 102, 102));
        btn_Refresh.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        btn_Refresh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reset.png"))); // NOI18N
        btn_Refresh.setText("Refresh");
        btn_Refresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_RefreshActionPerformed(evt);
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

        javax.swing.GroupLayout panelSiswaLayout = new javax.swing.GroupLayout(panelSiswa);
        panelSiswa.setLayout(panelSiswaLayout);
        panelSiswaLayout.setHorizontalGroup(
            panelSiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSiswaLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelSiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 846, Short.MAX_VALUE)
                    .addGroup(panelSiswaLayout.createSequentialGroup()
                        .addGroup(panelSiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelSiswaLayout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(btn_tambah)
                                .addGap(18, 18, 18)
                                .addComponent(btn_Delete)
                                .addGap(18, 18, 18)
                                .addComponent(btn_Refresh)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cari, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelSiswaLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2)))
                        .addGap(20, 20, 20)))
                .addGap(20, 20, 20))
        );
        panelSiswaLayout.setVerticalGroup(
            panelSiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSiswaLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelSiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelSiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel4))
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelSiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelSiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(panelSiswaLayout.createSequentialGroup()
                            .addGap(6, 6, 6)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addComponent(cari))
                    .addComponent(btn_Refresh, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelSiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_tambah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_Delete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );

        panelMain.add(panelSiswa, "card2");

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(886, 504));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/laptop.png"))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Serif", 1, 10)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(204, 204, 255));
        jLabel7.setText("MASTER > SISWA");

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/student.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 51, 255));
        jLabel8.setText("Tambah Data Siswa");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(51, 51, 255));
        jLabel16.setText("ID");

        txt_id.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_id.setForeground(new java.awt.Color(51, 51, 51));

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
        jLabel18.setText("Kelas");

        txt_tanggal.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_tanggal.setForeground(new java.awt.Color(51, 51, 51));
        txt_tanggal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_tanggalActionPerformed(evt);
            }
        });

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

        jLabel21.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(51, 51, 255));
        jLabel21.setText("Tanggal Lahir");

        btn_date.setText("jButton1");
        btn_date.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dateActionPerformed(evt);
            }
        });

        txt_umur.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_umur.setForeground(new java.awt.Color(51, 51, 51));
        txt_umur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_umurKeyTyped(evt);
            }
        });

        jLabel22.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(51, 51, 255));
        jLabel22.setText("Umur");

        cb_kelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Kelas*", "1 A", "1 B", "1 C", "1 D", "2 A", "2 B", "2 C", "3 A", "3 B", "4 A", "4 B", "5 A", "5 B", "6 A", "6 B", "6 C", " " }));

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
        btn_batal.setText("batal");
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
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel8))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(btn_save)
                                .addGap(18, 18, 18)
                                .addComponent(btn_batal)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel21)
                                    .addGroup(panelAddLayout.createSequentialGroup()
                                        .addComponent(txt_tanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btn_date, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelAddLayout.createSequentialGroup()
                                        .addComponent(RB_laki)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(RB_perempuan))
                                    .addComponent(jLabel19))
                                .addGap(101, 101, 101)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel20)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel17)
                                    .addComponent(jLabel16)
                                    .addComponent(jLabel18)
                                    .addComponent(jLabel22, javax.swing.GroupLayout.Alignment.TRAILING))
                                .addGap(18, 18, 18)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txt_id, javax.swing.GroupLayout.DEFAULT_SIZE, 797, Short.MAX_VALUE)
                                        .addComponent(txt_nama))
                                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(cb_kelas, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txt_umur, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 795, Short.MAX_VALUE)))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(20, 20, 20))
        );
        panelAddLayout.setVerticalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_batal))
                        .addGap(10, 10, 10))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(31, 31, 31)))
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_id, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_nama, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(cb_kelas, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_umur, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(7, 7, 7)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(RB_laki)
                            .addComponent(RB_perempuan))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_date, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_tanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(126, Short.MAX_VALUE))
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
      
      txt_id.setText(setIDSISWA());
      if(btn_tambah.getText().equals("Edit")){
          dataTabel();
          btn_save.setText("Edit");
      }

    }//GEN-LAST:event_btn_tambahActionPerformed

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        if(btn_save.getText().equals("Tambah")){
            btn_save.setText("Simpan");
        }else if(btn_save.getText().equals("Simpan")){
            insertData();
        }else if(btn_save.getText().equals("Edit")){
            updateData();
        }
        txt_id.setText(setIDSISWA());
    }//GEN-LAST:event_btn_saveActionPerformed

    private void btn_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batalActionPerformed
       panelMain.removeAll();
       panelMain.add(new FromSiswa());
       panelMain.repaint();
       panelMain.revalidate();
    }//GEN-LAST:event_btn_batalActionPerformed

    private void btn_dateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dateActionPerformed
       dateChooser.showPopup();
    }//GEN-LAST:event_btn_dateActionPerformed

    private void tbl_siswaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_siswaMouseClicked
      if(btn_tambah.getText().equals("Tambah")){
          btn_tambah.setText("Edit");
          btn_Delete.setVisible(true);
          btn_Refresh.setVisible(true);
      }
    }//GEN-LAST:event_tbl_siswaMouseClicked

    private void cariKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cariKeyTyped
        searchData();
    }//GEN-LAST:event_cariKeyTyped

    private void cariMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cariMouseClicked
        cari.setText("");
    }//GEN-LAST:event_cariMouseClicked

    private void txt_namaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_namaKeyTyped
       if (evt.getKeyChar()== evt.VK_ENTER)txt_umur.requestFocus();
    }//GEN-LAST:event_txt_namaKeyTyped

    private void txt_tanggalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_tanggalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_tanggalActionPerformed

    private void txt_umurKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_umurKeyTyped
         if (evt.getKeyChar()== evt.VK_ENTER)ta_alamat.requestFocus();
    }//GEN-LAST:event_txt_umurKeyTyped

    private void btn_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambah1ActionPerformed
        
    }//GEN-LAST:event_btn_tambah1ActionPerformed

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambah2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_tambah2ActionPerformed

    private void btn_DeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_DeleteActionPerformed
       int baris = tbl_siswa.getSelectedRow();
      int confirm = JOptionPane.showConfirmDialog(this,"Apakah Anda Yakin Ingin Menghapus Data Ini?","Konfirmasi",JOptionPane.YES_NO_OPTION);
      if(confirm == JOptionPane.YES_NO_OPTION){
          String id = tbl_siswa.getValueAt(baris, 0).toString();
         
          try{
              String sql ="DELETE FROM tb_siswa WHERE ID_Siswa=?";
              PreparedStatement st = conn.prepareStatement(sql);
              st.setString(1,id);
              
              int rowDelete = st.executeUpdate();
              if(rowDelete > 0){
                  JOptionPane.showMessageDialog(this,"Data Berhasil Di hapus ");
                  resetForm();
                  getData();
                }else{
                  JOptionPane.showMessageDialog(this,"Data Gagal Di hapus ");
              }
          }catch(Exception e){
                 JOptionPane.showMessageDialog(this, e.getMessage());
          }
        }else{
          btn_Delete.setVisible(true);
          btn_Refresh.setVisible(true);
      }
    }//GEN-LAST:event_btn_DeleteActionPerformed

    private void btn_RefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_RefreshActionPerformed
       panelMain.removeAll();
       panelMain.add(new FromSiswa());
       panelMain.repaint();
       panelMain.revalidate();
    }//GEN-LAST:event_btn_RefreshActionPerformed
    private String setIDSISWA(){
        String urutan = null;
        Date now = new Date();
        SimpleDateFormat noFormat = new SimpleDateFormat("yyMM");
        String no = noFormat.format(now);
        
        String sql = "SELECT RIGHT(ID_Siswa, 3) AS Nomor " + 
                     "FROM tb_siswa " + "WHERE ID_Siswa LIKE 'SD" + no + "%' " +
                     "ORDER BY ID_Siswa DESC " + 
                     "LIMIT 1";
        try(PreparedStatement st = conn.prepareStatement(sql)){
            ResultSet rs = st.executeQuery();
            if(rs.next()){
                int nomor = Integer.parseInt(rs.getString("Nomor")) +1;
                urutan = "SD" + no + String.format("%03d", nomor);
            }else{
                urutan = "SD" + no + "001";
            }
        }catch(SQLException e){
            java.util.logging.Logger.getLogger(FromSiswa.class.getName()).log(Level.SEVERE, null, e);
        }
        return urutan;
    }
    
    private void resetForm() {
       txt_id.setText("");
       txt_nama.setText(""); 
       cb_kelas.setSelectedIndex(0);
       txt_umur.setText("");
       RB_kelamin.clearSelection();
       txt_tanggal.setText("");
       ta_alamat.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup RB_kelamin;
    private javax.swing.JRadioButton RB_laki;
    private javax.swing.JRadioButton RB_perempuan;
    private javax.swing.JButton btn_Delete;
    private javax.swing.JButton btn_Refresh;
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_date;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JTextField cari;
    private javax.swing.JComboBox<String> cb_kelas;
    private com.raven.datechooser.DateChooser dateChooser;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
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
    private javax.swing.JPanel panelSiswa;
    private javax.swing.JTextArea ta_alamat;
    private javax.swing.JTable tbl_siswa;
    private javax.swing.JTextField txt_id;
    private javax.swing.JTextField txt_nama;
    private javax.swing.JTextField txt_tanggal;
    private javax.swing.JTextField txt_umur;
    // End of variables declaration//GEN-END:variables

private void showPanel(){
       panelMain.removeAll();
       panelMain.add(new FromSiswa());
       panelMain.repaint();
       panelMain.revalidate();
}
public boolean validasiNama(){
        boolean valid = false;
        String id = txt_id.getText();
        String nama = txt_nama.getText();
        
        String sql = "SELECT Nama_Siswa FROM tb_siswa WHERE ID_Siswa!='"+ id +"' AND Nama_Siswa LIKE BINARY '"+ nama +"'";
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
      int Kls = cb_kelas.getSelectedIndex();
       String Umur = txt_umur.getText();
       String gender = "";
       if(RB_laki.isSelected()){
           gender="Laki-Laki";
       }else if(RB_perempuan.isSelected()){
           gender="Perempuan";
       }
       String alamat = ta_alamat.getText();
       String tggl_lahir = txt_tanggal.getText();
       
       if(ID.isEmpty() || Nama.isEmpty() || Umur.isEmpty()|| gender.isEmpty() || alamat.isEmpty() || tggl_lahir.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
       if(!validasiNama()){
           return;
       }
       try{
           String sql = "INSERT INTO tb_siswa values(?,?,?,?,?,?,?)";
           PreparedStatement st = conn.prepareStatement(sql);
           st.setString(1,txt_id.getText());
           st.setString(2, txt_nama.getText());
           st.setInt(3,Kls);
           st.setString(4,txt_umur.getText());
           st.setString(5, gender);
           st.setString(6,txt_tanggal.getText());
           st.setString(7, ta_alamat.getText());
           st.execute();
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Simpan");
            resetForm();
            getData();
       }catch(Exception e){
           Logger.getLogger(FromSiswa.class.getName()).log(Level.SEVERE,null,e);
       }
}
private void dataTabel() {
          panelSiswa.setVisible(true);
          panelAdd.setVisible(true);
          
          int row = tbl_siswa.getSelectedRow();
          jLabel8.setText("Edit Data Siswa");
          
          txt_id.setEnabled(false);
          
          txt_id.setText(tbl_siswa.getValueAt(row, 0).toString());
           txt_nama.setText(tbl_siswa.getValueAt(row, 1).toString());
            cb_kelas.setSelectedItem(tbl_siswa.getValueAt(row, 2).toString());
            txt_umur.setText(tbl_siswa.getValueAt(row, 3).toString());
            String gender = tbl_siswa.getValueAt(row, 4).toString();
            if(gender.equals("Laki - Laki")){
                RB_laki.setSelected(true);
            }else if(gender.equals("Perempuan")){
                RB_perempuan.setSelected(true);
            }
            txt_tanggal.setText(tbl_siswa.getValueAt(row, 5).toString());
            ta_alamat.setText(tbl_siswa.getValueAt(row, 6).toString());
}
    
private void updateData() {
       String ID = txt_id.getText();
       String Nama = txt_nama.getText();
       int Kls = cb_kelas.getSelectedIndex();
       String Umur = txt_umur.getText();
       String gender = "";
       if(RB_laki.isSelected()){
           gender="Laki-Laki";
       }else if(RB_perempuan.isSelected()){
           gender="Perempuan";
       }
       String tggl_lahir = txt_tanggal.getText();
       String alamat = ta_alamat.getText();
       
       
       if(ID.isEmpty() || Nama.isEmpty() || Umur.isEmpty()|| gender.isEmpty() || alamat.isEmpty() || tggl_lahir.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
       try{
           String sql = "UPDATE tb_siswa SET Nama_Siswa=?, Kelas=? ,Umur=?, Jenis_Kelamin=?, Tanggal_Lahir=? ,Alamat=? WHERE ID_Siswa=?";
           PreparedStatement st = conn.prepareStatement(sql);
           st.setString(1, Nama);
           st.setInt(2, Kls);
           st.setString(3, Umur);
           st.setString(4,gender);
           st.setString(5, tggl_lahir );
           st.setString(6,alamat);
           st.setString(7, ID);
           int rowUpdate = st.executeUpdate();
           if(rowUpdate > 0){
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Update");
            resetForm();
            getData();
            showPanel();
           }
            
       }catch(Exception e){
           Logger.getLogger(FromSiswa.class.getName()).log(Level.SEVERE,null,e);
       }
}
private void searchData() {
      DefaultTableModel model = (DefaultTableModel) tbl_siswa.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT * FROM tb_siswa WHERE ID_Siswa LiKE ? OR Nama_Siswa LIKE ? OR Kelas LIKE ? OR Umur LIKE ? "
                         + "OR Jenis_Kelamin LIKE ? OR Alamat LIKE ?";
            PreparedStatement st = conn.prepareStatement(sql);
             st.setString(1,"%" + search + "%");
             st.setString(2,"%" + search + "%");
             st.setString(3,"%" + search + "%");
             st.setString(4,"%" + search + "%");
             st.setString(4,"%" + search + "%");
             st.setString(5,"%" + search + "%");
             st.setString(6,"%" + search + "%");
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String ID = rs.getString("ID_Siswa");
                String nama = rs.getString("Nama_Siswa");
                String Kls = rs.getString("Kelas");
                String umur = rs.getString("Umur");
                String gender = rs.getString("Jenis_Kelamin");
                String tggl_lahir = rs.getString("Tanggal_Lahir");
                String alamat  = rs.getString("Alamat");
                
                Object[] rowCari = {ID,nama,Kls,umur,gender,tggl_lahir,alamat};
                model.addRow(rowCari);
        }
            rs.close();
            st.close();
       }catch (Exception e){
           Logger.getLogger(FromSiswa.class.getName()).log(Level.SEVERE,null,e);
       }         
    }  
}