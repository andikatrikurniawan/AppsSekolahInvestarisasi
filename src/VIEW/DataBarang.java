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


public class DataBarang extends javax.swing.JDialog {
    private Connection conn;
    
    private String Kode_Barang;
    private String Nama_Barang;
    private String Merek;
    private String Kondisi;
    
    public String getKode_Barang() {
        return Kode_Barang;
    }

    public String getNama_Barang() {
        return Nama_Barang;
    }

    public String getMerek() {
        return Merek;
    }

    public String getKondisi() {
        return Kondisi;
    }

    public DataBarang(java.awt.Frame parent, boolean modal) {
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
        tbl_Barang = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        cari = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/13-32.png"))); // NOI18N

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setText("Data Barang");

        tbl_Barang.setModel(new javax.swing.table.DefaultTableModel(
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
        tbl_Barang.setRowHeight(20);
        jScrollPane1.setViewportView(tbl_Barang);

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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 673, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(cari))))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cari))
                .addGap(4, 4, 4)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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
            java.util.logging.Logger.getLogger(DataBarang.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DataBarang.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DataBarang.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DataBarang.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                DataBarang dialog = new DataBarang(new javax.swing.JFrame(), true);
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
    private javax.swing.JTable tbl_Barang;
    // End of variables declaration//GEN-END:variables
     private void loadData(){
        int page = 1; // misalnya halaman pertama
        int entriesPerPage = 1000;
        int startIndex = (page - 1) * entriesPerPage;
        getData(startIndex, entriesPerPage,(DefaultTableModel) tbl_Barang.getModel());

    }
    
    private void setTableModel() {
         DefaultTableModel model = (DefaultTableModel) tbl_Barang.getModel();
         model.addColumn("Kode Barang");
         model.addColumn("Nama Barang");
         model.addColumn("Tanggal Perolehan");
         model.addColumn("Bahan");
         model.addColumn("Merek");
         model.addColumn("Harga");
         model.addColumn("Kondisi");
         model.addColumn("Stok");
    }
    private void getData(int startIndex, int entriesPage, DefaultTableModel model) {
//         DefaultTableModel model = (DefaultTableModel) tbl_peminjaman.getModel();
        model.setRowCount(0);
        
        try{
            String sql ="SELECT * FROM tb_barang LIMIT ?, ?";
           try (PreparedStatement st = conn.prepareStatement(sql)){
            st.setInt(1, startIndex);
            st.setInt(2, entriesPage);
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  IdBarang     = rs.getString("Kode_Barang");
                String  Nama         = rs.getString("Nama_Barang");
                String  tggl         = rs.getString("Tggl_Perolehan");
                String  bahan        = rs.getString("Bahan");
                String  merek        = rs.getString("Merek");
                String  harga        = rs.getString("Harga");
                String  kondisi      = rs.getString("Kondisi");
                int     stok         = rs.getInt("Stok");
 
                Object[] rowData = {IdBarang,Nama,tggl,bahan,merek,harga,kondisi,stok};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
           }
        }catch(Exception e){
            Logger.getLogger(DataBarang.class.getName()).log(Level.SEVERE,null,e);
        }

    }
    private void searchData() {
      DefaultTableModel model = (DefaultTableModel) tbl_Barang.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT * FROM tb_barang WHERE Kode_Barang LiKE ? OR Nama_Barang LIKE ? OR Tggl_Perolehan LIKE ? OR"
                    + " Bahan LIKE ? OR Merek LIKE ? OR Harga LIKE ? OR Kondisi LIKE ? OR Stok LIKE ?";
            PreparedStatement st = conn.prepareStatement(sql);
             st.setString(1,"%" + search + "%");
             st.setString(2,"%" + search + "%");
             st.setString(3,"%" + search + "%");
             st.setString(4,"%" + search + "%");
             st.setString(5,"%" + search + "%");
             st.setString(6,"%" + search + "%");
             st.setString(7,"%" + search + "%");
             st.setString(8,"%" + search + "%");
             
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  IdBarang     = rs.getString("Kode_Barang");
                String  Nama         = rs.getString("Nama_Barang");
                String  tggl         = rs.getString("Tggl_Perolehan");
                String  bahan        = rs.getString("Bahan");
                String  merek        = rs.getString("Merek");
                String  harga        = rs.getString("Harga");
                String  kondisi      = rs.getString("Kondisi");
                int     stok         = rs.getInt("Stok");
 
                Object[] rowCari = {IdBarang,Nama,tggl,bahan,merek,harga,kondisi,stok};
                model.addRow(rowCari);
        }
            rs.close();
            st.close();
       }catch (Exception e){
           Logger.getLogger(DataBarang.class.getName()).log(Level.SEVERE,null,e);
       }         
    }
    private void actionButton(){
    cari.addKeyListener(new KeyAdapter(){
        @Override
        public void keyReleased(KeyEvent ke) {
           searchData(); 
        }
        
    });
    tbl_Barang.addMouseListener(new MouseAdapter(){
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
        int row = tbl_Barang.getSelectedRow();
        
     Kode_Barang        = tbl_Barang.getValueAt(row, 0).toString();
     Nama_Barang        = tbl_Barang.getValueAt(row, 1).toString();
     Merek              = tbl_Barang.getValueAt(row, 4).toString();
     Kondisi            = tbl_Barang.getValueAt(row, 6).toString();
     
     dispose();
    }
}
