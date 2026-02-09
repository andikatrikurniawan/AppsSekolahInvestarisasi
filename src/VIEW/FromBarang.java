package VIEW;
import java.sql.Connection;
import Connect.Koneksi;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class FromBarang extends javax.swing.JPanel {
    private static Connection conn;
    
    public FromBarang() {
        initComponents();
        conn = Koneksi.getConnection();
        this.getData();
    }
     private void getData() {
         DefaultTableModel model = (DefaultTableModel) tbl_Barang.getModel();
        model.setRowCount(0);
        
        try{
            String sql ="SELECT * FROM tb_barang";
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String kode     = rs.getString("Kode_Barang");
                String barang    = rs.getString("Nama_Barang");
                String tggl   = rs.getString("Tggl_Perolehan");
                String bahan = rs.getString("Bahan");
                String merek = rs.getString("Merek");
                String harga = rs.getString("Harga");
                String kondisi = rs.getString("Kondisi");
                int stok       = rs.getInt("Stok");
                
                Object[] rowData = {kode,barang,tggl,bahan,merek,harga,kondisi,stok};
                model.addRow(rowData);
            }
            rs.close();
            st.close();
        }catch(Exception e){
            Logger.getLogger(FromBarang.class.getName()).log(Level.SEVERE,null,e);
        }
        btn_delete.setVisible(false);
        btn_refresh.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dateChooser = new com.raven.datechooser.DateChooser();
        panelMain = new javax.swing.JPanel();
        panelView = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_Barang = new javax.swing.JTable();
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
        txt_Kd = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txt_namaBarang = new javax.swing.JTextField();
        txt_tgglPeroleh = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        btn_date = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        cb_bahan = new javax.swing.JComboBox<>();
        txt_merek = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        txt_harga = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        cb_kondisi = new javax.swing.JComboBox<>();
        jLabel28 = new javax.swing.JLabel();
        txt_stok = new javax.swing.JTextField();
        btn_save = new javax.swing.JButton();
        btn_batal = new javax.swing.JButton();

        dateChooser.setDateFormat("yyyy-MM-dd");
        dateChooser.setTextRefernce(txt_tgglPeroleh);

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
        jLabel2.setText("MASTER > BARANG");

        tbl_Barang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Kode Barang", "Nama Barang", "Tanggal Peroleh", "Bahan", "Merek", "Harga", "Kondisi", "Stok"
            }
        ));
        tbl_Barang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_BarangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_Barang);

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 255));
        jLabel3.setText("Data Barang");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/gudang.png"))); // NOI18N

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
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 846, Short.MAX_VALUE))
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addGap(33, 33, 33)
                                .addComponent(btn_tambah)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btn_delete)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btn_refresh)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cari, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelViewLayout.createSequentialGroup()
                                .addGap(20, 20, 20)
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
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_tambah, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_delete, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(cari, javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 670, Short.MAX_VALUE)
                .addGap(26, 26, 26))
        );

        panelMain.add(panelView, "card2");

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(886, 504));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/laptop.png"))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Serif", 1, 10)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(204, 204, 255));
        jLabel7.setText("MASTER > BARANG");

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/barang-32.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 51, 255));
        jLabel8.setText("Tambah Data Barang");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(51, 51, 255));
        jLabel16.setText("Kode Barang");

        txt_Kd.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_Kd.setForeground(new java.awt.Color(51, 51, 51));

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(51, 51, 255));
        jLabel17.setText("Nama Barang");

        txt_namaBarang.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_namaBarang.setForeground(new java.awt.Color(51, 51, 51));

        txt_tgglPeroleh.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_tgglPeroleh.setForeground(new java.awt.Color(51, 51, 51));

        jLabel21.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(51, 51, 255));
        jLabel21.setText("Tanggal Perolehan");

        btn_date.setText("jButton1");
        btn_date.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dateActionPerformed(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(51, 51, 255));
        jLabel23.setText("Bahan");

        jLabel24.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(51, 51, 255));
        jLabel24.setText("Merek");

        cb_bahan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Bahan*", "Plastik", "Kayu", "Besi", "Campuran", "Kertas" }));

        txt_merek.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_merek.setForeground(new java.awt.Color(51, 51, 51));

        jLabel26.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(51, 51, 255));
        jLabel26.setText("Harga");

        txt_harga.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_harga.setForeground(new java.awt.Color(51, 51, 51));

        jLabel27.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(51, 51, 255));
        jLabel27.setText("Kondisi");

        cb_kondisi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Kondisi*", "Baik", "Rusak Ringan", "Rusak Berat" }));

        jLabel28.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(51, 51, 255));
        jLabel28.setText("Stok");

        txt_stok.setFont(new java.awt.Font("Serif", 3, 11)); // NOI18N
        txt_stok.setForeground(new java.awt.Color(51, 51, 51));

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
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 527, Short.MAX_VALUE)
                        .addComponent(jLabel6))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btn_save)
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel24)
                                .addComponent(jLabel17)
                                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel26)
                                .addComponent(jLabel27)
                                .addComponent(jLabel28, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(48, 48, 48)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_harga)
                                    .addComponent(txt_Kd)
                                    .addComponent(txt_namaBarang)
                                    .addComponent(cb_kondisi, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txt_stok)
                                    .addComponent(txt_tgglPeroleh, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(cb_bahan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txt_merek, javax.swing.GroupLayout.Alignment.TRAILING)))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(btn_batal)
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(btn_date, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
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
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_batal, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_Kd, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_namaBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_tgglPeroleh, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_date, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cb_bahan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_merek, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_harga, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cb_kondisi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_stok, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(338, 338, 338))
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
      
      txt_Kd.setText(setKodeBarang());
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
        txt_Kd.setText(setKodeBarang());
    }//GEN-LAST:event_btn_saveActionPerformed

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_refreshActionPerformed
       panelMain.removeAll();
       panelMain.add(new FromBarang());
       panelMain.repaint();
       panelMain.revalidate();
    }//GEN-LAST:event_btn_refreshActionPerformed

    private void btn_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batalActionPerformed
        panelMain.removeAll();
        panelMain.add(new FromBarang());
        panelMain.repaint();
        panelMain.revalidate();
    }//GEN-LAST:event_btn_batalActionPerformed

    private void btn_dateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dateActionPerformed
       dateChooser.showPopup();
    }//GEN-LAST:event_btn_dateActionPerformed

    private void tbl_BarangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_BarangMouseClicked
      if(btn_tambah.getText().equals("Tambah")){
          btn_tambah.setText("Edit");
          btn_delete.setVisible(true);
          btn_refresh.setVisible(true);
      }
    }//GEN-LAST:event_tbl_BarangMouseClicked

    private void btn_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_deleteActionPerformed
      int baris = tbl_Barang.getSelectedRow();
      int confirm = JOptionPane.showConfirmDialog(this,"Apakah Anda Yakin Ingin Menghapus Data Ini?","Konfirmasi",JOptionPane.YES_NO_OPTION);
      if(confirm == JOptionPane.YES_NO_OPTION){
          String Kode = tbl_Barang.getValueAt(baris, 0).toString();
         
          try{
              String sql ="DELETE FROM tb_barang WHERE Kode_Barang=?";
              PreparedStatement st = conn.prepareStatement(sql);
              st.setString(1,Kode);
              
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
    private String setKodeBarang(){
        String urutan = null;
        Date now = new Date();
        SimpleDateFormat noFormat = new SimpleDateFormat("yyMM");
        String no = noFormat.format(now);
        
        String sql = "SELECT RIGHT(Kode_Barang, 3) AS Nomor " + 
                     "FROM tb_barang " + "WHERE Kode_Barang LIKE 'KB" + no + "%' " +
                     "ORDER BY Kode_Barang DESC " + 
                     "LIMIT 1";
        try(PreparedStatement st = conn.prepareStatement(sql)){
            ResultSet rs = st.executeQuery();
            if(rs.next()){
                int nomor = Integer.parseInt(rs.getString("Nomor")) +1;
                urutan = "KB" + no + String.format("%03d", nomor);
            }else{
                urutan = "KB" + no + "001";
            }
        }catch(SQLException e){
            java.util.logging.Logger.getLogger(FromBarang.class.getName()).log(Level.SEVERE, null, e);
        }
        return urutan;
    }
    
    private void resetForm() {
       txt_Kd.setText("");
       txt_namaBarang.setText(""); 
       txt_tgglPeroleh.setText("");
       cb_bahan.setSelectedIndex(0);
       txt_merek.setText("");
       txt_harga.setText("");
       cb_kondisi.setSelectedIndex(0);
       txt_stok.setText("");
       
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_date;
    private javax.swing.JButton btn_delete;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JTextField cari;
    private javax.swing.JComboBox<String> cb_bahan;
    private javax.swing.JComboBox<String> cb_kondisi;
    private com.raven.datechooser.DateChooser dateChooser;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelAdd;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.JTable tbl_Barang;
    private javax.swing.JTextField txt_Kd;
    private javax.swing.JTextField txt_harga;
    private javax.swing.JTextField txt_merek;
    private javax.swing.JTextField txt_namaBarang;
    private javax.swing.JTextField txt_stok;
    private javax.swing.JTextField txt_tgglPeroleh;
    // End of variables declaration//GEN-END:variables

    private void showPanel(){
       panelMain.removeAll();
       panelMain.add(new FromBarang());
       panelMain.repaint();
       panelMain.revalidate();
    }
    private void insertData() {
        String kode = txt_Kd.getText();
       String barang = txt_namaBarang.getText();
       String tggl_peroleh = txt_tgglPeroleh.getText();
       int bahan = cb_bahan.getSelectedIndex();
       String merek = txt_merek.getText();
       String harga = txt_harga.getText();
       int kondisi = cb_kondisi.getSelectedIndex();
       String stok = txt_stok.getText();
       
       if(kode.isEmpty() || barang.isEmpty() || tggl_peroleh.isEmpty()|| merek.isEmpty() || harga.isEmpty()|| stok.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
       try{
           String sql = "INSERT INTO tb_barang values(?,?,?,?,?,?,?,?)";
           PreparedStatement st = conn.prepareStatement(sql);
           st.setString(1,txt_Kd.getText());
           st.setString(2, txt_namaBarang.getText());
           st.setString(3,txt_tgglPeroleh.getText());
           st.setInt(4, bahan);
           st.setString(5, merek);
           st.setString(6, harga);
           st.setInt(7, kondisi);
           st.setString(8, stok);
           
           st.execute();
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Simpan");
            resetForm();
            getData();
       }catch(Exception e){
           Logger.getLogger(FromBarang.class.getName()).log(Level.SEVERE,null,e);
       }
    }

    private void dataTabel() {
          panelView.setVisible(true);
          panelAdd.setVisible(true);
          
          int row = tbl_Barang.getSelectedRow();
          jLabel8.setText("Edit Data Tata Usaha");
          
          txt_Kd.setEnabled(false);
          
          txt_Kd.setText(tbl_Barang.getValueAt(row, 0).toString());
           txt_namaBarang.setText(tbl_Barang.getValueAt(row, 1).toString());
            txt_tgglPeroleh.setText(tbl_Barang.getValueAt(row, 2).toString());
            cb_bahan.setSelectedItem(tbl_Barang.getValueAt(row, 3).toString());
            txt_merek.setText(tbl_Barang.getValueAt(row, 4).toString());
            txt_harga.setText(tbl_Barang.getValueAt(row, 5).toString());
            cb_kondisi.setSelectedItem(tbl_Barang.getValueAt(row, 6).toString());
            txt_stok.setText(tbl_Barang.getValueAt(row, 7).toString());
            
    }

    
    private void updateData() {
       String Kode = txt_Kd.getText();
       String Nama = txt_namaBarang.getText();
       String peroleh = txt_tgglPeroleh.getText();
       int bahan = cb_bahan.getSelectedIndex();
       String merek = txt_merek.getText();
       String harga = txt_harga.getText();
       int kondisi = cb_kondisi.getSelectedIndex();
       int stok = Integer.parseInt(txt_stok.getText());
       
       if(Kode.isEmpty() || Nama.isEmpty() || peroleh.isEmpty()|| merek.isEmpty()|| harga.isEmpty()){
           JOptionPane.showMessageDialog(this, "Semua Kolom Harus Diisi!!","Validasi",JOptionPane.ERROR_MESSAGE);
           return;
       }
       try{
           String sql = "UPDATE tb_barang SET Nama_Barang=?, Tggl_Perolehan=?, Bahan=?, Merek=? , Harga=? ,"
                   + " Kondisi=? ,Stok=? WHERE Kode_Barang=?";
           PreparedStatement st = conn.prepareStatement(sql);
           st.setString(1, Nama);
           st.setString(2,peroleh);
           st.setInt(3,bahan);
           st.setString(4,merek);
           st.setString(5, harga);
           st.setInt(6, kondisi);
           st.setInt(7, stok);
           st.setString(8, Kode);
           int rowUpdate = st.executeUpdate();
           if(rowUpdate > 0){
            JOptionPane.showMessageDialog(this, "Data Berhasil Di Update");
            resetForm();
            getData();
            showPanel();
           }
            
       }catch(Exception e){
           Logger.getLogger(FromBarang.class.getName()).log(Level.SEVERE,null,e);
       }
    }

    private void searchData() {
      DefaultTableModel model = (DefaultTableModel) tbl_Barang.getModel();
        model.setRowCount(0);
        
        String search = cari.getText();
        
        try{
            String sql = "SELECT * FROM tb_barang WHERE Kode_Barang LiKE ? OR Nama_Barang LIKE ? OR Tggl_Perolehan LIKE ? OR Merek LIKE ? OR Harga LIKE ? OR Kondisi LIKE ?";
            PreparedStatement st = conn.prepareStatement(sql);
             st.setString(1,"%" + search + "%");
             st.setString(2,"%" + search + "%");
             st.setString(3,"%" + search + "%");
             st.setString(4,"%" + search + "%");
             st.setString(5,"%" + search + "%");
             st.setString(6,"%" + cari + "%");
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                String  Kode     = rs.getString("Kode_Barang");
                String Nama    = rs.getString("Nama_Barang");
                String Tggl = rs.getString("Tggl_Perolehan");
                String Bahan  = rs.getString("Bahan");
                String Merek = rs.getString("Merek");
                String harga = rs.getString("Harga");
                String kondisi = rs.getString("Kondisi");
                String stok = rs.getString("Stok");
                
                
                Object[] rowCari = {Kode,Nama,Tggl,Bahan,Merek,harga,kondisi,stok};
                model.addRow(rowCari);
        }
            rs.close();
            st.close();
       }catch (Exception e){
           Logger.getLogger(FromBarang.class.getName()).log(Level.SEVERE,null,e);
       }         
    }

    
}
