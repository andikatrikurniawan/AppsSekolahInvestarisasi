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
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

public class LaporanDataSiswa extends javax.swing.JPanel {
    private static Connection conn;
    public LaporanDataSiswa() {
        initComponents();
        conn = Koneksi.getConnection();
        setTableModel();
        actionButton();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dateChooserMulai = new com.raven.datechooser.DateChooser();
        dateChooserAkhir = new com.raven.datechooser.DateChooser();
        panelMain = new javax.swing.JPanel();
        panelView = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblData = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btn_show = new javax.swing.JButton();
        btn_print = new javax.swing.JButton();
        btn_cancel = new javax.swing.JButton();
        cari = new javax.swing.JTextField();

        dateChooserMulai.setDateFormat("yyyy-MM-dd");

        dateChooserAkhir.setDateFormat("yyyy-MM-dd");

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
        jLabel2.setText("REPORT > SISWA");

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
        jLabel3.setText("Laporan Data Siswa");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/report_1.png"))); // NOI18N

        btn_show.setBackground(new java.awt.Color(51, 153, 255));
        btn_show.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_show.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_4.png"))); // NOI18N
        btn_show.setText("Lihat");

        btn_print.setBackground(new java.awt.Color(102, 255, 51));
        btn_print.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btn_print.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/printer.png"))); // NOI18N
        btn_print.setText("Print");

        btn_cancel.setBackground(new java.awt.Color(255, 102, 102));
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
            .addGroup(panelViewLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 907, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelViewLayout.createSequentialGroup()
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3))
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addComponent(btn_show)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btn_print)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btn_cancel)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2))
                            .addComponent(cari))))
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
                .addGap(34, 34, 34)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_show, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_print, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(cari))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(51, Short.MAX_VALUE))
        );

        panelMain.add(panelView, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cancel;
    private javax.swing.JButton btn_print;
    private javax.swing.JButton btn_show;
    private javax.swing.JTextField cari;
    private com.raven.datechooser.DateChooser dateChooserAkhir;
    private com.raven.datechooser.DateChooser dateChooserMulai;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.JTable tblData;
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
          tblData.addMouseListener(new MouseAdapter(){
        @Override
        public void mouseClicked(MouseEvent e) {
            if(btn_print.getText().equals("Print")){
               btn_print.setText("Kartu");
           }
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
                panelMain.add(new LaporanDataSiswa());
                panelMain.repaint();
                panelMain.revalidate();
                showPanel();
                loadData();
        }
     });
        btn_print.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if(btn_print.getText().equals("Print")){
                cetakLaporan();
           }else if(btn_print.getText().equals("Kartu")){
                cetakKartu();
        }
        }
     });
    }
    private void showPanel(){
       panelMain.removeAll();
       panelMain.add(new LaporanDataSiswa());
       panelMain.repaint();
       panelMain.revalidate();
    }
    private void loadData(){
        int page = 1; // misalnya halaman pertama
        int entriesPerPage = 1000;
        int startIndex = (page - 1) * entriesPerPage;
        getData((DefaultTableModel) tblData.getModel());
    }
    private void setTableModel(){
        DefaultTableModel model = (DefaultTableModel) tblData.getModel();
        
         model.addColumn("ID");
         model.addColumn("Nama");
         model.addColumn("Kelas");
         model.addColumn("Umur");
         model.addColumn("Jenis Kelamin");
         model.addColumn("Tanggal Lahir");
         model.addColumn("Alamat");
    }
     private void getData(DefaultTableModel model) {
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
        }catch(Exception e){
            Logger.getLogger(LaporanDataSiswa.class.getName()).log(Level.SEVERE,null,e);
        }
  }
    private void searchData() {
      DefaultTableModel model = (DefaultTableModel) tblData.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT * FROM tb_siswa WHERE ID_Siswa LiKE ? OR Nama_Siswa LIKE ? OR Kelas LIKE ? "
                        + "OR Umur LIKE ? OR Jenis_Kelamin LIKE ? OR Alamat LIKE ?";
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
           Logger.getLogger(LaporanDataSiswa.class.getName()).log(Level.SEVERE,null,e);
       }         
    }
    private void cetakLaporan(){
        
        try{
            String reportpath = "src/report/LaporanSiswa.jasper";
            
            HashMap<String, Object> parameters = new HashMap<>();
            
            JasperPrint print = JasperFillManager.fillReport(reportpath, parameters, conn);
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setExtendedState(JasperViewer.MAXIMIZED_BOTH);
            viewer.setVisible(true);
            
        }catch(Exception e){
            e.printStackTrace();
        }
    }
     private void cetakKartu() {
    int row = tblData.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Silakan pilih data dulu!");
        return;
    }

    String ID = tblData.getValueAt(row, 0).toString();

    try {
        String reportPath = "src/report/CardSiswa.jasper";

        Map<String, Object> parameters = new HashMap<>();
        // Sesuaikan dengan nama parameter di report (.jrxml)
        parameters.put("id", ID);

        JasperPrint print = JasperFillManager.fillReport(reportPath, parameters, conn);
        JasperViewer viewer = new JasperViewer(print, false);
        viewer.setExtendedState(JasperViewer.MAXIMIZED_BOTH);
        viewer.setVisible(true);

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Gagal mencetak: " + e.getMessage());
    }
}

}
