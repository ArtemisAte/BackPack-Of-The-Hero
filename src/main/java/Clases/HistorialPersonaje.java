/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Clases;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Athenea
 */
public class HistorialPersonaje extends javax.swing.JFrame {
    
   private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HistorialPersonaje.class.getName());

    public HistorialPersonaje() {
        initComponents();
        actualizarTabla();
        configurarEventos();
    }

    /**
     * Refresca la JTable con los datos actuales de la lista de personajes
     */
    public void actualizarTabla() {
        mostrarResultadosEnTabla();
    }
    
    /**
     * Método versátil para mostrar cualquier lista de personajes
     */
    private void mostrarResultadosEnTabla() {
    String[] columnas = {"Nombre", "ID", "Nivel", "Fuerza", "Poder"};
    DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

    // RECORRIDO MANUAL DE NODOS
    NodoPersonaje actual = ListaPersonajes.cabeza;
    
    while (actual != null) {
        Personaje p = actual.personaje;
        Object[] fila = {
            p.getNombre(),
            p.getId(),
            p.getNivel(),
            p.getFuerza(),
            p.getPoder()
        };
        modelo.addRow(fila);
        actual = actual.siguiente; // Avanzamos al siguiente nodo
    }
    jTable1.setModel(modelo);
    }

    /**
     * Configura los ActionListeners
     */
    private void configurarEventos() {
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);
        
        jComboBox3.addActionListener(e -> {
            if (jComboBox3.getSelectedIndex() > 0) {
                ejecutarAccionEliminar();
            }
        });
        
        // AHORA (Pon esto):
    jComboBox2.addActionListener(e -> {
        int criterio = jComboBox2.getSelectedIndex();
        if (criterio > 0) { // 0 es "Ordenar por:", 1 en adelante son los criterios
            ListaPersonajes.ordenar(criterio); // <--- ESTO ES LO QUE FALTABA
            actualizarTabla(); // Ahora sí muestra la lista ordenada
        }
    });
    }

    /**
     * Eliminar personaje seleccionado
     */
    private void ejecutarAccionEliminar() {
    int fila = jTable1.getSelectedRow();
    if (fila != -1) {
        ListaPersonajes.eliminar(fila); // Usamos el método propio
        actualizarTabla();
        JOptionPane.showMessageDialog(this, "Personaje eliminado.");
    }
    }

    /**
     * LÓGICA DE BÚSQUEDA
     */
