package VIEW;
import Connect.Koneksi;
import java.awt.Color;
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


public class menuAddAnggota extends javax.swing.JDialog {
private Connection conn;
private String jenisData; // "Siswa", "Guru", atau "Petugas"
private String id;
private String nama;
private String jenisKelamin;
private String alamat;

// Getter umum
public String getJenisData() {
    return jenisData;
}

// Getter untuk Siswa
public String getID_Siswa() {
    if ("Siswa".equals(jenisData)) {
        return id;
    }
    return null;
}

public String getNama_Siswa() {
    if ("Siswa".equals(jenisData)) {
        return nama;
    }
    return null;
}

public String getJenisKelamin_Siswa() {
    if ("Siswa".equals(jenisData)) {
        return jenisKelamin;
    }
    return null;
}

public String getAlamat_Siswa() {
    if ("Siswa".equals(jenisData)) {
        return alamat;
    }
    return null;
}

// Getter untuk Guru
public String getID_Guru() {
    if ("Guru".equals(jenisData)) {
        return id;
    }
    return null;
}

public String getNama_Guru() {
    if ("Guru".equals(jenisData)) {
        return nama;
    }
    return null;
}

public String getJenisKelamin_Guru() {
    if ("Guru".equals(jenisData)) {
        return jenisKelamin;
    }
    return null;
}

public String getAlamat_Guru() {
    if ("Guru".equals(jenisData)) {
        return alamat;
    }
    return null;
}

// Getter untuk Petugas
public String getID_Petugas() {
    if ("Petugas".equals(jenisData)) {
        return id;
    }
    return null;
}

public String getNama_Petugas() {
    if ("Petugas".equals(jenisData)) {
        return nama;
    }
    return null;
}

public String getJenisKelamin_Petugas() {
    if ("Petugas".equals(jenisData)) {
        return jenisKelamin;
    }
    return null;
}

public String getAlamat_Petugas() {
    if ("Petugas".equals(jenisData)) {
        return alamat;
    }
    return null;
}


    public menuAddAnggota(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        //Get Siswa
        conn = Koneksi.getConnection();
        setTableModelSiswa();
        loadDataSiswa();
        actionButtonSiswa();
        setTableModelGuru();
        loadDataGuru();
        actionButtonGuru();
        setTableModelPetugas();
        loadDataPetugas();
        actionButtonPetugas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSlider1 = new javax.swing.JSlider();
        jPanel1 = new javax.swing.JPanel();
        panelNavbar = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_siswa = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_guru = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbl_petugas = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        cari = new javax.swing.JTextField();
        cariGuru = new javax.swing.JTextField();
        cariPetugas = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(102, 255, 102));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        panelNavbar.setBackground(new java.awt.Color(51, 255, 0));

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setText("Menu Peminjaman Anggota");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/data.png"))); // NOI18N

