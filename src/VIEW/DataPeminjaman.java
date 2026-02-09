package VIEW;
import Connect.Koneksi;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;


public class DataPeminjaman extends javax.swing.JDialog {
    private Connection conn;
    private String idPeminjaman;
    private String tanggalPinjam;
    private String tanggalKembali;
    private String idAnggota;
    private String namaAnggota;
    private String kodeBarang;
    private String namaBarang;
    private String merek;
    private String kondisi;
    private String jumlahPinjam;

    public String getIdPeminjaman() {
        return idPeminjaman;
    }

    public String getTanggalPinjam() {
        return tanggalPinjam;
    }

    public String getTanggalKembali() {
        return tanggalKembali;
    }
    public String getIdAnggota() {
        return idAnggota;
    }
    public String getNamaAnggota() {
        return namaAnggota;
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public String getMerek() {
        return merek;
    }

    public String getKondisi() {
        return kondisi;
    }

    public String getJumlahPinjam() {
        return jumlahPinjam;
    }
    
    public DataPeminjaman(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        conn = Koneksi.getConnection();
        setTableModel();
        loadData();
        actionButton();
        
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_data = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        cari = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/data.png"))); // NOI18N

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setText("Data Peminjaman Barang Sekolah");

        tbl_data.setModel(new javax.swing.table.DefaultTableModel(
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
        tbl_data.setRowHeight(20);
        jScrollPane1.setViewportView(tbl_data);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_2.png"))); // NOI18N

        cari.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        cari.setForeground(new java.awt.Color(204, 204, 204));
        cari.setText("Search");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 843, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cari)))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cari))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    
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
            java.util.logging.Logger.getLogger(DataPeminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DataPeminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DataPeminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DataPeminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                DataPeminjaman dialog = new DataPeminjaman(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField cari;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbl_data;
    // End of variables declaration//GEN-END:variables
     private void loadData(){
        int page = 1; // misalnya halaman pertama
        int entriesPerPage = 1000;
        int startIndex = (page - 1) * entriesPerPage;
        getData(startIndex, entriesPerPage,(DefaultTableModel) tbl_data.getModel());

    }
    
    private void setTableModel() {
         DefaultTableModel model = (DefaultTableModel) tbl_data.getModel();
          model.addColumn("ID");
          model.addColumn("Tanggal Pinjam");
          model.addColumn("Tanggal Kembali");
          model.addColumn("ID Anggota");
          model.addColumn("Nama Anggota");
         model.addColumn("Kode Barang");
         model.addColumn("Nama Barang");
         model.addColumn("Merek");
         model.addColumn("Kondisi");
          model.addColumn("Jumlah");
    }
    private int getTotalPinjam(){
        int totalPinjam = 0;
        
        try{
            String sql = "SELECT SUM(Jumlah_Pinjam) AS total FROM peminjaman";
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
    private void getData(int startIndex, int entriesPage, DefaultTableModel model) {
//         DefaultTableModel model = (DefaultTableModel) tbl_peminjaman.getModel();
        model.setRowCount(0);
        
        try{
           String sql = "SELECT pm.ID_Peminjaman, pm.Tanggal_Peminjaman, pm.Tanggal_Pengembalian, " +
             "sws.ID_Siswa, sws.Nama_Siswa, grd.ID_Guru, grd.Nama_Guru, ptg.ID_Petugas, ptg.Nama_Petugas, " +
             "kd.Kode_Barang, kd.Nama_Barang, kd.Merek, kd.Kondisi, " +
             "pmd.Jumlah_Pinjam, pmd.Status_Peminjaman " +
             "FROM detail_peminjaman pmd " +
             "LEFT JOIN peminjaman pm ON pm.ID_Peminjaman = pmd.ID_Peminjaman " +
             "LEFT JOIN tb_siswa sws ON sws.ID_Siswa = pm.ID " +
             "LEFT JOIN tb_guru grd ON grd.ID_Guru = pm.ID " +
             "LEFT JOIN petugas ptg ON ptg.ID_Petugas = pm.ID " +
             "LEFT JOIN tatausaha kd ON kd.Kode_Barang = pmd.Kode_barang " +
             "WHERE Status_Peminjaman = 'sedang dipinjam' " +
             "LIMIT ?, ?";

           try (PreparedStatement st = conn.prepareStatement(sql)){
            st.setInt(1, startIndex);
            st.setInt(2, entriesPage);
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  Id     = rs.getString("ID_Peminjaman");
                String  pinjam         = rs.getString("Tanggal_Peminjaman");
                String  kembali         = rs.getString("Tanggal_Pengembalian");
                String IdAnggota = rs.getString("ID_Siswa");
                if (IdAnggota == null || IdAnggota.isEmpty()) {
                    IdAnggota = rs.getString("ID_Guru");
                }
                if (IdAnggota == null || IdAnggota.isEmpty()) {
                    IdAnggota = rs.getString("ID_Petugas");
                }
                
                // Ambil data anggota: Siswa > Guru > Petugas
                String anggota = rs.getString("Nama_Siswa");
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Guru");
                }
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Petugas");
                }
                String  kd           = rs.getString("Kode_Barang");
                String  NB           = rs.getString("Nama_Barang");
                String  merek        = rs.getString("Merek");
                String  kondisi      = rs.getString("Kondisi");
                String  jumlah         = rs.getString("Jumlah_Pinjam");
 
                Object[] rowData = {Id,pinjam,kembali,IdAnggota,anggota,kd,NB,merek, kondisi,jumlah};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
           }
        }catch(Exception e){
            Logger.getLogger(DataPeminjaman.class.getName()).log(Level.SEVERE,null,e);
        }

    }
    private void searchData() {
      DefaultTableModel model = (DefaultTableModel) tbl_data.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT pm.ID_Peminjaman, pm.Tanggal_Peminjaman, pm.Tanggal_Pengembalian, " +
             "sws.ID_Siswa, sws.Nama_Siswa, grd.ID_Guru, grd.Nama_Guru, ptg.ID_Petugas, ptg.Nama_Petugas, " +
             "kd.Kode_Barang, kd.Nama_Barang, kd.Merek, kd.Kondisi, " +
             "pmd.Jumlah_Pinjam, pmd.Status_Peminjaman " +
             "FROM detail_peminjaman pmd " +
             "LEFT JOIN peminjaman pm ON pm.ID_Peminjaman = pmd.ID_Peminjaman " +
             "LEFT JOIN tb_siswa sws ON sws.ID_Siswa = pm.ID " +
             "LEFT JOIN tb_guru grd ON grd.ID_Guru = pm.ID " +
             "LEFT JOIN petugas ptg ON ptg.ID_Petugas = pm.ID " +
             "LEFT JOIN tatausaha kd ON kd.Kode_Barang = pmd.Kode_barang " +
             "WHERE Status_Peminjaman = 'sedang dipinjam' AND pm.ID_Peminjaman LIKE? OR " +
                     "sws.Nama_Siswa LIKE ? OR grd.Nama_Guru LIKE ? OR ptg.Nama_Petugas LIKE ?";
            PreparedStatement st = conn.prepareStatement(sql);
             st.setString(1,"%" + search + "%");
             st.setString(2,"%" + search + "%");
             st.setString(3,"%" + search + "%");
             st.setString(4,"%" + search + "%");
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  Id     = rs.getString("ID_Peminjaman");
                String  pinjam         = rs.getString("Tanggal_Peminjaman");
                String  kembali         = rs.getString("Tanggal_Pengembalian");
                String IdAnggota = rs.getString("ID_Siswa");
                if (IdAnggota == null || IdAnggota.isEmpty()) {
                    IdAnggota = rs.getString("ID_Guru");
                }
                if (IdAnggota == null || IdAnggota.isEmpty()) {
                    IdAnggota = rs.getString("ID_Petugas");
                }
                
                // Ambil data anggota: Siswa > Guru > Petugas
                String anggota = rs.getString("Nama_Siswa");
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Guru");
                }
                if (anggota == null || anggota.isEmpty()) {
                    anggota = rs.getString("Nama_Petugas");
                }
                String  kd           = rs.getString("Kode_Barang");
                String  NB           = rs.getString("Nama_Barang");
                String  merek        = rs.getString("Merek");
                String  kondisi      = rs.getString("Kondisi");
                String  jumlah         = rs.getString("Jumlah_Pinjam");
 
                Object[] rowData = {Id,pinjam,kembali,IdAnggota,anggota,kd,NB,merek, kondisi,jumlah};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
       }catch (Exception e){
           Logger.getLogger(DataPeminjaman.class.getName()).log(Level.SEVERE,null,e);
       }         
    }
    private void actionButton(){
    cari.addKeyListener(new KeyAdapter(){
        @Override
        public void keyReleased(KeyEvent ke) {
           searchData(); 
        }
        
    });
    tbl_data.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
            pilihData();
        }
        
    });
    cari.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
            cari.setText("");
        }
        
    });
   }
    private void pilihData(){
        int row = tbl_data.getSelectedRow();
        
     idPeminjaman         = tbl_data.getValueAt(row, 0).toString();
     tanggalPinjam        = tbl_data.getValueAt(row, 1).toString();
     tanggalKembali       = tbl_data.getValueAt(row, 2).toString();
     idAnggota            = tbl_data.getValueAt(row, 3).toString();
     namaAnggota          = tbl_data.getValueAt(row, 4).toString();
     kodeBarang           = tbl_data.getValueAt(row, 5).toString();
     namaBarang           = tbl_data.getValueAt(row, 6).toString();
     merek                = tbl_data.getValueAt(row, 7).toString();
     kondisi              = tbl_data.getValueAt(row, 8).toString();
     jumlahPinjam         = tbl_data.getValueAt(row, 9).toString();
     dispose();
    }
}
