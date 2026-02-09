package VIEW;
import java.sql.Connection;
import Connect.Koneksi;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class FromPengembalian extends javax.swing.JPanel {
    private static Connection conn;
    private String userID;
    
    public FromPengembalian(String userID) {
        initComponents();
        this.userID = userID;
        conn = Koneksi.getConnection();
        setTableModel();
        setTableModelDetail();
        loadData();
        actionButton();
    }
    private void loadData(){
        int page = 1; // misalnya halaman pertama
        int entriesPerPage = 1000;
        int startIndex = (page - 1) * entriesPerPage;
        getData(startIndex, entriesPerPage,(DefaultTableModel) tbl_pengembalian.getModel());
        panelDetail.setVisible(false);
        lbInfoDenda.setVisible(false);
    }
     private void setTableModelDetail(){
         DefaultTableModel model = (DefaultTableModel) tbl_detailPengembalian.getModel();
         model.addColumn("ID Pengembalian");
         model.addColumn("Kode Barang");
         model.addColumn("Nama Barang");
         model.addColumn("Denda");
    }
    private void setTableModel(){
         DefaultTableModel model = (DefaultTableModel) tbl_pengembalian.getModel();
         model.addColumn("ID Pengembalian");
         model.addColumn("Tanggal Dikembalikan");
         model.addColumn("ID Peminjaman");
         model.addColumn("Karyawan");
    }
    private void  getDataDetail(DefaultTableModel model, String id) {
    model.setRowCount(0);

    try {
        String sql = "SELECT png.ID_Pengembalian, kd.Kode_Barang, kd.Nama_Barang, png.Jumlah_Denda " +
             "FROM detail_pengembalian png " +
             "INNER JOIN tb_barang kd ON kd.Kode_Barang = png.Kode_Barang " +
             "WHERE png.ID_Pengembalian = ? " +
             "ORDER BY png.ID_Pengembalian ASC";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, id);
            ResultSet rs = st.executeQuery();
            
            DecimalFormat decimalFormat = new DecimalFormat("#,###.##");

            while (rs.next()) {
                String ID       = rs.getString("ID_Pengembalian");
                String kd       = rs.getString("Kode_Barang");
                String nama     = rs.getString("Nama_Barang");
                double jumlah   = rs.getDouble("Jumlah_Denda");
                String formatDenda = (jumlah == 0.0 ? "0" : decimalFormat.format(jumlah));

                Object[] rowData = {ID, kd, nama, formatDenda };
                model.addRow(rowData);
            }
        }

    } catch (Exception e) {
        Logger.getLogger(FromPengembalian.class.getName()).log(Level.SEVERE, null, e);
    }
}
   private void getData(int startIndex, int entriesPage, DefaultTableModel model) {
    model.setRowCount(0);

    try {
        String sql = "SELECT * FROM pengembalian png "+
                     "INNER JOIN peminjaman pmj ON pmj.ID_Peminjaman = png.ID_Peminjaman "+
                     "INNER JOIN login usr ON usr.ID_User = png.ID_User ORDER BY png.ID_Pengembalian ASC LIMIT ?, ?";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, startIndex);
            st.setInt(2, entriesPage);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                String id = rs.getString("ID_Pengembalian");
                String tgl = rs.getString("Tanggal_Dikembalikan");
                String peminjaman = rs.getString("ID_Peminjaman");
                String karyawan = rs.getString("Nama_User");

                Object[] rowData = {id, tgl, peminjaman,karyawan};
                model.addRow(rowData);
            }
        }
    } catch (Exception e) {
        Logger.getLogger(FromPengembalian.class.getName()).log(Level.SEVERE, null, e);
    }
}
     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dateChooserAktual = new com.raven.datechooser.DateChooser();
        panelMain = new javax.swing.JPanel();
        panelView = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_pengembalian = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        panelDetail = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbl_detailPengembalian = new javax.swing.JTable();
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
        txt_idPeminjaman = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        tggl_pinjam = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        tggl_kembali = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        tggl_aktual = new javax.swing.JTextField();
        btn_tgglPinjam = new javax.swing.JButton();
        jLabel24 = new javax.swing.JLabel();
        txt_idAnggota = new javax.swing.JTextField();
        btnGetpeminjaman = new javax.swing.JButton();
        txt_kdBarang = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        txt_namaBarang = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        txt_merek = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        txt_kondisi = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        txt_denda = new javax.swing.JTextField();
        lbInfoDenda = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        txt_namaAnggota = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        txt_jumlahKembali = new javax.swing.JTextField();
        btn_save = new javax.swing.JButton();
        btn_kembali = new javax.swing.JButton();

        dateChooserAktual.setDateFormat("yyyy-MM-dd");
        dateChooserAktual.setTextRefernce(tggl_aktual);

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
        jLabel2.setText("TRANSAKSI > PENGEMBALIAN");

        tbl_pengembalian.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbl_pengembalian.setRowHeight(20);
        jScrollPane1.setViewportView(tbl_pengembalian);

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setText("Data Pengembalian Barang");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/pengembalian.png"))); // NOI18N

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_2.png"))); // NOI18N

        panelDetail.setBackground(new java.awt.Color(204, 204, 204));

        tbl_detailPengembalian.setModel(new javax.swing.table.DefaultTableModel(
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
        tbl_detailPengembalian.setRowHeight(20);
        jScrollPane3.setViewportView(tbl_detailPengembalian);

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/pengembalian.png"))); // NOI18N

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel11.setText("Detail Pengembalian Barang");

        btnCloseDetail.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_3.png"))); // NOI18N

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
        cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cariActionPerformed(evt);
            }
        });

        btn_tambah.setBackground(new java.awt.Color(51, 255, 0));
        btn_tambah.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_tambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/tambah.png"))); // NOI18N
        btn_tambah.setText("Tambah");

        btn_refresh.setBackground(new java.awt.Color(255, 102, 102));
        btn_refresh.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_refresh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/reset.png"))); // NOI18N
        btn_refresh.setText("Refresh");

        javax.swing.GroupLayout panelViewLayout = new javax.swing.GroupLayout(panelView);
        panelView.setLayout(panelViewLayout);
        panelViewLayout.setHorizontalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelViewLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addComponent(btn_tambah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn_refresh)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel5)
                        .addGap(175, 175, 175))
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)))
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
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 172, Short.MAX_VALUE)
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
        jLabel7.setText("TRANSAKSI > PENGEMBALIAN");

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/tambah.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel8.setText("Tambah Data Pengembalian Barang");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel16.setText("ID Peminjaman");

        txt_idPeminjaman.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_idPeminjaman.setForeground(new java.awt.Color(51, 51, 51));

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel17.setText("Tanggal Pinjam");

        tggl_pinjam.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        tggl_pinjam.setForeground(new java.awt.Color(51, 51, 51));

        jLabel18.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel18.setText("Tanggal Kembali");

        tggl_kembali.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        tggl_kembali.setForeground(new java.awt.Color(51, 51, 51));

        jPanel1.setBackground(new java.awt.Color(51, 255, 0));

        jLabel19.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel19.setText("ID");

        txtID.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txtID.setForeground(new java.awt.Color(51, 51, 51));
        txtID.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel20.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel20.setText("Tanggal");

        tggl_aktual.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        tggl_aktual.setForeground(new java.awt.Color(51, 51, 51));
        tggl_aktual.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btn_tgglPinjam.setText("jButton1");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel19)
                .addGap(10, 10, 10)
                .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(54, 54, 54)
                .addComponent(jLabel20)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tggl_aktual, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_tgglPinjam, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(321, 321, 321))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tggl_aktual, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_tgglPinjam, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel24.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel24.setText("ID Anggota");

        txt_idAnggota.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_idAnggota.setForeground(new java.awt.Color(51, 51, 51));

        btnGetpeminjaman.setText("jButton1");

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

        jLabel29.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel29.setText("Denda");

        txt_denda.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_denda.setForeground(new java.awt.Color(51, 51, 51));
        txt_denda.setHorizontalAlignment(javax.swing.JTextField.LEFT);

        lbInfoDenda.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lbInfoDenda.setText("Info Denda");

        jLabel31.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel31.setText("Nama Anggota");

        txt_namaAnggota.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_namaAnggota.setForeground(new java.awt.Color(51, 51, 51));

        jLabel30.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel30.setText("Jumlah Kembali");

        txt_jumlahKembali.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_jumlahKembali.setForeground(new java.awt.Color(51, 51, 51));

        btn_save.setBackground(new java.awt.Color(51, 51, 255));
        btn_save.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_save.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/save.png"))); // NOI18N
        btn_save.setText("Simpan");

        btn_kembali.setBackground(new java.awt.Color(255, 102, 102));
        btn_kembali.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_kembali.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Return_1.png"))); // NOI18N
        btn_kembali.setText("Kembali");

        javax.swing.GroupLayout panelAddLayout = new javax.swing.GroupLayout(panelAdd);
        panelAdd.setLayout(panelAddLayout);
        panelAddLayout.setHorizontalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel24, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_namaAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tggl_kembali, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tggl_pinjam, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(txt_idPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnGetpeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txt_idAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel27, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel28, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(20, 20, 20)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_kdBarang, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_kondisi, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txt_namaBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_merek, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(jLabel30)
                                .addGap(9, 9, 9)
                                .addComponent(txt_jumlahKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel8))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(btn_save)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btn_kembali)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel29)
                        .addGap(18, 18, 18)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_denda, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbInfoDenda))))
                .addGap(20, 20, 20))
        );
        panelAddLayout.setVerticalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(48, 48, 48))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addGap(11, 11, 11)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(btn_kembali, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txt_idPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnGetpeminjaman, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tggl_pinjam, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tggl_kembali, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_idAnggota, javax.swing.GroupLayout.DEFAULT_SIZE, 26, Short.MAX_VALUE)
                            .addComponent(jLabel24, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_namaAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(209, 209, 209))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txt_kdBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_namaBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel27, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txt_merek, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_kondisi)
                            .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_jumlahKembali)
                            .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_denda, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbInfoDenda, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        panelMain.add(panelAdd, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cariActionPerformed
    private String setIDPengembalian(){
        String urutan = null;
        Date now = new Date();
        SimpleDateFormat noFormat = new SimpleDateFormat("yyMM");
        String no = noFormat.format(now);
        
         String sql = "SELECT RIGHT(ID_Pengembalian, 3) AS Nomor " + 
                     "FROM pengembalian " + "WHERE ID_Pengembalian LIKE 'PN" + no + "%' " +
                     "ORDER BY ID_Pengembalian DESC " + 
                     "LIMIT 1";
        try(PreparedStatement st = conn.prepareStatement(sql)){
            ResultSet rs = st.executeQuery();
            if(rs.next()){
                int nomor = Integer.parseInt(rs.getString("Nomor")) +1;
                urutan = "PN" + no + String.format("%03d", nomor);
            }else{
                urutan = "PN" + no + "001";
            }
        }catch(SQLException e){
            java.util.logging.Logger.getLogger(FromPengembalian.class.getName()).log(Level.SEVERE, null, e);
        }
        return urutan;
    }
    
    private void resetFrom() {
       txt_idPeminjaman.setText("");
       tggl_pinjam.setText(""); 
       tggl_kembali.setText("");
       txt_idAnggota.setText("");
       txt_namaAnggota.setText("");
       txt_kdBarang.setText("");
       txt_namaBarang.setText("");
       txt_merek.setText("");
       txt_kondisi.setText("");
       txt_denda.setText("");
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCloseDetail;
    private javax.swing.JButton btnGetpeminjaman;
    private javax.swing.JButton btn_kembali;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JButton btn_tgglPinjam;
    private javax.swing.JTextField cari;
    private com.raven.datechooser.DateChooser dateChooserAktual;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lbInfoDenda;
    private javax.swing.JPanel panelAdd;
    private javax.swing.JPanel panelDetail;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.JTable tbl_detailPengembalian;
    private javax.swing.JTable tbl_pengembalian;
    private javax.swing.JTextField tggl_aktual;
    private javax.swing.JTextField tggl_kembali;
    private javax.swing.JTextField tggl_pinjam;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txt_denda;
    private javax.swing.JTextField txt_idAnggota;
    private javax.swing.JTextField txt_idPeminjaman;
    private javax.swing.JTextField txt_jumlahKembali;
    private javax.swing.JTextField txt_kdBarang;
    private javax.swing.JTextField txt_kondisi;
    private javax.swing.JTextField txt_merek;
    private javax.swing.JTextField txt_namaAnggota;
    private javax.swing.JTextField txt_namaBarang;
    // End of variables declaration//GEN-END:variables

    private void showPanel(){
       panelMain.removeAll();
       panelMain.add(new FromPengembalian(userID));
       panelMain.repaint();
       panelMain.revalidate();
    }
    private void actionButton(){
        btn_save.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            insertData();
            insertDataDetail();
            updateStatus();
            resetFrom();
            loadData();
            showPanel();
        }
     });
        btn_tambah.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            panelMain.removeAll();
            panelMain.add(panelAdd);
            panelMain.repaint();
            panelMain.revalidate();

            txtID.setText(setIDPengembalian());
           
        }
     });
        btnGetpeminjaman.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            getDataPeminjaman();
            hitungDenda();
        }
     });
        btn_kembali.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
                panelMain.removeAll();
                panelMain.add(new FromPengembalian(userID));
                panelMain.repaint();
                panelMain.revalidate();
        }
     });    
        btnCloseDetail.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
                showPanel();
                loadData();
        }
     });
        btn_refresh.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
                panelMain.removeAll();
                panelMain.add(new FromPengembalian(userID));
                panelMain.repaint();
                panelMain.revalidate();
        }
     });
        btn_tgglPinjam.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            dateChooserAktual.showPopup(); 
        }
     });
         tbl_pengembalian.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
            panelDetail.setVisible(true);
            int row = tbl_pengembalian.getSelectedRow();
            String id = tbl_pengembalian.getValueAt(row, 0).toString();
            getDataDetail((DefaultTableModel) tbl_detailPengembalian.getModel(), id);
        }
        
    });
         cari.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
           cari.setText("");
            
        }
        
    });
         cari.addKeyListener(new KeyAdapter(){
        @Override
        public void keyReleased(KeyEvent ke) {
           searchData(); 
        }
        
    });
    }
    private void insertData() {
        String IdPengembalian = txtID.getText();
        String Aktual = tggl_aktual.getText();
        String idPeminjaman = txt_idPeminjaman.getText();
        String total = lbInfoDenda.getText();
    
       try{
           String sql = "INSERT INTO pengembalian (ID_Pengembalian, Tanggal_Dikembalikan, "
                   + "ID_Peminjaman, ID_User) values(?,?,?,?)";
         try(PreparedStatement st = conn.prepareStatement(sql)){
           st.setString(1,IdPengembalian);
           st.setString(2, Aktual);
           st.setString(3,idPeminjaman );
           st.setString(4, userID);
           
           int rowInserted = st.executeUpdate();
           if(rowInserted > 0){
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Tambahkan");
           }
          }
       }catch(Exception e){
           Logger.getLogger(FromPengembalian.class.getName()).log(Level.SEVERE,null,e);
       }
    }
    private void insertDataDetail() {
        String IdPengembalian = txtID.getText();
        String Kd = txt_kdBarang.getText();
        String kembali = txt_jumlahKembali.getText();
        String Denda = txt_denda.getText();
       
       try{
           String sql = "INSERT INTO detail_pengembalian (ID_Pengembalian, Kode_Barang,Jumlah_Kembali ,Jumlah_Denda) values(?,?,?,?) ";
         try(PreparedStatement st = conn.prepareStatement(sql)){
            st.setString(1,IdPengembalian);
            st.setString(2, Kd);
            st.setString(3, kembali);
            st.setString(4, Denda);
            
            st.executeUpdate();
         }
       }catch(Exception e){
           Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
       }
    }
    private void updateStatus(){
        String IdPeminjaman = txt_idPeminjaman.getText();
        String Kd = txt_kdBarang.getText();
        String StatusPeminjaman = "sudah dikembalikan";
        
        try{
            String sql = "UPDATE detail_peminjaman SET Status_Peminjaman=? WHERE ID_Peminjaman=? AND Kode_Barang=? ";
           try(PreparedStatement st = conn.prepareStatement(sql)){
            st.setString(1,StatusPeminjaman);
            st.setString(2, IdPeminjaman);
            st.setString(3, Kd);
            
            st.executeUpdate();
           }
        }catch (SQLException e){
            Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
        }
    }
    
    private void searchData() {
      DefaultTableModel model = (DefaultTableModel) tbl_pengembalian.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT * FROM pengembalian png " + 
             "LEFT JOIN peminjaman pmj ON pmj.ID_Peminjaman = png.ID_Peminjaman " +
             "LEFT JOIN login usr ON usr.ID_User = png.ID_User " +
             "WHERE png.ID_Pengembalian LIKE ? OR pmj.ID_Peminjaman LIKE ? " ;

            
             PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, "%" + search + "%");
            st.setString(2, "%" + search + "%");

            ResultSet rs = st.executeQuery();
            
            while (rs.next()) {
                String id = rs.getString("ID_Pengembalian");
                String tgl = rs.getString("Tanggal_Dikembalikan");
                String peminjaman = rs.getString("ID_Peminjaman");
                String karyawan = rs.getString("Nama_User");

                Object[] rowData = {id, tgl, peminjaman,karyawan};
                model.addRow(rowData);
            }
       }catch (Exception e){
           Logger.getLogger(FromPengembalian.class.getName()).log(Level.SEVERE,null,e);
       }         
    }
    
    private void hitungDenda(){
        int dendaPerHari = 1000;
        String tanggalAktual = tggl_aktual.getText();
        String tanggalKembali = tggl_kembali.getText();
        
        if(!tanggalKembali.isEmpty()){
        try{
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date tgglAktual = dateFormat.parse(tanggalAktual);
            Date tgglDikembalikan = dateFormat.parse(tanggalKembali);
            
            long selisihHari = (tgglAktual.getTime() - tgglDikembalikan.getTime()) / (24 * 60 * 60 * 1000);
            int denda = (int) (selisihHari * dendaPerHari);
            txt_denda.setText(Integer.toString(denda));
            
            if(denda > 0){
                lbInfoDenda.setVisible(true);
                lbInfoDenda.setText("Telat : " + selisihHari + " Hari ");
            }else{
                lbInfoDenda.setText("Tidak Ada Denda");
            }
        }catch (ParseException e){
            e.printStackTrace();
        }
      } 
    }
    private void getDataPeminjaman(){
        boolean closable = true;
        DataPeminjaman pmj = new DataPeminjaman(null, closable);
        pmj.setVisible(true);
        
        txt_idPeminjaman.setText(pmj.getIdPeminjaman());
        tggl_pinjam.setText(pmj.getTanggalPinjam());
        tggl_kembali.setText(pmj.getTanggalKembali());
        txt_idAnggota.setText(pmj.getIdAnggota());
        txt_namaAnggota.setText(pmj.getNamaAnggota());
        txt_kdBarang.setText(pmj.getKodeBarang());
        txt_namaBarang.setText(pmj.getNamaBarang());
        txt_merek.setText(pmj.getMerek());
        txt_kondisi.setText(pmj.getKondisi());
        txt_jumlahKembali.setText(pmj.getJumlahPinjam());
        
        txt_idPeminjaman.setEnabled(false);
        tggl_pinjam.setEnabled(false);
        tggl_kembali.setEnabled(false);
        txt_idAnggota.setEnabled(false);
        txt_namaAnggota.setEnabled(false);
        txt_kdBarang.setEnabled(false);
        txt_namaBarang.setEnabled(false);
        txt_merek.setEnabled(false);
        txt_kondisi.setEnabled(false);
        txt_jumlahKembali.setEnabled(false);
    }

    
}