        javax.swing.GroupLayout panelNavbarLayout = new javax.swing.GroupLayout(panelNavbar);
        panelNavbar.setLayout(panelNavbarLayout);
        panelNavbarLayout.setHorizontalGroup(
            panelNavbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelNavbarLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(196, 196, 196))
        );
        panelNavbarLayout.setVerticalGroup(
            panelNavbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelNavbarLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelNavbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)))
        );

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel5.setText("Data SIswa");

        tbl_siswa.setModel(new javax.swing.table.DefaultTableModel(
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
        tbl_siswa.setRowHeight(20);
        jScrollPane1.setViewportView(tbl_siswa);

        tbl_guru.setModel(new javax.swing.table.DefaultTableModel(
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
        tbl_guru.setRowHeight(20);
        jScrollPane2.setViewportView(tbl_guru);

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel6.setText("Data Guru");

        tbl_petugas.setModel(new javax.swing.table.DefaultTableModel(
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
        tbl_petugas.setRowHeight(20);
        jScrollPane3.setViewportView(tbl_petugas);

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel7.setText("Data Petugas");

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/student-64.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("SIswa");

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Guru");

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/teacher-64.png"))); // NOI18N

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/petugas-64.png"))); // NOI18N

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("Petugas");

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_2.png"))); // NOI18N

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_2.png"))); // NOI18N

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_2.png"))); // NOI18N

        cari.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        cari.setForeground(new java.awt.Color(204, 204, 204));
        cari.setText("Search");

        cariGuru.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        cariGuru.setForeground(new java.awt.Color(204, 204, 204));
        cariGuru.setText("Search");

        cariPetugas.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        cariPetugas.setForeground(new java.awt.Color(204, 204, 204));
        cariPetugas.setText("Search");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelNavbar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel12))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel14))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel13)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cari, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cariGuru, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cariPetugas, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(panelNavbar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cari))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cariGuru))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(9, 9, 9))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cariPetugas, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 1, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(menuAddAnggota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(menuAddAnggota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(menuAddAnggota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(menuAddAnggota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                menuAddAnggota dialog = new menuAddAnggota(new javax.swing.JFrame(), true);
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
    private javax.swing.JTextField cariGuru;
    private javax.swing.JTextField cariPetugas;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSlider jSlider1;
    private javax.swing.JPanel panelNavbar;
    private javax.swing.JTable tbl_guru;
    private javax.swing.JTable tbl_petugas;
    private javax.swing.JTable tbl_siswa;
    // End of variables declaration//GEN-END:variables
   //Data Siswa
   private void loadDataSiswa(){
        int page = 1; // misalnya halaman pertama
        int entriesPerPage = 1000;
        int startIndex = (page - 1) * entriesPerPage;
        getDataSiswa(startIndex, entriesPerPage,(DefaultTableModel) tbl_siswa.getModel());

    }
    
    private void setTableModelSiswa() {
         DefaultTableModel model = (DefaultTableModel) tbl_siswa.getModel();
         model.addColumn("ID");
         model.addColumn("Nama");
         model.addColumn("Jenis Kelamin");
         model.addColumn("Alamat");  
    }
    private void getDataSiswa(int startIndex, int entriesPage, DefaultTableModel model) {
//         DefaultTableModel model = (DefaultTableModel) tbl_peminjaman.getModel();
        model.setRowCount(0);
        
        try{
            String sql ="SELECT * FROM tb_siswa LIMIT ?, ?";
           try (PreparedStatement st = conn.prepareStatement(sql)){
            st.setInt(1, startIndex);
            st.setInt(2, entriesPage);
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  IdSiswa     = rs.getString("ID_Siswa");
                String Nama         = rs.getString("Nama_Siswa");
                String Gender       = rs.getString("Jenis_Kelamin");
                String alamat       = rs.getString("Alamat");
 
                Object[] rowData = {IdSiswa,Nama,Gender,alamat};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
           }
        }catch(Exception e){
            Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
        }

    }
    private void searchDataSiswa() {
      DefaultTableModel model = (DefaultTableModel) tbl_siswa.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT * FROM tb_siswa WHERE ID_Siswa LIKE ? OR Nama_Siswa LIKE ? OR Jenis_Kelamin LIKE ? OR Alamat LIKE ?";
            PreparedStatement st = conn.prepareStatement(sql);
             st.setString(1,"%" + search + "%");
             st.setString(2,"%" + search + "%");
             st.setString(3,"%" + search + "%");
             st.setString(4,"%" + search + "%");
//             st.setString(6,"%" + cari + "%");
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String ID = rs.getString("ID_Siswa");
                String nama = rs.getString("Nama_Siswa");
                String gender = rs.getString("Jenis_Kelamin");
                String alamat  = rs.getString("Alamat");
                
                Object[] rowCari = {ID,nama,gender,alamat};
                model.addRow(rowCari);
        }
            rs.close();
            st.close();
       }catch (Exception e){
           Logger.getLogger(menuAddAnggota.class.getName()).log(Level.SEVERE,null,e);
       }         
    }
    private void actionButtonSiswa(){
    cari.addKeyListener(new KeyAdapter(){
        @Override
        public void keyReleased(KeyEvent ke) {
           searchDataSiswa(); 
        }
        
    });
    tbl_siswa.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
            pilihDataSiswa();
        }
        
    });
    cari.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
            cari.setText("");
        }
        
    });
   }
    private void pilihDataSiswa(){
        int row = tbl_siswa.getSelectedRow();
        
     id             = tbl_siswa.getValueAt(row, 0).toString();
     nama           = tbl_siswa.getValueAt(row, 1).toString();
     jenisKelamin   = tbl_siswa.getValueAt(row, 2).toString();
     alamat         = tbl_siswa.getValueAt(row, 3).toString();
     jenisData      = "Siswa"; 
     this.dispose();
    }
   //Data Guru
     private void loadDataGuru(){
        int page = 1; // misalnya halaman pertama
        int entriesPerPage = 1000;
        int startIndex = (page - 1) * entriesPerPage;
        getDataGuru(startIndex, entriesPerPage,(DefaultTableModel) tbl_guru.getModel());

    }
    
    private void setTableModelGuru() {
         DefaultTableModel model = (DefaultTableModel) tbl_guru.getModel();
         model.addColumn("ID");
         model.addColumn("Nama");
         model.addColumn("Jenis Kelamin");
         model.addColumn("Alamat");  
    }
    private void getDataGuru(int startIndex, int entriesPage, DefaultTableModel model) {
//         DefaultTableModel model = (DefaultTableModel) tbl_peminjaman.getModel();
        model.setRowCount(0);
        
        try{
            String sql ="SELECT * FROM tb_guru LIMIT ?, ?";
           try (PreparedStatement st = conn.prepareStatement(sql)){
            st.setInt(1, startIndex);
            st.setInt(2, entriesPage);
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  Idguru     = rs.getString("ID_Guru");
                String Nama         = rs.getString("Nama_guru");
                String Gender       = rs.getString("Jenis_Kelamin");
                String alamat       = rs.getString("Alamat");
 
                Object[] rowData = {Idguru,Nama,Gender,alamat};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
           }
        }catch(Exception e){
            Logger.getLogger(FromPeminjaman.class.getName()).log(Level.SEVERE,null,e);
        }

    }
    private void searchDataGuru() {
      DefaultTableModel model = (DefaultTableModel) tbl_guru.getModel();
        model.setRowCount(0);
        
        String search = cariGuru.getText();
        
        try{
            String sql = "SELECT * FROM tb_guru WHERE ID_guru LIKE ? OR Nama_Guru LIKE ? OR Jenis_Kelamin LIKE ? OR Alamat LIKE ?";
            PreparedStatement st = conn.prepareStatement(sql);
             st.setString(1,"%" + search + "%");
             st.setString(2,"%" + search + "%");
             st.setString(3,"%" + search + "%");
             st.setString(4,"%" + search + "%");
//             st.setString(6,"%" + cari + "%");
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String ID = rs.getString("ID_guru");
                String nama = rs.getString("Nama_Guru");
                String gender = rs.getString("Jenis_Kelamin");
                String alamat  = rs.getString("Alamat");
                
                Object[] rowCari = {ID,nama,gender,alamat};
                model.addRow(rowCari);
        }
            rs.close();
            st.close();
       }catch (Exception e){
           Logger.getLogger(menuAddAnggota.class.getName()).log(Level.SEVERE,null,e);
       }         
    }
    private void actionButtonGuru(){
    cariGuru.addKeyListener(new KeyAdapter(){
        @Override
        public void keyReleased(KeyEvent ke) {
           searchDataGuru(); 
        }
        
    });
    tbl_guru.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
            pilihDataGuru();
        }
        
    });
    cariGuru.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
           cariGuru.setText("");
            
        }
        
    });
   }
    private void pilihDataGuru(){
        int row = tbl_guru.getSelectedRow();
        
     id             = tbl_guru.getValueAt(row, 0).toString();
     nama           = tbl_guru.getValueAt(row, 1).toString();
     jenisKelamin   = tbl_guru.getValueAt(row, 2).toString();
     alamat         = tbl_guru.getValueAt(row, 3).toString();
     jenisData      = "Guru";
    this.dispose();
    }
