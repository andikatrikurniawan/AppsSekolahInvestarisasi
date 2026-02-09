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
public class FromPeminjaman extends javax.swing.JPanel {
    private static Connection conn;
    private String userID;
    
    public FromPeminjaman(String userID) {
        initComponents();
        this.userID = userID;
        conn = Koneksi.getConnection();
        setTableModel();
        setTableModelSementara();
        setTableModelDetail();
        loadData();
        loadDataSementara();
    }
    private void loadData(){
        int page = 1; // misalnya halaman pertama
        int entriesPerPage = 1000;
        int startIndex = (page - 1) * entriesPerPage;
        getData(startIndex, entriesPerPage,(DefaultTableModel) tbl_peminjaman.getModel());
        panelDetail.setVisible(false);
    }
    private void loadDataSementara(){
        getDataSementara((DefaultTableModel)tbl_sementara.getModel());
        btn_Delete.setVisible(false);
        btn_Batal1.setVisible(false);
    }
     private void setTableModelDetail(){
         DefaultTableModel model = (DefaultTableModel) tbl_detailPeminjaman.getModel();
         model.addColumn("ID Peminjaman");
         model.addColumn("Kode Barang");
         model.addColumn("Nama Barang");
         model.addColumn("Jumlah Pinjam");
         model.addColumn("Status Peminjaman");
    }
    private void setTableModel(){
         DefaultTableModel model = (DefaultTableModel) tbl_peminjaman.getModel();
         model.addColumn("ID Peminjaman");
         model.addColumn("Tanggal Pinjam");
         model.addColumn("Tanggal Kembali");
         model.addColumn("Total Pinjam");
         model.addColumn("Anggota");
         model.addColumn("Karyawan");
    }
    private void  getDataDetail(DefaultTableModel model, String id) {
    model.setRowCount(0);

    try {
        String sql = "SELECT pmd.ID_Peminjaman, kd.Kode_Barang, kd.Nama_Barang, pmd.Jumlah_Pinjam, pmd.Status_Peminjaman " +
             "FROM detail_peminjaman pmd " +
             "INNER JOIN tb_barang kd ON kd.Kode_Barang = pmd.Kode_Barang " +
             "WHERE pmd.ID_Peminjaman = ? " +
             "ORDER BY pmd.ID_Peminjaman ASC";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, id);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                String ID = rs.getString("ID_Peminjaman");
                String kd = rs.getString("Kode_Barang");
                String nama = rs.getString("Nama_Barang");
                String jumlah = rs.getString("Jumlah_Pinjam");
                String status = rs.getString("Status_Peminjaman");

                Object[] rowData = {ID, kd, nama, jumlah, status};
                model.addRow(rowData);
            }
        }

    } catch (Exception e) {
        Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE, null, e);
    }
}
   private void getData(int startIndex, int entriesPage, DefaultTableModel model) {
    model.setRowCount(0);

    try {
        String sql = "SELECT pm.ID_Peminjaman, pm.Tanggal_Peminjaman, pm.Tanggal_Pengembalian, pm.Total_Pinjam, " +
                     "sws.Nama_Siswa, grd.Nama_Guru, ptg.Nama_Petugas, usr.Nama_User " +
                     "FROM peminjaman pm " +
                     "LEFT JOIN tb_siswa sws ON sws.ID_Siswa = pm.ID " +
                     "LEFT JOIN tb_guru grd ON grd.ID_Guru = pm.ID " +
                     "LEFT JOIN petugas ptg ON ptg.ID_Petugas = pm.ID " +
                     "LEFT JOIN login usr ON usr.ID_User = pm.ID_User " +
                     "LIMIT ?, ?";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, startIndex);
            st.setInt(2, entriesPage);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                String id = rs.getString("ID_Peminjaman");
                String tglPinjam = rs.getString("Tanggal_Peminjaman");
                String tglKembali = rs.getString("Tanggal_Pengembalian");
                String total = rs.getString("Total_Pinjam");

                // Ambil data anggota: Siswa > Guru > Petugas
                String anggota = rs.getString("Nama_Siswa");
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Guru");
                }
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Petugas");
                }

                String karyawan = rs.getString("Nama_User");

                Object[] rowData = {id, tglPinjam, tglKembali, total, anggota,karyawan};
                model.addRow(rowData);
            }
        }
    } catch (Exception e) {
        Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE, null, e);
    }
}


    private void setTableModelSementara(){
         DefaultTableModel model = (DefaultTableModel) tbl_sementara.getModel();
         model.addColumn("Kode Barang");
         model.addColumn("Nama Barang");
         model.addColumn("Merek");
         model.addColumn("Kondisi");
         model.addColumn("Jumlah Pinjam");
    }
      private void getDataSementara(DefaultTableModel model) {
        model.setRowCount(0);
        
        try{
            String sql ="SELECT * FROM sementara";
           try (PreparedStatement st = conn.prepareStatement(sql)){
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  IdBarang     = rs.getString("Kode_Barang");
                String  nama         = rs.getString("Nama_Barang");
                String  merek        = rs.getString("Merek");
                String  kondisi      = rs.getString("Kondisi");
                String  jumlah       = rs.getString("Jumlah_Pinjam");
                
                Object[] rowData = {IdBarang,nama,merek,kondisi,jumlah};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
           }
        }catch(Exception e){
            Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
        }
    }
     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dateChooserPinjam = new com.raven.datechooser.DateChooser();
        dateChooserKembali = new com.raven.datechooser.DateChooser();
        panelMain = new javax.swing.JPanel();
        panelView = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_peminjaman = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        panelDetail = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbl_detailPeminjaman = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        btnCloseDetail = new javax.swing.JButton();
        cari = new javax.swing.JTextField();
        btn_tambah = new javax.swing.JButton();
        btn_refresh = new javax.swing.JButton();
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
        txt_kelamin = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        txt_idpinjam = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        pinjam_tggl = new javax.swing.JTextField();
        kembali_tggl = new javax.swing.JTextField();
        btn_tgglPinjam = new javax.swing.JButton();
        btn_tgglKembali = new javax.swing.JButton();
        jLabel24 = new javax.swing.JLabel();
        txt_alamat = new javax.swing.JTextField();
        btn_anggota = new javax.swing.JButton();
        txt_kdBarang = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        txt_namaBarang = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        txt_merek = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        txt_kondisi = new javax.swing.JTextField();
        btn_barang = new javax.swing.JButton();
        jLabel29 = new javax.swing.JLabel();
        txt_jumlah = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        lbTotal = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_sementara = new javax.swing.JTable();
        btn_save = new javax.swing.JButton();
        btn_batal = new javax.swing.JButton();
        btn_Update = new javax.swing.JButton();
        btn_Delete = new javax.swing.JButton();
        btn_Batal1 = new javax.swing.JButton();

        dateChooserPinjam.setDateFormat("yyyy-MM-dd");
        dateChooserPinjam.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        dateChooserPinjam.setTextRefernce(pinjam_tggl);

        dateChooserKembali.setDateFormat("yyyy-MM-dd");
        dateChooserKembali.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        dateChooserKembali.setTextRefernce(kembali_tggl);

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
        jLabel2.setText("TRANSAKSI > PEMINJAMAN");

        tbl_peminjaman.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbl_peminjaman.setRowHeight(20);
        tbl_peminjaman.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_peminjamanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_peminjaman);

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setText("Data Peminjaman Barang");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/peminjaman.png"))); // NOI18N

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_2.png"))); // NOI18N

        panelDetail.setBackground(new java.awt.Color(204, 204, 204));

        tbl_detailPeminjaman.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbl_detailPeminjaman.setRowHeight(20);
        jScrollPane3.setViewportView(tbl_detailPeminjaman);

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/peminjaman.png"))); // NOI18N

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel11.setText("Data Detail Peminjaman Barang");

        btnCloseDetail.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_3.png"))); // NOI18N
        btnCloseDetail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseDetailActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelDetailLayout = new javax.swing.GroupLayout(panelDetail);
        panelDetail.setLayout(panelDetailLayout);
        panelDetailLayout.setHorizontalGroup(
            panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDetailLayout.createSequentialGroup()
                .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelDetailLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCloseDetail, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panelDetailLayout.setVerticalGroup(
            panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDetailLayout.createSequentialGroup()
                .addGap(0, 11, Short.MAX_VALUE)
                .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(btnCloseDetail, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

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

        btn_tambah.setBackground(new java.awt.Color(51, 255, 0));
        btn_tambah.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_tambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/tambah.png"))); // NOI18N
        btn_tambah.setText("Tambah");
        btn_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tambahActionPerformed(evt);
            }
        });

        btn_refresh.setBackground(new java.awt.Color(255, 153, 153));
        btn_refresh.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_refresh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reset.png"))); // NOI18N
        btn_refresh.setText("Refresh");
        btn_refresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_refreshActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelViewLayout = new javax.swing.GroupLayout(panelView);
        panelView.setLayout(panelViewLayout);
        panelViewLayout.setHorizontalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelViewLayout.createSequentialGroup()
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2))
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(btn_tambah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn_refresh)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel5)
                        .addGap(175, 175, 175)))
                .addGap(20, 20, 20))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelViewLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(cari, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 854, Short.MAX_VALUE)
                    .addComponent(panelDetail, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(22, 22, 22))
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
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cari))
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_tambah, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 121, Short.MAX_VALUE)
                .addGap(13, 13, 13)
                .addComponent(panelDetail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        panelMain.add(panelView, "card2");

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(886, 504));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/laptop.png"))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Serif", 1, 10)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(204, 204, 255));
        jLabel7.setText("TRANSAKSI > PEMINJAMAN");

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/tambah.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel8.setText("Tambah Data Peminjaman Barang");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel16.setText("ID");

        txt_id.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_id.setForeground(new java.awt.Color(51, 51, 51));

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel17.setText("Nama");

        txt_nama.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_nama.setForeground(new java.awt.Color(51, 51, 51));

        jLabel18.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel18.setText("Jenis Kelamin");

        txt_kelamin.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_kelamin.setForeground(new java.awt.Color(51, 51, 51));

        jPanel1.setBackground(new java.awt.Color(51, 255, 0));

        jLabel19.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel19.setText("ID Pinjaman");

        txt_idpinjam.setFont(new java.awt.Font("SansSerif", 3, 12)); // NOI18N
        txt_idpinjam.setForeground(new java.awt.Color(51, 51, 51));
        txt_idpinjam.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel20.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel20.setText("Tanggal Pinjam");

        jLabel23.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel23.setText("Tanggal Kembali");

        pinjam_tggl.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        pinjam_tggl.setForeground(new java.awt.Color(51, 51, 51));
        pinjam_tggl.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        kembali_tggl.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        kembali_tggl.setForeground(new java.awt.Color(51, 51, 51));
        kembali_tggl.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btn_tgglPinjam.setText("jButton1");
        btn_tgglPinjam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tgglPinjamActionPerformed(evt);
            }
        });

        btn_tgglKembali.setText("jButton1");
        btn_tgglKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tgglKembaliActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel19)
                .addGap(10, 10, 10)
                .addComponent(txt_idpinjam, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jLabel20)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pinjam_tggl, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_tgglPinjam, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jLabel23)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(kembali_tggl, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_tgglKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_idpinjam, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pinjam_tggl, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kembali_tggl, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_tgglPinjam, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_tgglKembali))
                .addContainerGap())
        );

        jLabel24.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel24.setText("Alamat");

        txt_alamat.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_alamat.setForeground(new java.awt.Color(51, 51, 51));

        btn_anggota.setText("jButton1");
        btn_anggota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_anggotaActionPerformed(evt);
            }
        });

        txt_kdBarang.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_kdBarang.setForeground(new java.awt.Color(51, 51, 51));

        jLabel25.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel25.setText("Kode Barang");

        jLabel26.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel26.setText("Nama Barang");

        txt_namaBarang.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_namaBarang.setForeground(new java.awt.Color(51, 51, 51));

        jLabel27.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel27.setText("Merek");

        txt_merek.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_merek.setForeground(new java.awt.Color(51, 51, 51));

        jLabel28.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel28.setText("Kondisi");

        txt_kondisi.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_kondisi.setForeground(new java.awt.Color(51, 51, 51));

        btn_barang.setText("jButton1");
        btn_barang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_barangActionPerformed(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel29.setText("Jumlah Pinjam");

        txt_jumlah.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_jumlah.setForeground(new java.awt.Color(51, 51, 51));
        txt_jumlah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_jumlahActionPerformed(evt);
            }
        });

        jLabel30.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel30.setText("Total Pinjam");

        lbTotal.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        lbTotal.setText("TOTAL");

        tbl_sementara.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbl_sementara.setRowHeight(40);
        tbl_sementara.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_sementaraMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbl_sementara);

        btn_save.setBackground(new java.awt.Color(0, 51, 255));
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
        btn_batal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reset.png"))); // NOI18N
        btn_batal.setText("Batal");
        btn_batal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_batalActionPerformed(evt);
            }
        });

        btn_Update.setBackground(new java.awt.Color(0, 51, 255));
        btn_Update.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_Update.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/tambah.png"))); // NOI18N
        btn_Update.setText("Tambah");
        btn_Update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_UpdateActionPerformed(evt);
            }
        });

        btn_Delete.setBackground(new java.awt.Color(255, 0, 51));
        btn_Delete.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_Delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/delete.png"))); // NOI18N
        btn_Delete.setText("Hapus");
        btn_Delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_DeleteActionPerformed(evt);
            }
        });

        btn_Batal1.setBackground(new java.awt.Color(255, 102, 102));
        btn_Batal1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_Batal1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_3.png"))); // NOI18N
        btn_Batal1.setText("Batal");
        btn_Batal1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Batal1ActionPerformed(evt);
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
                        .addComponent(btn_Update, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn_Delete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn_Batal1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel7))
                            .addComponent(jScrollPane2))
                        .addGap(20, 20, 20))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(btn_save)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btn_batal))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel24, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                                        .addGap(20, 20, 20)
                                        .addComponent(txt_kelamin, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelAddLayout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txt_alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txt_id, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txt_nama, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(21, 21, 21)
                                .addComponent(btn_anggota, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel27, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel28, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(panelAddLayout.createSequentialGroup()
                                        .addGap(20, 20, 20)
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(txt_namaBarang, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txt_kdBarang, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txt_merek, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(panelAddLayout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addComponent(txt_kondisi, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(10, 10, 10)
                                .addComponent(btn_barang, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel30)
                                    .addComponent(lbTotal)
                                    .addComponent(jLabel29)
                                    .addComponent(txt_jumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap(20, Short.MAX_VALUE))))
        );
        panelAddLayout.setVerticalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_batal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(6, 6, 6)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txt_id, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btn_anggota, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_nama, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_kelamin, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addComponent(btn_Delete, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btn_Update, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btn_Batal1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(2, 2, 2))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(btn_barang, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txt_kdBarang, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_namaBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txt_jumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel27, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                                    .addComponent(txt_merek))
                                .addGap(10, 10, 10)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txt_kondisi)
                                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10)
                                .addComponent(lbTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 144, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        panelMain.add(panelAdd, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btn_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambahActionPerformed
      panelMain.removeAll();
      panelMain.add(panelAdd);
      panelMain.repaint();
      panelMain.revalidate();
      
      txt_idpinjam.setText(setIDPeminjaman());
      txt_idpinjam.setEnabled(false);
      btn_Update.setText("Tambah");

    }//GEN-LAST:event_btn_tambahActionPerformed

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        if(btn_save.getText().equals("Tambah")){
            btn_save.setText("Simpan");
        }else if(btn_save.getText().equals("Simpan")){
            insertData();
            insertDataDetail();
            deleteDataSementara();
            resetFromAnggota();
            loadData();
            showPanel();
            
        }else if(btn_save.getText().equals("Edit")){
            updateData();
            resetFromAnggota();
            loadData();
            showPanel();
        }
        txt_idpinjam.setText(setIDPeminjaman());
        
    }//GEN-LAST:event_btn_saveActionPerformed

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_refreshActionPerformed
       panelMain.removeAll();
       panelMain.add(new FromPeminjaman(userID));
       panelMain.repaint();
       panelMain.revalidate();
    }//GEN-LAST:event_btn_refreshActionPerformed

    private void btn_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batalActionPerformed
       panelMain.removeAll();
       panelMain.add(new FromPeminjaman(userID));
       panelMain.repaint();
       panelMain.revalidate();
    }//GEN-LAST:event_btn_batalActionPerformed

    private void tbl_sementaraMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_sementaraMouseClicked
        btn_Update.setText("Edit");
        btn_Delete.setVisible(true);
        btn_Batal1.setVisible(true);
        dataTabelSementara();
        
    }//GEN-LAST:event_tbl_sementaraMouseClicked

    private void btn_tgglPinjamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tgglPinjamActionPerformed
        dateChooserPinjam.showPopup();
    }//GEN-LAST:event_btn_tgglPinjamActionPerformed

    private void btn_tgglKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tgglKembaliActionPerformed
        dateChooserKembali.showPopup();
    }//GEN-LAST:event_btn_tgglKembaliActionPerformed

    private void btn_anggotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_anggotaActionPerformed
       pilihData();
    }//GEN-LAST:event_btn_anggotaActionPerformed

    private void btn_barangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_barangActionPerformed
       setMenuBarang();
    }//GEN-LAST:event_btn_barangActionPerformed

    private void txt_jumlahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_jumlahActionPerformed
       if(btn_Update.getText().equals("Tambah")){
           insertDataSementara();
       }else if (btn_Update.getText().equals("Edit")){
           updateData();
       }
    }//GEN-LAST:event_txt_jumlahActionPerformed

    private void tbl_peminjamanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_peminjamanMouseClicked
       panelDetail.setVisible(true);
       int row = tbl_peminjaman.getSelectedRow();
       String id = tbl_peminjaman.getValueAt(row, 0).toString();
       getDataDetail((DefaultTableModel) tbl_detailPeminjaman.getModel(), id);
    }//GEN-LAST:event_tbl_peminjamanMouseClicked

    private void btnCloseDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseDetailActionPerformed
        showPanel();
        loadData();
    }//GEN-LAST:event_btnCloseDetailActionPerformed

    private void btn_updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_save1ActionPerformed
        
    }//GEN-LAST:event_btn_save1ActionPerformed

    private void btn_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_update1ActionPerformed
       
    }//GEN-LAST:event_btn_update1ActionPerformed

    private void btn_batal1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batallActionPerformed
        
    }//GEN-LAST:event_btn_batallActionPerformed

    private void btn_UpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_UpdateActionPerformed
        if(btn_Update.getText().equals("Tambah")){
            insertDataSementara();
        }else if(btn_Update.getText().equals("Edit")){
            updateData();
        }
        txt_idpinjam.setText(setIDPeminjaman());
    }//GEN-LAST:event_btn_UpdateActionPerformed

    private void btn_DeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_DeleteActionPerformed
        delete();
    }//GEN-LAST:event_btn_DeleteActionPerformed

    private void btn_Batal1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Batal1ActionPerformed
        loadDataSementara();
        resetFromBarang();
        btn_Update.setText("Tambah");
        btn_barang.setEnabled(true);
    }//GEN-LAST:event_btn_Batal1ActionPerformed

    private void cariMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cariMouseClicked
        cari.setText("");
    }//GEN-LAST:event_cariMouseClicked

    private void cariKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cariKeyTyped
        searchData();
    }//GEN-LAST:event_cariKeyTyped
    private String setIDPeminjaman(){
        String urutan = null;
        Date now = new Date();
        SimpleDateFormat noFormat = new SimpleDateFormat("yyMM");
        String no = noFormat.format(now);
        
         String sql = "SELECT RIGHT(ID_Peminjaman, 3) AS Nomor " + 
                     "FROM peminjaman " + "WHERE ID_Peminjaman LIKE 'PM" + no + "%' " +
                     "ORDER BY ID_Peminjaman DESC " + 
                     "LIMIT 1";
        try(PreparedStatement st = conn.prepareStatement(sql)){
            ResultSet rs = st.executeQuery();
            if(rs.next()){
                int nomor = Integer.parseInt(rs.getString("Nomor")) +1;
                urutan = "PM" + no + String.format("%03d", nomor);
            }else{
                urutan = "PM" + no + "001";
            }
        }catch(SQLException e){
            java.util.logging.Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE, null, e);
        }
        return urutan;
    }
    
    private void resetFromAnggota() {
       txt_id.setText("");
       txt_nama.setText(""); 
       txt_kelamin.setText("");
       txt_alamat.setText("");
    }
    private void resetFromBarang(){
        txt_kdBarang.setText("");
        txt_namaBarang.setText("");
        txt_merek.setText("");
        txt_kondisi.setText("");
        txt_jumlah.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCloseDetail;
    private javax.swing.JButton btn_Batal1;
    private javax.swing.JButton btn_Delete;
    private javax.swing.JButton btn_Update;
    private javax.swing.JButton btn_anggota;
    private javax.swing.JButton btn_barang;
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JButton btn_tgglKembali;
    private javax.swing.JButton btn_tgglPinjam;
    private javax.swing.JTextField cari;
    private com.raven.datechooser.DateChooser dateChooserKembali;
    private com.raven.datechooser.DateChooser dateChooserPinjam;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField kembali_tggl;
    private javax.swing.JLabel lbTotal;
    private javax.swing.JPanel panelAdd;
    private javax.swing.JPanel panelDetail;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.JTextField pinjam_tggl;
    private javax.swing.JTable tbl_detailPeminjaman;
    private javax.swing.JTable tbl_peminjaman;
    private javax.swing.JTable tbl_sementara;
    private javax.swing.JTextField txt_alamat;
    private javax.swing.JTextField txt_id;
    private javax.swing.JTextField txt_idpinjam;
    private javax.swing.JTextField txt_jumlah;
    private javax.swing.JTextField txt_kdBarang;
    private javax.swing.JTextField txt_kelamin;
    private javax.swing.JTextField txt_kondisi;
    private javax.swing.JTextField txt_merek;
    private javax.swing.JTextField txt_nama;
    private javax.swing.JTextField txt_namaBarang;
    // End of variables declaration//GEN-END:variables

    private void showPanel(){
       panelMain.removeAll();
       panelMain.add(new FromPeminjaman(userID));
       panelMain.repaint();
       panelMain.revalidate();
    }
    private boolean cekStok(String KdBarang, int jumlahPinjam){
        try{
            String cekSql = "SELECT Stok FROM tb_barang WHERE Kode_Barang=? ";
            try(PreparedStatement st = conn.prepareStatement(cekSql)){
                st.setString(1, KdBarang);
                ResultSet rs = st.executeQuery();
                if(rs.next()){
                    int stokTersedia = rs.getInt("Stok");
                    return jumlahPinjam <= stokTersedia;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }   
            
        return false;
    }
    private void insertDataSementara() {
       String kode = txt_kdBarang.getText();
       String barang = txt_namaBarang.getText();
       String merek = txt_merek.getText();
       String kondisi = txt_kondisi.getText();
       int jumlahPinjam = Integer.parseInt(txt_jumlah.getText());
       String statusPinjam = "sedang dipinjam";
       
       if(kode.isEmpty() || barang.isEmpty() || merek.isEmpty() || kondisi.isEmpty()|| statusPinjam.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
       if(!cekStok(kode, jumlahPinjam)){
           JOptionPane.showMessageDialog(this, "Stok Barang Tidak Tersedia !","Perigantan",JOptionPane.ERROR_MESSAGE);
           return;
       }
       
        try{
           String sql = "INSERT INTO sementara (Kode_Barang, Nama_Barang, Merek, Kondisi, Jumlah_Pinjam, Status_Pinjam)values(?,?,?,?,?,?)";
           try(PreparedStatement st = conn.prepareStatement(sql)){
           st.setString(1,kode);
           st.setString(2, barang);
           st.setString(3, merek);
           st.setString(4, kondisi);
           st.setInt   (5, jumlahPinjam);
           st.setString(6, statusPinjam);
           
           st.executeUpdate();
           
           int totalPinjam = getTotalPinjam();
           lbTotal.setText(String.valueOf(totalPinjam));
           loadDataSementara();
           
           if(JOptionPane.showConfirmDialog(this, "Mau Tambah Barang?","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
               resetFromBarang();
               btn_barang.requestFocus();
           }else{
               resetFromBarang();
               btn_save.requestFocus();
           }
           }
       }catch(Exception e){
           Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
       }
    }
    
    private void insertData() {
        String IDpinjam = txt_idpinjam.getText();
       String pinjam = pinjam_tggl.getText();
       String kembali = kembali_tggl.getText();
       String total = lbTotal.getText();
       String id = txt_id.getText();
      if(IDpinjam.isEmpty() || pinjam.isEmpty() || kembali.isEmpty()|| total.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
       // Validasi total harus angka
    try {
        Integer.parseInt(total); // cek apakah 'total' benar-benar angka
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Total Pinjam harus berupa angka!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }
       try{
           String sql = "INSERT INTO peminjaman (ID_Peminjaman, Tanggal_Peminjaman, "
                   + "Tanggal_Pengembalian, Total_Pinjam, ID, ID_User) values(?,?,?,?,?,?)";
         try(PreparedStatement st = conn.prepareStatement(sql)){
           st.setString(1,IDpinjam);
           st.setString(2, pinjam);
           st.setString(3,kembali);
           st.setString(4, total);
           st.setString(5, id);
           st.setString(6, userID);
           
           int rowInserted = st.executeUpdate();
           if(rowInserted > 0){
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Tambahkan");
           }
          }
       }catch(Exception e){
           Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
       }
    }
     private void insertDataDetail() {
        String IDpinjam = txt_idpinjam.getText();
       
       try{
           String sql = "INSERT INTO detail_peminjaman (ID_Peminjaman, Kode_Barang, Jumlah_Pinjam, Status_Peminjaman)"
                   + " SELECT '"+IDpinjam+"', Kode_Barang, Jumlah_Pinjam, Status_Pinjam FROM sementara ";
         try(PreparedStatement st = conn.prepareStatement(sql)){
          
            st.executeUpdate();
         }
       }catch(Exception e){
           Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
       }
    }
    private int getTotalPinjam(){
        int totalPinjam = 0;
        
        try{
            String sql = "SELECT SUM(Jumlah_Pinjam) AS total FROM sementara";
            try(PreparedStatement st = conn.prepareStatement(sql)){
                ResultSet rs = st.executeQuery();
                if(rs.next()){
                    totalPinjam = rs.getInt("total");
                }
            }
        }catch(Exception e){
           Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
       }
        return totalPinjam;        
    }
   
    private void dataTabelSementara() {
          int row = tbl_sementara.getSelectedRow();
          if(row!=-1){
          txt_idpinjam.setEnabled(false);
          btn_barang.setEnabled(false);
          txt_id.setEnabled(false);
          txt_nama.setEnabled(false);
          txt_kelamin.setEnabled(false);
          txt_alamat.setEnabled(false);
          
          String id = tbl_sementara.getValueAt(row, 0).toString();
          txt_kdBarang.setText(tbl_sementara.getValueAt(row, 0).toString());
          txt_namaBarang.setText(tbl_sementara.getValueAt(row, 1).toString());
          txt_merek.setText(tbl_sementara.getValueAt(row, 2).toString());
          txt_kondisi.setText(tbl_sementara.getValueAt(row, 3).toString());
          txt_jumlah.setText(tbl_sementara.getValueAt(row, 4).toString());
          lbTotal.setText(tbl_sementara.getValueAt(row, 4).toString());
        }  
  }

    
    private void updateData() {
       String IDPinjam = txt_kdBarang.getText();
       String jumlahPinjam = txt_jumlah.getText();
       
       if(IDPinjam.isEmpty() || jumlahPinjam.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
       try{
           String sql = "UPDATE sementara SET Jumlah_Pinjam=? WHERE Kode_Barang=?";
           PreparedStatement st = conn.prepareStatement(sql);
           st.setString(1, jumlahPinjam);
           st.setString(2, IDPinjam);
           int rowUpdate = st.executeUpdate();
           if(rowUpdate > 0){
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Update");
            resetFromBarang();
            loadDataSementara();
           }
           int totalPinjam = getTotalPinjam();
           lbTotal.setText(String.valueOf(totalPinjam));
       }catch(Exception e){
           Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
       }
    }
    private void delete() {                                           
      int baris = tbl_sementara.getSelectedRow();
      int confirm = JOptionPane.showConfirmDialog(this,"Apakah Anda Yakin Ingin Menghapus Data Ini?","Konfirmasi",JOptionPane.YES_NO_OPTION);
      if(confirm == JOptionPane.YES_NO_OPTION){
          String id = tbl_sementara.getValueAt(baris, 0).toString();
         
          try{
              String sql ="DELETE FROM sementara WHERE Kode_Barang=?";
              PreparedStatement st = conn.prepareStatement(sql);
              st.setString(1,id);
              
              int rowDelete = st.executeUpdate();
              if(rowDelete > 0){
                  JOptionPane.showMessageDialog(this,"Data Berhasil Di hapus ");
                  
                }else{
                  JOptionPane.showMessageDialog(this,"Data Gagal Di hapus ");
              }
          }catch(Exception e){
                 JOptionPane.showMessageDialog(this, e.getMessage());
          }
        }
            resetFromBarang();
            loadDataSementara();
      }
                         
    private void deleteDataSementara(){
        try{
           String sql = "DELETE FROM sementara";
           try(PreparedStatement st = conn.prepareStatement(sql)){
               st.executeUpdate();
           }
        }catch(Exception e){
            Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e); 
        }
    }

    private void searchData() {
      DefaultTableModel model = (DefaultTableModel) tbl_peminjaman.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT pm.ID_Peminjaman, pm.Tanggal_Peminjaman, pm.Tanggal_Pengembalian, pm.Total_Pinjam, " +
             "sws.Nama_Siswa, grd.Nama_Guru, ptg.Nama_Petugas, usr.Nama_User " +
             "FROM peminjaman pm " +
             "LEFT JOIN tb_siswa sws ON sws.ID_Siswa = pm.ID " +
             "LEFT JOIN tb_guru grd ON grd.ID_Guru = pm.ID " +
             "LEFT JOIN petugas ptg ON ptg.ID_Petugas = pm.ID " +
             "LEFT JOIN login usr ON usr.ID_User = pm.ID_User " +
             "WHERE pm.ID_Peminjaman LIKE ? OR pm.Tanggal_Peminjaman LIKE ? OR " +
             "sws.Nama_Siswa LIKE ? OR grd.Nama_Guru LIKE ? OR ptg.Nama_Petugas LIKE ?";

            
             PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, "%" + search + "%");
            st.setString(2, "%" + search + "%");
            st.setString(3, "%" + search + "%");
            st.setString(4, "%" + search + "%");
            st.setString(5, "%" + search + "%");

            ResultSet rs = st.executeQuery();
            
            while (rs.next()) {
                String id = rs.getString("ID_Peminjaman");
                String tglPinjam = rs.getString("Tanggal_Peminjaman");
                String tglKembali = rs.getString("Tanggal_Pengembalian");
                String total = rs.getString("Total_Pinjam");

                // Ambil data anggota: Siswa > Guru > Petugas
                String anggota = rs.getString("Nama_Siswa");
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Guru");
                }
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Petugas");
                }

                String karyawan = rs.getString("Nama_User");

                Object[] rowData = {id, tglPinjam, tglKembali, total, anggota,karyawan};
                model.addRow(rowData);
            }
       }catch (Exception e){
           Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
       }         
    }
    
   private void pilihData(){
    boolean closable = true;
    menuAddAnggota menu = new menuAddAnggota(null, closable);
    menu.setVisible(true); // Tunggu user pilih

    if (menu.getJenisData() != null) { 
        if (menu.getJenisData().equals("Siswa")) {
            txt_id.setText(menu.getID_Siswa());
            txt_nama.setText(menu.getNama_Siswa());
            txt_kelamin.setText(menu.getJenisKelamin_Siswa());
            txt_alamat.setText(menu.getAlamat_Siswa());
        } else if (menu.getJenisData().equals("Guru")) {
            txt_id.setText(menu.getID_Guru());
            txt_nama.setText(menu.getNama_Guru());
            txt_kelamin.setText(menu.getJenisKelamin_Guru());
            txt_alamat.setText(menu.getAlamat_Guru());
        } else if (menu.getJenisData().equals("Petugas")) {
            txt_id.setText(menu.getID_Petugas());
            txt_nama.setText(menu.getNama_Petugas());
            txt_kelamin.setText(menu.getJenisKelamin_Petugas());
            txt_alamat.setText(menu.getAlamat_Petugas());
        }
    } else {
        JOptionPane.showMessageDialog(this, "Kamu belum memilih data!");
    }

        txt_id.setEnabled(false);
        txt_nama.setEnabled(false);
        txt_kelamin.setEnabled(false);
        txt_alamat.setEnabled(false);
    }

    private void setMenuBarang(){
        boolean closable = true;
        DataBarang barang = new DataBarang(null, closable);
        barang.setVisible(true);
        
        txt_kdBarang.setText(barang.getKode_Barang());
        txt_namaBarang.setText(barang.getNama_Barang());
        txt_merek.setText(barang.getMerek());
        txt_kondisi.setText(barang.getKondisi());
        
        txt_kdBarang.setEnabled(false);
        txt_namaBarang.setEnabled(false);
        txt_merek.setEnabled(false);
        txt_kondisi.setEnabled(false);
    }

    
}
