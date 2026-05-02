/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Terakhir;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author aspep
 */
public class FormPencarian extends javax.swing.JFrame {
    private DefaultTableModel tableModel;
    private MahasiswaDAO dao = new MahasiswaDAO();


    /**
     * Creates new form FormPencarian
     */
    public FormPencarian() {
        super("Pencarian karyawan");
        initComponents();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 400);
        setLocationRelativeTo(null);
        tampilSemuaData(); // <-- Tampilkan semua data saat pertama dibuka
    }
   


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        daftarTabel = new javax.swing.JTable();
        btnisi = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btncari = new javax.swing.JToggleButton();
        btnHapus = new javax.swing.JButton();
        bntEdit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        daftarTabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "NIM", "Nama", "Kelas", "NO HP"
            }
        ));
        daftarTabel.setToolTipText("");
        jScrollPane1.setViewportView(daftarTabel);

        jLabel1.setFont(new java.awt.Font("Yu Gothic Light", 1, 24)); // NOI18N
        jLabel1.setText("  DATA MAHASISWA");

        jLabel2.setText("Cari Data");

        btncari.setText("CARI");
        btncari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncariActionPerformed(evt);
            }
        });

        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        bntEdit.setText("EDIT");
        bntEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bntEditActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addComponent(btnisi, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnHapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btncari, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(bntEdit)
                        .addGap(51, 51, 51))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btncari)
                        .addComponent(btnHapus)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(btnisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bntEdit))
                .addGap(29, 29, 29)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 418, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btncariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncariActionPerformed
       String keyword = btnisi.getText();
        List<Mahasiswa> daftar = dao.cari(keyword);

        DefaultTableModel model = (DefaultTableModel) daftarTabel.getModel();
        model.setRowCount(0); // hapus data lama

        for (Mahasiswa m : daftar) {
            Object[] row = {
                m.getNim(),
                m.getNama(),
                m.getKelas(),
                
                m.getNohp()
            };
            model.addRow(row);
        }
    }

    // ✅ FUNGSI UTAMA — Tampilkan semua data dari database
    private void tampilSemuaData() {
        List<Mahasiswa> daftar = dao.cari(""); // cari semua (kosongkan keyword)

        DefaultTableModel model = (DefaultTableModel) daftarTabel.getModel();
        model.setRowCount(0);

        for (Mahasiswa m : daftar) {
            Object[] row = {
                m.getNim(),
                m.getNama(),
                m.getKelas(),
                
                m.getNohp()
            };
            model.addRow(row);
        }
    }//GEN-LAST:event_btncariActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
    int selectedRow = daftarTabel.getSelectedRow();
    if (selectedRow >= 0) {
        String nim = daftarTabel.getValueAt(selectedRow, 0).toString();

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin hapus data NIM: " + nim + "?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            dao.hapus(nim);        // ← ini panggil method di MahasiswaDAO
            tampilSemuaData();     // ← refresh tabel
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
        }

    } else {
        JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus terlebih dahulu.");
    }

    }//GEN-LAST:event_btnHapusActionPerformed

    private void bntEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntEditActionPerformed
      int selectedRow = daftarTabel.getSelectedRow();
    if (selectedRow >= 0) {
        String nim = daftarTabel.getValueAt(selectedRow, 0).toString();
        String namaLama = daftarTabel.getValueAt(selectedRow, 1).toString();
        String kelasLama = daftarTabel.getValueAt(selectedRow, 2).toString();
        String nohpLama = daftarTabel.getValueAt(selectedRow, 3).toString();

        // Tampilkan input dialog
        String namaBaru = JOptionPane.showInputDialog(this, "Edit Nama:", namaLama);
        String kelasBaru = JOptionPane.showInputDialog(this, "Edit Kelas:", kelasLama);
        String nohpBaru = JOptionPane.showInputDialog(this, "Edit No HP:", nohpLama);

        if (namaBaru != null && kelasBaru != null && nohpBaru != null) {
            Mahasiswa m = new Mahasiswa(nim, namaBaru, kelasBaru, nohpBaru);
            dao.update(m); // ← method dari MahasiswaDAO
            tampilSemuaData(); // refresh tabel
            JOptionPane.showMessageDialog(this, "Data berhasil diperbarui.");
        }

    } else {
        JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit terlebih dahulu.");
    }

    }//GEN-LAST:event_bntEditActionPerformed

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
            java.util.logging.Logger.getLogger(FormPencarian.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormPencarian.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormPencarian.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormPencarian.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormPencarian().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bntEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JToggleButton btncari;
    private javax.swing.JTextField btnisi;
    private javax.swing.JTable daftarTabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    // End of variables declaration//GEN-END:variables
}