// Data Petugas
     private void loadDataPetugas(){
        int page = 1; // misalnya halaman pertama
        int entriesPerPage = 1000;
        int startIndex = (page - 1) * entriesPerPage;
        getDataPetugas(startIndex, entriesPerPage,(DefaultTableModel) tbl_petugas.getModel());

    }
    
    private void setTableModelPetugas() {
         DefaultTableModel model = (DefaultTableModel) tbl_petugas.getModel();
         model.addColumn("ID");
         model.addColumn("Nama");
         model.addColumn("Jenis Kelamin");
         model.addColumn("Alamat");  
    }
    private void getDataPetugas(int startIndex, int entriesPage, DefaultTableModel model) {
//         DefaultTableModel model = (DefaultTableModel) tbl_peminjaman.getModel();
        model.setRowCount(0);
        
        try{
            String sql ="SELECT * FROM petugas LIMIT ?, ?";
           try (PreparedStatement st = conn.prepareStatement(sql)){
            st.setInt(1, startIndex);
            st.setInt(2, entriesPage);
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  Idpetugas     = rs.getString("ID_Petugas");
                String Nama         = rs.getString("Nama_Petugas");
                String Gender       = rs.getString("Jenis_Kelamin");
                String alamat       = rs.getString("Alamat");
 
                Object[] rowData = {Idpetugas,Nama,Gender,alamat};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
           }
        }catch(Exception e){
            Logger.getLogger(menuAddAnggota.class.getName()).log(Level.SEVERE,null,e);
        }

    }
    private void searchDataPetugas() {
      DefaultTableModel model = (DefaultTableModel) tbl_petugas.getModel();
        model.setRowCount(0);
        
        String search = cariPetugas.getText();
        
        try{
            String sql = "SELECT * FROM petugas WHERE ID_Petugas LIKE ? OR Nama_Petugas LIKE ? OR Jenis_Kelamin LIKE ? OR Alamat LIKE ?";
            PreparedStatement st = conn.prepareStatement(sql);
             st.setString(1,"%" + search + "%");
             st.setString(2,"%" + search + "%");
             st.setString(3,"%" + search + "%");
             st.setString(4,"%" + search + "%");
//             st.setString(6,"%" + cari + "%");
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String ID = rs.getString("ID_Petugas");
                String nama = rs.getString("Nama_Petugas");
                String gender = rs.getString("Jenis_Kelamin");
                String alamat  = rs.getString("Alamat");
                
                Object[] rowCari = {ID,nama,gender,alamat};
                model.addRow(rowCari);
        }
            rs.close();
            st.close();
       }catch (Exception e){
           Logger.getLogger(menuAddAnggota.class.getName()).log(Level.SEVERE,null,e);
       }         
    }
    private void actionButtonPetugas(){
    cariPetugas.addKeyListener(new KeyAdapter(){
        @Override
        public void keyReleased(KeyEvent ke) {
           searchDataPetugas(); 
        }
        
    });
    
    tbl_petugas.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
            pilihDataPetugas();
        }
        
    });
    cariPetugas.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
            cariPetugas.setText("");
        }
        
    });
   }
    private void pilihDataPetugas(){
        int row = tbl_petugas.getSelectedRow();
        
     id                     = tbl_petugas.getValueAt(row, 0).toString();
     nama                   = tbl_petugas.getValueAt(row, 1).toString();
     jenisKelamin           = tbl_petugas.getValueAt(row, 2).toString();
     alamat                 = tbl_petugas.getValueAt(row, 3).toString();
     jenisData              = "Petugas";
     this.dispose();
    }
}