private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {
        int criterio = jComboBox1.getSelectedIndex();
        // Si selecciona "Buscar por:" (índice 0), reseteamos la tabla
        if (criterio == 0) {
            actualizarTabla();
            return;
        }

        String busqueda = JOptionPane.showInputDialog(this, "Introduce el término de búsqueda:");
        
        if (busqueda != null && !busqueda.isEmpty()) {
            
            // Preparamos un nuevo modelo para mostrar SOLO los resultados encontrados
            String[] columnas = {"Nombre", "ID", "Nivel", "Fuerza", "Poder"};
            DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
            boolean encontradoAlgunaCoincidencia = false;
            
            // --- INICIO RECORRIDO MANUAL (Sin for-each) ---
            NodoPersonaje actual = ListaPersonajes.cabeza; // Empezamos desde la cabeza
            
            while (actual != null) {
                Personaje p = actual.personaje;
                boolean coincide = false;
                
                // Lógica de comparación
                switch(criterio) {
                    case 1: // Nombre
                        coincide = p.getNombre().toLowerCase().contains(busqueda.toLowerCase());
                        break;
                    case 2: // ID
                        coincide = p.getId().equalsIgnoreCase(busqueda);
                        break;
                    case 3: // Nivel
                        try {
                            int nivelBuscado = Integer.parseInt(busqueda);
                            coincide = p.getNivel() == nivelBuscado;
                        } catch (NumberFormatException e) {
                            // Ignoramos error aquí para no interrumpir el bucle
                        }
                        break;
                    case 4: // Fuerza
                        try {
                            int fuerzaBuscada = Integer.parseInt(busqueda);
                            coincide = p.getFuerza() == fuerzaBuscada;
                        } catch (NumberFormatException e) {
                            // Ignoramos error
                        }
                        break;
                }
                
                // Si coincide, lo agregamos directamente a la tabla visual
                if (coincide) {
                    Object[] fila = {
                        p.getNombre(),
                        p.getId(),
                        p.getNivel(),
                        p.getFuerza(),
                        p.getPoder()
                    };
                    modelo.addRow(fila);
                    encontradoAlgunaCoincidencia = true;
                }
                
                actual = actual.siguiente; // ¡Importante! Avanzar al siguiente nodo
            }
            // --- FIN RECORRIDO MANUAL ---
            
            if (!encontradoAlgunaCoincidencia) {
                JOptionPane.showMessageDialog(this, "No se encontraron personajes con ese criterio.");
                actualizarTabla(); // Restauramos la tabla completa
            } else {
                jTable1.setModel(modelo); // Mostramos solo los filtrados
            }
        }
        jComboBox1.setSelectedIndex(0);
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jComboBox1 = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jComboBox3 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(19, 78, 74));

        jPanel1.setBackground(new java.awt.Color(19, 78, 74));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(3, 3, 3, 3, new java.awt.Color(102, 51, 0)));

        jLabel1.setFont(new java.awt.Font("SimSun-ExtG", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Historial Personaje");

        jTable1.setBackground(new java.awt.Color(204, 204, 255));
        jTable1.setBorder(javax.swing.BorderFactory.createMatteBorder(3, 3, 3, 3, new java.awt.Color(102, 51, 0)));
        jTable1.setFont(new java.awt.Font("SimSun-ExtG", 1, 14)); // NOI18N
        jTable1.setForeground(new java.awt.Color(204, 204, 255));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nombre", "ID", "Nivel", "Fuerza"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable1.setAutoscrolls(false);
        jScrollPane1.setViewportView(jTable1);

        jComboBox1.setBackground(new java.awt.Color(204, 204, 255));
        jComboBox1.setFont(new java.awt.Font("SimSun-ExtG", 0, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Buscar por:", "Nombre", "ID", "Nivel", "Fuerza" }));
        jComboBox1.setBorder(javax.swing.BorderFactory.createMatteBorder(3, 3, 3, 3, new java.awt.Color(102, 51, 0)));

        jComboBox2.setBackground(new java.awt.Color(204, 204, 255));
        jComboBox2.setFont(new java.awt.Font("SimSun-ExtG", 0, 14)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ordenar por:", "Nombre", "ID", "Nivel", "Fuerza" }));
        jComboBox2.setBorder(javax.swing.BorderFactory.createMatteBorder(3, 3, 3, 3, new java.awt.Color(102, 51, 0)));

        jComboBox3.setBackground(new java.awt.Color(204, 204, 255));
        jComboBox3.setFont(new java.awt.Font("SimSun-ExtG", 0, 14)); // NOI18N
        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Eliminar por:", "Nombre", "ID", "Nivel", "Fuerza" }));
        jComboBox3.setBorder(javax.swing.BorderFactory.createMatteBorder(3, 3, 3, 3, new java.awt.Color(102, 51, 0)));
        jComboBox3.addActionListener(this::jComboBox3ActionPerformed);

        jButton1.setFont(new java.awt.Font("SimSun-ExtG", 0, 12)); // NOI18N
        jButton1.setText("Volver Menu");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jButton1)))
                .addContainerGap(48, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 379, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(jLabel1)
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE, false)
                    .addComponent(jComboBox2)
                    .addComponent(jComboBox3)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        Menu pantPrint = new Menu();
        pantPrint.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jComboBox3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox3ActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new HistorialPersonaje().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
