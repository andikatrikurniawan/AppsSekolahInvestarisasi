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

public class FromGuru extends javax.swing.JPanel {
    private static Connection conn;
    
    public FromGuru() {
        initComponents();
        conn = Koneksi.getConnection();
        this.getData();
    }
private void getData() {
         DefaultTableModel model = (DefaultTableModel) tbl_masukGuru.getModel();
        model.setRowCount(0);
        
        try{
            String sql ="SELECT * FROM tb_guru";
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  ID     = rs.getString("ID_Guru");
                String Nama    = rs.getString("Nama_Guru");
                String Umur = rs.getString("Umur");
                String JenisKelamin  = rs.getString("Jenis_Kelamin");
                String Kode = rs.getString("Wali_Kelas");
                String telepon = rs.getString("Telepon");
                String Alamat = rs.getString("Alamat");
                
                Object[] rowData = {ID,Nama,Umur,JenisKelamin,Kode,telepon,Alamat};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
        }catch(Exception e){
            Logger.getLogger(FromGuru.class.getName()).log(Level.SEVERE,null,e);
        }
        btn_delete.setVisible(false);
        btn_refresh.setVisible(false);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        RB_kelamin = new javax.swing.ButtonGroup();
        panelMain = new javax.swing.JPanel();
        panelGuru = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_masukGuru = new javax.swing.JTable();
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
        cb_kd = new javax.swing.JComboBox<>();
        jLabel25 = new javax.swing.JLabel();
        txt_telepon = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        btn_save = new javax.swing.JButton();
        btn_batal = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(886, 504));
        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(886, 504));
        panelMain.setLayout(new java.awt.CardLayout());

        panelGuru.setBackground(new java.awt.Color(255, 255, 255));
        panelGuru.setPreferredSize(new java.awt.Dimension(886, 504));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/laptop.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Serif", 1, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 255));
        jLabel2.setText("MASTER > GURU");

        tbl_masukGuru.setModel(new javax.swing.table.DefaultTableModel(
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
                "ID Guru", "Nama Guru", "Umur", "Jenis Kelamin", "Wali Kelas", "Telepon", "Alamat"
            }
        ));
        tbl_masukGuru.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_masukGuruMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_masukGuru);

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 255));
        jLabel3.setText("Data Guru");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Guru.png"))); // NOI18N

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

        javax.swing.GroupLayout panelGuruLayout = new javax.swing.GroupLayout(panelGuru);
        panelGuru.setLayout(panelGuruLayout);
        panelGuruLayout.setHorizontalGroup(
            panelGuruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelGuruLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelGuruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 870, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelGuruLayout.createSequentialGroup()
                        .addGroup(panelGuruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(panelGuruLayout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(btn_tambah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelGuruLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn_delete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn_refresh)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelGuruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelGuruLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelGuruLayout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cari, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(20, 20, 20)))
                .addGap(20, 20, 20))
        );
        panelGuruLayout.setVerticalGroup(
            panelGuruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelGuruLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelGuruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelGuruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel4))
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelGuruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelGuruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_tambah, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_delete, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelGuruLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(cari, javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        panelMain.add(panelGuru, "card2");

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(886, 504));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/laptop.png"))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Serif", 1, 10)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(204, 204, 255));
        jLabel7.setText("MASTER > GURU");

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Guru.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 51, 255));
        jLabel8.setText("Tambah Data Guru");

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
        jLabel23.setText("Kode Wali Kelas");

        cb_kd.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Wali Kelas *", "Wali 01A", "Wali 01B", "Wali 01C", "Wali 01D", "Wali 02A", "Wali 02B", "Wali 02C", "Wali 03A", "Wali 03B", "Wali 04A", "Wali 04B", "Wali 05A", "Wali 05B", "Wali 06A", "Wali 06B", "Wali 06C" }));

        jLabel25.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(51, 51, 255));
        jLabel25.setText("Telepon");

        txt_telepon.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_telepon.setForeground(new java.awt.Color(51, 51, 51));
        txt_telepon.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_teleponKeyTyped(evt);
            }
        });

        jLabel10.setBackground(new java.awt.Color(204, 204, 204));
        jLabel10.setFont(new java.awt.Font("Serif", 3, 10)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(153, 153, 153));
        jLabel10.setText("Kode Guru Kelas Wajib Di Isi");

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
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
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
                                            .addComponent(txt_nama, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 270, Short.MAX_VALUE)
                                            .addComponent(txt_umur)
                                            .addComponent(txt_id, javax.swing.GroupLayout.Alignment.LEADING)))
                                    .addGroup(panelAddLayout.createSequentialGroup()
                                        .addComponent(RB_laki)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(RB_perempuan))
                                    .addComponent(jLabel19))
                                .addGap(95, 95, 95)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(btn_save)
                                .addGap(18, 18, 18)
                                .addComponent(btn_batal)))
                        .addGap(20, 20, 20)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(cb_kd, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txt_telepon, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(80, 80, 80))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7)
                        .addGap(20, 20, 20))))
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
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_batal))
                        .addGap(2, 2, 2)))
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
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
                            .addComponent(txt_umur, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cb_kd, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(64, 64, 64)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_telepon, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(164, 164, 164))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(RB_laki)
                                    .addComponent(RB_perempuan))))
                        .addContainerGap(210, Short.MAX_VALUE))))
        );

        panelMain.add(panelAdd, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btn_tambahMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_tambahMouseClicked

    }//GEN-LAST:event_btn_tambahMouseClicked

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
        txt_id.setText(setIDGURU());
    }//GEN-LAST:event_btn_saveActionPerformed

    private void txt_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_idActionPerformed

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_refreshActionPerformed
       panelMain.removeAll();
       panelMain.add(new FromGuru());
       panelMain.repaint();
       panelMain.revalidate();
    }//GEN-LAST:event_btn_refreshActionPerformed

    private void btn_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batalActionPerformed
        panelMain.removeAll();
        panelMain.add(new FromGuru());
        panelMain.repaint();
        panelMain.revalidate();
    }//GEN-LAST:event_btn_batalActionPerformed

    private void tbl_masukGuruMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_masukGuruMouseClicked
      if(btn_tambah.getText().equals("Tambah")){
          btn_tambah.setText("Edit");
          btn_delete.setVisible(true);
          btn_refresh.setVisible(true);
      }
    }//GEN-LAST:event_tbl_masukGuruMouseClicked

    private void btn_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_deleteActionPerformed
      int baris = tbl_masukGuru.getSelectedRow();
      int confirm = JOptionPane.showConfirmDialog(this,"Apakah Anda Yakin Ingin Menghapus Data Ini?","Konfirmasi",JOptionPane.YES_NO_OPTION);
      if(confirm == JOptionPane.YES_NO_OPTION){
          String id = tbl_masukGuru.getValueAt(baris, 0).toString();
         
          try{
              String sql ="DELETE FROM tb_guru WHERE ID_Guru=?";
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

    private void txt_namaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_namaKeyTyped
        if (evt.getKeyChar()== evt.VK_ENTER)txt_umur.requestFocus();
    }//GEN-LAST:event_txt_namaKeyTyped

    private void txt_umurKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_umurKeyTyped
        if (evt.getKeyChar()== evt.VK_ENTER)txt_telepon.requestFocus();
    }//GEN-LAST:event_txt_umurKeyTyped

    private void txt_teleponKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_teleponKeyTyped
         if (evt.getKeyChar()== evt.VK_ENTER)ta_alamat.requestFocus();
    }//GEN-LAST:event_txt_teleponKeyTyped

    private void btn_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambahActionPerformed
        panelMain.removeAll();
        panelMain.add(panelAdd);
      panelMain.repaint();
      panelMain.revalidate();
      
      txt_id.setText(setIDGURU());
      if(btn_tambah.getText().equals("Edit")){
          dataTabel();
          btn_save.setText("Edit");
      }
    }//GEN-LAST:event_btn_tambahActionPerformed

    private void cariKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cariKeyTyped
        searchData();
    }//GEN-LAST:event_cariKeyTyped

    private void cariMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cariMouseClicked
       cari.setText("");
    }//GEN-LAST:event_cariMouseClicked
    private String setIDGURU(){
        String urutan = null;
        Date now = new Date();
        SimpleDateFormat noFormat = new SimpleDateFormat("yyMM");
        String no = noFormat.format(now);
        
        String sql = "SELECT RIGHT(ID_Guru, 3) AS Nomor " + 
                     "FROM tb_guru " + "WHERE ID_Guru LIKE 'GD" + no + "%' " +
                     "ORDER BY ID_Guru DESC " + 
                     "LIMIT 1";
        try(PreparedStatement st = conn.prepareStatement(sql)){
            ResultSet rs = st.executeQuery();
            if(rs.next()){
                int nomor = Integer.parseInt(rs.getString("Nomor")) +1;
                urutan = "GD" + no + String.format("%03d", nomor);
            }else{
                urutan = "GD" + no + "001";
            }
        }catch(SQLException e){
            java.util.logging.Logger.getLogger(FromGuru.class.getName()).log(Level.SEVERE, null, e);
        }
        return urutan;
    }
    
