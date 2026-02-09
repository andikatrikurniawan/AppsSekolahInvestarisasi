package VIEW;
import Connect.Koneksi;
import java.awt.event.KeyEvent;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;


public class LOGIN extends javax.swing.JFrame {
    private static Connection conn;
    private boolean isPasswordVisible = false;
    public LOGIN() {
        initComponents();
        setTitle("LOGIN");
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        conn = Koneksi.getConnection();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_Dasar = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txt_user = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        pass = new javax.swing.JPasswordField();
        show_pass = new javax.swing.JCheckBox();
        jLabel7 = new javax.swing.JLabel();
        btn_login = new javax.swing.JButton();
        btn_logout = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panel_Dasar.setBackground(new java.awt.Color(255, 255, 255));
        panel_Dasar.setPreferredSize(new java.awt.Dimension(1145, 626));

        jPanel1.setBackground(new java.awt.Color(0, 102, 255));

        jLabel1.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 255, 255));
        jLabel1.setText("Hello,");

        jLabel2.setFont(new java.awt.Font("Serif", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(153, 255, 255));
        jLabel2.setText("Welcome To My School");

        jLabel3.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(153, 255, 255));
        jLabel3.setText("Username");

        txt_user.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_userKeyTyped(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(153, 255, 255));
        jLabel4.setText("Password");

        pass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                passMouseClicked(evt);
            }
        });
        pass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                passKeyTyped(evt);
            }
        });

        show_pass.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        show_pass.setText("Show Password");
        show_pass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                show_passMouseClicked(evt);
            }
        });

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logociracas.png"))); // NOI18N

        btn_login.setBackground(new java.awt.Color(255, 255, 0));
        btn_login.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        btn_login.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/login.png"))); // NOI18N
        btn_login.setText("Login");
        btn_login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_loginActionPerformed(evt);
            }
        });
        btn_login.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                btn_loginKeyTyped(evt);
            }
        });

        btn_logout.setBackground(new java.awt.Color(255, 51, 51));
        btn_logout.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        btn_logout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/img.icons8_3.png"))); // NOI18N
        btn_logout.setText("LogOut");
        btn_logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_logoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btn_login)
                        .addGap(43, 43, 43)
                        .addComponent(btn_logout)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(362, 362, 362))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(368, 368, 368))
                            .addComponent(txt_user)
                            .addComponent(pass)
                            .addComponent(jLabel1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jLabel2)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 268, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(show_pass)
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel1)
                        .addGap(0, 0, 0)
                        .addComponent(jLabel2)
                        .addGap(45, 45, 45)
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_user, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10)
                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pass, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(show_pass, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(52, 52, 52)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_login, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_logout, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(238, 238, 238))
        );

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/bbb.jpg"))); // NOI18N
        jLabel6.setLabelFor(jLabel6);
        jLabel6.setToolTipText("");

        javax.swing.GroupLayout panel_DasarLayout = new javax.swing.GroupLayout(panel_Dasar);
        panel_Dasar.setLayout(panel_DasarLayout);
        panel_DasarLayout.setHorizontalGroup(
            panel_DasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_DasarLayout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 383, Short.MAX_VALUE)
                .addContainerGap())
        );
        panel_DasarLayout.setVerticalGroup(
            panel_DasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_DasarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel_DasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        getContentPane().add(panel_Dasar, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_loginActionPerformed
        prosesLogin();
    }//GEN-LAST:event_btn_loginActionPerformed

    private void btn_LogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_LogoutActionPerformed
     
    }//GEN-LAST:event_btn_LogoutActionPerformed

    private void passMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_passMouseClicked
        pass.setText("");
    }//GEN-LAST:event_passMouseClicked

    private void txt_userKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_userKeyTyped
        if (evt.getKeyChar()== evt.VK_ENTER)pass.requestFocus();
    }//GEN-LAST:event_txt_userKeyTyped

    private void passKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_passKeyTyped
        if (evt.getKeyChar()== evt.VK_ENTER)btn_login.requestFocus();
    }//GEN-LAST:event_passKeyTyped

    private void btn_loginKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btn_loginKeyTyped
        prosesLogin();
    }//GEN-LAST:event_btn_loginKeyTyped

    private void show_passMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_show_passMouseClicked
        
        if (isPasswordVisible) {
        pass.setEchoChar('*'); // Menyembunyikan password
        show_pass.setText("Show Password");
        isPasswordVisible = false;
    } else {
        pass.setEchoChar((char) 0); // Menampilkan password
        show_pass.setText("Hide Password");
        isPasswordVisible = true;
    }
    }//GEN-LAST:event_show_passMouseClicked

    private void btn_logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_logoutActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this,"Apakah Anda Yakin Ingin logout?","Konfirmasi",JOptionPane.YES_NO_OPTION);
      if(confirm == JOptionPane.YES_NO_OPTION){
          System.exit(confirm);
      }else{
          System.out.println(confirm == JOptionPane.NO_OPTION);
          LOGIN login =new LOGIN();
                login.setVisible(true);
                login.pack();
                this.dispose();
                login.setExtendedState(JFrame.MAXIMIZED_BOTH);
      }
    }//GEN-LAST:event_btn_logoutActionPerformed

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
            java.util.logging.Logger.getLogger(LOGIN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LOGIN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LOGIN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LOGIN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LOGIN().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_login;
    private javax.swing.JButton btn_logout;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel panel_Dasar;
    private javax.swing.JPasswordField pass;
    private javax.swing.JCheckBox show_pass;
    private javax.swing.JTextField txt_user;
    // End of variables declaration//GEN-END:variables

//    private void loginData() {
//      String user = txt_user.getText();
//         String password = String.valueOf(pass.getPassword());
//       
//       if(user.isEmpty() || password.isEmpty()){
//           JOptionPane.showMessageDialog(this, "everything must be filled in first!!","Warning",JOptionPane.ERROR_MESSAGE);
//           return;
//       }
//       
//       String uname = txt_user.getText();
//       String pwd= String.valueOf(pass.getPassword());
//       PreparedStatement ps;
//       ResultSet rs;
//      
//       try{
//           String sql ="SELECT * FROM `login` WHERE `Username`=? AND `Password`=?";
//           ps = Koneksi.getConnection().prepareStatement(sql);
//          
//           ps.setString(1, uname);
//           ps.setString(2, pwd);
//           rs = ps.executeQuery();
//          
//           if(rs.next()){
//               JOptionPane.showMessageDialog(this, "Login Berhasil");
//               HomeDashbord home =new HomeDashbord();
//                home.setVisible(true);
//                home.pack();
//                this.dispose();
//               resetfrom();
//               getData();
//              
//           }else{
//               JOptionPane.showMessageDialog(this, "Username Dan Password Salah","Warning",JOptionPane.ERROR_MESSAGE);
//           }
//          
//       }catch(SQLException ex){
//           Logger.getLogger(LOGIN.class.getName()).log(Level.SEVERE,null,ex);
//       }  
//    }
private void resetfrom(){
        txt_user.setText("");
        pass.setText("");
}
private String getMD5Java(String message){
         String digest = null;
         try{
             MessageDigest md = MessageDigest.getInstance("MD5");
             byte[] hash = md.digest(message.getBytes("UTF-8"));
             
             StringBuilder sb = new StringBuilder(2 * hash.length);
             for(byte b : hash){
                 sb.append(String.format("%02x", b & 0xff));
             }
             digest = sb.toString();
         }catch(Exception e){
             Logger.getLogger(LOGIN.class.getName()).log(Level.SEVERE,null,e);
         }
         return digest;
}
private boolean validasiInput(){
         boolean valid = false;
         if(txt_user.getText().trim().isEmpty()){
             JOptionPane.showMessageDialog(this, "Username Tidak Boleh Kosong");
         }else if(pass.getText().trim().isEmpty()){
             JOptionPane.showMessageDialog(this, "Password Tidak Boleh Kosong");
         }else{
             valid = true;
        }
         
         return valid;
}
private Map<String, String> checkLogin(String username, String password){
         Map<String, String> result = new HashMap<>();
         if(conn != null){
             try{
                 String sql = "SELECT * FROM login WHERE Username=? AND Password=?";
                 PreparedStatement st = conn.prepareStatement(sql);
                 st.setString(1, username);
                 st.setString(2, password);
                 
                 ResultSet rs = st.executeQuery();
                 if(rs.next()){
                     result.put("ID_User", rs.getString("ID_User"));
                     result.put("Nama_User", rs.getString("Nama_User"));
                     result.put("Level", rs.getString("Level"));
                     return result;
                 }
             }catch(SQLException e){
                 e.printStackTrace();
             }
         }
         return null; // Mengembalikan Null Jika login Gagal
}
private void prosesLogin(){
         if(validasiInput()){
             String username = txt_user.getText();
             String password = new String(pass.getPassword());
             String hashedpass = getMD5Java(password);
             
             Map<String, String> loginResult = checkLogin(username, hashedpass);
             
             if(loginResult != null){
                 String userID = loginResult.get("ID_User");
                 String namaUser = loginResult.get("Nama_User");
                 String levelUser = loginResult.get("Level");
                 
                 JOptionPane.showMessageDialog(this, "Login Berhasil");
                 HomeDashbord home = new HomeDashbord(userID, namaUser,levelUser);
                 home.setVisible(true);
                 home.revalidate();
                 
                 dispose();
                 resetfrom();
             }else{
                 JOptionPane.showMessageDialog(this, "Username and Password Salah","PESAN",JOptionPane.INFORMATION_MESSAGE);
             }
         }
     }
}
