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
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

public class LaporanTransaksi extends javax.swing.JPanel {
    private static Connection conn;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    private Date tanggalMulai;
    private Date tanggalAkhir;
    
    public LaporanTransaksi() {
        initComponents();
        conn = Koneksi.getConnection();
        setTableModel();
        actionButton();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dateChooserMulai = new com.raven.datechooser.DateChooser();
        dateChooserSampai = new com.raven.datechooser.DateChooser();
        panelMain = new javax.swing.JPanel();
        panelView = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblData = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtanggalMulai = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        btn_mulaiDate = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        txtanggalAkhir = new javax.swing.JTextField();
        btn_sampaiDate = new javax.swing.JButton();
        btn_show = new javax.swing.JButton();
        btn_print = new javax.swing.JButton();
        btn_cancel = new javax.swing.JButton();
        cari = new javax.swing.JTextField();

        dateChooserMulai.setDateFormat("yyyy-MM-dd");
        dateChooserMulai.setTextRefernce(txtanggalMulai);

        dateChooserSampai.setDateFormat("yyyy-MM-dd");
        dateChooserSampai.setTextRefernce(txtanggalAkhir);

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
        jLabel2.setText("REPORT > TRANSAKSI");

        tblData.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        tblData.setModel(new javax.swing.table.DefaultTableModel(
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
        tblData.setRowHeight(20);
        jScrollPane1.setViewportView(tblData);

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setText("Laporan Transaksi Barang Sekolah");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/report_1.png"))); // NOI18N

        txtanggalMulai.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txtanggalMulai.setForeground(new java.awt.Color(51, 51, 51));

        jLabel21.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel21.setText("Tanggal Mulai");

        btn_mulaiDate.setText("jButton1");

        jLabel22.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel22.setText("Tanggal Sampai");

        txtanggalAkhir.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txtanggalAkhir.setForeground(new java.awt.Color(51, 51, 51));

        btn_sampaiDate.setText("jButton1");

        btn_show.setBackground(new java.awt.Color(51, 153, 255));
        btn_show.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_show.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_4.png"))); // NOI18N
        btn_show.setText("Lihat");

        btn_print.setBackground(new java.awt.Color(102, 255, 51));
        btn_print.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_print.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/printer.png"))); // NOI18N
        btn_print.setText("Print");

        btn_cancel.setBackground(new java.awt.Color(255, 153, 153));
        btn_cancel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_cancel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_3.png"))); // NOI18N
        btn_cancel.setText("Kembali");

        cari.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        cari.setForeground(new java.awt.Color(204, 204, 204));
        cari.setText("Cari");

        javax.swing.GroupLayout panelViewLayout = new javax.swing.GroupLayout(panelView);
        panelView.setLayout(panelViewLayout);
        panelViewLayout.setHorizontalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelViewLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3))
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel21)
                                    .addGroup(panelViewLayout.createSequentialGroup()
                                        .addComponent(txtanggalMulai, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btn_mulaiDate, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel22)
                                    .addGroup(panelViewLayout.createSequentialGroup()
                                        .addComponent(txtanggalAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btn_sampaiDate, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btn_show)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btn_print)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btn_cancel)))))
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2))
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(cari))))
                    .addComponent(jScrollPane1))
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
                .addGap(20, 20, 20)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_mulaiDate, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtanggalMulai, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_show, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btn_sampaiDate, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtanggalAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btn_print, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btn_cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cari, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48))
        );

        panelMain.add(panelView, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cancel;
    private javax.swing.JButton btn_mulaiDate;
    private javax.swing.JButton btn_print;
    private javax.swing.JButton btn_sampaiDate;
    private javax.swing.JButton btn_show;
    private javax.swing.JTextField cari;
    private com.raven.datechooser.DateChooser dateChooserMulai;
    private com.raven.datechooser.DateChooser dateChooserSampai;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.JTable tblData;
    private javax.swing.JTextField txtanggalAkhir;
    private javax.swing.JTextField txtanggalMulai;
    // End of variables declaration//GEN-END:variables
    
    private void actionButton(){
        cari.addKeyListener(new KeyAdapter(){
        @Override
        public void keyReleased(KeyEvent ke) {
           searchData(); 
        }
        
    });
         cari.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
           cari.setText("");
            
        }
        
    });
        btn_show.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            loadData();
        }
     });
        btn_cancel.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
                panelMain.removeAll();
                panelMain.add(new LaporanTransaksi());
                panelMain.repaint();
                panelMain.revalidate();
                showPanel();
                loadData();
        }
     });
        btn_print.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            cetakLaporan();
        }
     });
        btn_mulaiDate.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
             dateChooserMulai.showPopup();
        }
     });
        btn_sampaiDate.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
             dateChooserSampai.showPopup();
        }
     });
    }
    private void showPanel(){
       panelMain.removeAll();
       panelMain.add(new LaporanTransaksi());
       panelMain.repaint();
       panelMain.revalidate();
    }
    private void loadData(){
        int page = 1; // misalnya halaman pertama
        int entriesPerPage = 1000;
        int startIndex = (page - 1) * entriesPerPage;
        getData(startIndex, entriesPerPage,(DefaultTableModel) tblData.getModel());
    }
    private void setTableModel(){
        DefaultTableModel model = (DefaultTableModel) tblData.getModel();
        model.addColumn("ID Peminjaman");
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Kode Barang");
        model.addColumn("Nama Barang");
        model.addColumn("Pinjam");
        model.addColumn("Kembali");
        model.addColumn("Dikembalikan");
        model.addColumn("Status");
        model.addColumn("Denda");
    }
     private void getData(int startIndex, int entriesPage, DefaultTableModel model) {
        model.setRowCount(0);
        
        String tanggalMulai = txtanggalMulai.getText();
        String tanggalAkhir = txtanggalAkhir.getText();
        
        try{
            this.tanggalMulai = dateFormat.parse(tanggalMulai);
            this.tanggalAkhir = dateFormat.parse(tanggalAkhir);
            
            String sql ="SELECT pmj.ID_Peminjaman, "
                        + "sws.ID_Siswa, " 
                        + "grd.ID_Guru, " 
                        + "ptg.ID_Petugas, "
                        +"sws.Nama_Siswa, grd.Nama_Guru, ptg.Nama_Petugas, bk.Kode_Barang, bk.Nama_Barang, "
                        + "pmj.Tanggal_Peminjaman, pmj.Tanggal_Pengembalian, "
                        + "png.Tanggal_Dikembalikan, dpm.Status_Peminjaman, dpn.Jumlah_Denda "
                        + "FROM pengembalian png "
                        + "INNER JOIN detail_pengembalian dpn ON dpn.ID_Pengembalian = png.ID_Pengembalian "
                        + "INNER JOIN peminjaman pmj ON pmj.ID_Peminjaman = png.ID_Peminjaman "
                        + "INNER JOIN detail_peminjaman dpm ON dpm.ID_Peminjaman = pmj.ID_Peminjaman "
                        + "INNER JOIN tb_barang bk ON bk.Kode_Barang = dpn.Kode_Barang "
                        + "LEFT JOIN tb_siswa sws ON sws.ID_Siswa = pmj.ID "
                        + "LEFT JOIN tb_guru grd ON grd.ID_Guru = pmj.ID "
                        + "LEFT JOIN petugas ptg ON ptg.ID_Petugas = pmj.ID "
                        + "WHERE pmj.Tanggal_Peminjaman BETWEEN ? AND ? AND dpm.Status_Peminjaman ='sudah dikembalikan' "
                        + "GROUP BY bk.Kode_Barang, pmj.ID_Peminjaman, png.ID_Pengembalian, pmj.Tanggal_Peminjaman, "
                        + "png.Tanggal_Dikembalikan "
                        + "ORDER BY png.ID_Pengembalian ASC LIMIT ?,?";
            
            try(PreparedStatement st = conn.prepareStatement(sql)){
                st.setDate(1, new java.sql.Date(this.tanggalMulai.getTime()));
                st.setDate(2, new java.sql.Date(this.tanggalAkhir.getTime()));
                st.setInt(3, startIndex);
                st.setInt(4, entriesPage);
                ResultSet rs = st.executeQuery();
                
                DecimalFormat decimalFormat = new DecimalFormat("#,###.##");

            while (rs.next()) {
                String idPeminjaman = rs.getString("ID_Peminjaman");
                // Ambil data anggota: Siswa > Guru > Petugas
                String IDanggota = rs.getString("ID_Siswa");
                if (IDanggota == null || IDanggota.isEmpty()) {
                    IDanggota = rs.getString("ID_Guru");
                }
                if (IDanggota == null || IDanggota.isEmpty()) {
                    IDanggota = rs.getString("ID_Petugas");
                }
                
                // Ambil data anggota: Siswa > Guru > Petugas
                String anggota = rs.getString("Nama_Siswa");
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Guru");
                }
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Petugas");
                }
                String kd = rs.getString("Kode_Barang");
                String brg = rs.getString("Nama_Barang");
                String tglpinjam = rs.getString("Tanggal_Peminjaman");
                String tglKembali = rs.getString("Tanggal_Pengembalian");
                String kembalikan = rs.getString("Tanggal_Dikembalikan");
                String status = rs.getString("Status_Peminjaman");
                double jumlah   = rs.getDouble("Jumlah_Denda");
                String formatDenda = (jumlah == 0.0 ? "Rp.0" : decimalFormat.format(jumlah));

                Object[] rowData = {idPeminjaman,IDanggota ,anggota,kd , brg ,tglpinjam, tglKembali, kembalikan, status,formatDenda};
                model.addRow(rowData);
            }
        }
    } catch (Exception e) {
        Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE, null, e);
    }
  }
    private void searchData() {
      DefaultTableModel model = (DefaultTableModel) tblData.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT pmj.ID_Peminjaman, "
                        +"sws.ID_Siswa, " 
                        +"grd.ID_Guru, " 
                        +"ptg.ID_Petugas, "
                        +"sws.Nama_Siswa, grd.Nama_Guru, ptg.Nama_Petugas, bk.Kode_Barang, bk.Nama_Barang, "
                        +"pmj.Tanggal_Peminjaman, pmj.Tanggal_Pengembalian, "
                        +"png.Tanggal_Dikembalikan, dpm.Status_Peminjaman, dpn.Jumlah_Denda "
                        +"FROM pengembalian png "
                        +"INNER JOIN detail_pengembalian dpn ON dpn.ID_Pengembalian = png.ID_Pengembalian "
                        +"INNER JOIN peminjaman pmj ON pmj.ID_Peminjaman = png.ID_Peminjaman "
                        +"INNER JOIN detail_peminjaman dpm ON dpm.ID_Peminjaman = pmj.ID_Peminjaman "
                        +"INNER JOIN tb_barang bk ON bk.Kode_Barang = dpn.Kode_Barang "
                        +"LEFT JOIN tb_siswa sws ON sws.ID_Siswa = pmj.ID "
                        +"LEFT JOIN tb_guru grd ON grd.ID_Guru = pmj.ID "
                        +"LEFT JOIN petugas ptg ON ptg.ID_Petugas = pmj.ID "
                        +"WHERE (pmj.ID_Peminjaman LIKE ? OR sws.Nama_Siswa LIKE ? OR grd.Nama_Guru LIKE ? OR "
                        +"ptg.Nama_Petugas LIKE ? OR bk.Kode_Barang LIKE ?) "
                        +"AND pmj.Tanggal_Peminjaman BETWEEN ? AND ? AND dpm.Status_Peminjaman ='sudah dikembalikan' "
                        +"GROUP BY bk.Kode_Barang, pmj.ID_Peminjaman, png.ID_Pengembalian, pmj.Tanggal_Peminjaman, "
                        +"png.Tanggal_Dikembalikan " ;
                    
            PreparedStatement st = conn.prepareStatement(sql);
             st.setString(1,"%" + search + "%");
             st.setString(2,"%" + search + "%");
             st.setString(3,"%" + search + "%");
             st.setString(4,"%" + search + "%");
             st.setString(5,"%" + search + "%");
             st.setString(6,dateFormat.format(tanggalMulai));
             st.setString(7,dateFormat.format(tanggalAkhir));
            ResultSet rs = st.executeQuery();
            DecimalFormat decimalFormat = new DecimalFormat("#,###.##");
            while (rs.next()) {
                String idPeminjaman = rs.getString("ID_Peminjaman");
                // Ambil data anggota: Siswa > Guru > Petugas
                String IDanggota = rs.getString("ID_Siswa");
                if (IDanggota == null || IDanggota.isEmpty()) {
                    IDanggota = rs.getString("ID_Guru");
                }
                if (IDanggota == null || IDanggota.isEmpty()) {
                    IDanggota = rs.getString("ID_Petugas");
                }
                
                // Ambil data anggota: Siswa > Guru > Petugas
                String anggota = rs.getString("Nama_Siswa");
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Guru");
                }
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Petugas");
                }
                String kd = rs.getString("Kode_Barang");
                String brg = rs.getString("Nama_Barang");
                String tglpinjam = rs.getString("Tanggal_Peminjaman");
                String tglKembali = rs.getString("Tanggal_Pengembalian");
                String kembalikan = rs.getString("Tanggal_Dikembalikan");
                String status = rs.getString("Status_Peminjaman");
                double jumlah   = rs.getDouble("Jumlah_Denda");
                String formatDenda = (jumlah == 0.0 ? "Rp.0" : decimalFormat.format(jumlah));

                Object[] rowData = {idPeminjaman,IDanggota ,anggota,kd , brg ,tglpinjam, tglKembali, kembalikan, status,formatDenda};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
       }catch (Exception e){
           Logger.getLogger(LaporanTransaksi.class.getName()).log(Level.SEVERE,null,e);
       }         
    }
    private void cetakLaporan(){
        String tanggalMulai = txtanggalMulai.getText();
        String tanggalAkhir = txtanggalAkhir.getText();
        
        try{
            String reportpath = "src/report/LaporanPeminjaman.jasper";
            
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date tglMulai = dateFormat.parse(tanggalMulai);
            Date tglAkhir = dateFormat.parse(tanggalAkhir);
            
            HashMap<String, Object> parameters = new HashMap<>();
            parameters.put("tanggalMulai", tglMulai);
            parameters.put("tanggalAkhir", tglAkhir);
            
            JasperPrint print = JasperFillManager.fillReport(reportpath, parameters, conn);
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setExtendedState(JasperViewer.MAXIMIZED_BOTH);
            viewer.setVisible(true);
            
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
}