private void resetForm() {
       txt_id.setText("");
       txt_nama.setText(""); 
       txt_umur.setText("");
       RB_kelamin.clearSelection();
       cb_kd.setSelectedIndex(0);
       txt_telepon.setText("");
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
    private javax.swing.JComboBox<String> cb_kd;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel25;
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
    private javax.swing.JPanel panelGuru;
    private javax.swing.JPanel panelMain;
    private javax.swing.JTextArea ta_alamat;
    private javax.swing.JTable tbl_masukGuru;
    private javax.swing.JTextField txt_id;
    private javax.swing.JTextField txt_nama;
    private javax.swing.JTextField txt_telepon;
    private javax.swing.JTextField txt_umur;
    // End of variables declaration//GEN-END:variables

private void showPanel(){
       panelMain.removeAll();
       panelMain.add(new FromGuru());
       panelMain.repaint();
       panelMain.revalidate();
}
public boolean validasiNama(){
        boolean valid = false;
        String id = txt_id.getText();
        String nama = txt_nama.getText();
        
        String sql = "SELECT Nama_Guru FROM tb_guru WHERE ID_Guru!='"+ id +"' AND Nama_Guru LIKE BINARY '"+ nama +"'";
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
       int kode = cb_kd.getSelectedIndex();
       String telepon = txt_telepon.getText();
       String alamat = ta_alamat.getText();
       
       
       if(ID.isEmpty() || Nama.isEmpty() || Umur.isEmpty()|| gender.isEmpty() || telepon.isEmpty()|| alamat.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
        if(!validasiNama()){
           return;
       }
       try{
           String sql = "INSERT INTO tb_guru values(?,?,?,?,?,?,?)";
           PreparedStatement st = conn.prepareStatement(sql);
           st.setString(1,txt_id.getText());
           st.setString(2, txt_nama.getText());
           st.setString(3,txt_umur.getText());
           st.setString(4, gender);
           st.setInt(5, kode);
           st.setString(6, telepon);
           st.setString(7, ta_alamat.getText());
           
           st.execute();
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Simpan");
            resetForm();
            getData();
       }catch(Exception e){
           Logger.getLogger(FromGuru.class.getName()).log(Level.SEVERE,null,e);
       }
}

private void dataTabel() {
          panelGuru.setVisible(true);
          panelAdd.setVisible(true);
          
          int row = tbl_masukGuru.getSelectedRow();
          jLabel8.setText("Edit Data Guru");
          
          txt_id.setEnabled(false);
          
          txt_id.setText(tbl_masukGuru.getValueAt(row, 0).toString());
           txt_nama.setText(tbl_masukGuru.getValueAt(row, 1).toString());
            txt_umur.setText(tbl_masukGuru.getValueAt(row, 2).toString());
            String gender = tbl_masukGuru.getValueAt(row, 3).toString();
            if(gender.equals("Laki - Laki")){
                RB_laki.setSelected(true);
            }else if(gender.equals("Perempuan")){
                RB_perempuan.setSelected(true);
            }
            cb_kd.setSelectedItem(tbl_masukGuru.getValueAt(row, 4).toString());
            txt_telepon.setText(tbl_masukGuru.getValueAt(row, 5).toString());
            ta_alamat.setText(tbl_masukGuru.getValueAt(row, 6).toString());
            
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
       int kode = cb_kd.getSelectedIndex();
       String telepon = txt_telepon.getText();
       String alamat = ta_alamat.getText();
       
       
       if(ID.isEmpty() || Nama.isEmpty() || Umur.isEmpty()|| gender.isEmpty() || telepon.isEmpty()|| alamat.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
       try{
           String sql = "UPDATE tb_guru SET Nama_Guru=?, Umur=?, Jenis_Kelamin=?, Wali_Kelas=? , Telepon=? ,Alamat=? WHERE ID_Guru=?";
           PreparedStatement st = conn.prepareStatement(sql);
           st.setString(1, Nama);
           st.setString(2, Umur);
           st.setString(3,gender);
           st.setInt(4,kode);
           st.setString(5, telepon);
           st.setString(6, alamat);
           st.setString(7, ID);
           int rowUpdate = st.executeUpdate();
           if(rowUpdate > 0){
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Update");
            resetForm();
            getData();
            showPanel();
           }
            
       }catch(Exception e){
           Logger.getLogger(FromGuru.class.getName()).log(Level.SEVERE,null,e);
       }
}

private void searchData() {
      DefaultTableModel model = (DefaultTableModel) tbl_masukGuru.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT * FROM tb_guru WHERE ID_Guru LiKE ? OR Nama_Guru LIKE ? OR Wali_Kelas LIKE ? OR Jenis_Kelamin LIKE ? OR Alamat LIKE ?";
            PreparedStatement st = conn.prepareStatement(sql);
             st.setString(1,"%" + search + "%");
             st.setString(2,"%" + search + "%");
             st.setString(3,"%" + search + "%");
             st.setString(4,"%" + search + "%");
             st.setString(5,"%" + search + "%");
//             st.setString(6,"%" + cari + "%");
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                 String  ID     = rs.getString("ID_Guru");
                String Nama    = rs.getString("Nama_Guru");
                String Umur = rs.getString("Umur");
                String JenisKelamin  = rs.getString("Jenis_Kelamin");
                String Kode = rs.getString("Wali_Kelas");
                String telepon = rs.getString("Telepon");
                String Alamat = rs.getString("Alamat");
                
                Object[] rowCari = {ID,Nama,Umur,JenisKelamin,Kode,telepon,Alamat};
                model.addRow(rowCari);
        }
            rs.close();
            st.close();
       }catch (Exception e){
           Logger.getLogger(FromGuru.class.getName()).log(Level.SEVERE,null,e);
       }         
    }  
}