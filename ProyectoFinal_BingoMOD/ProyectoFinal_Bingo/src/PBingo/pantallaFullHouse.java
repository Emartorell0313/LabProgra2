/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package PBingo;

/**
 *
 * @author Gabriel & Eduardo
 */
import java.util.Collections;
import java.util.ArrayList;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Component;
import java.awt.Image;
import javax.swing.ImageIcon;

public class pantallaFullHouse extends javax.swing.JFrame {

    //Variables para el cartón y control de números
    private int[][] carton;
    private boolean[][] cartonMarcado; 
    private final int filas = 5;
    private final int columnas = 5;
    private ArrayList<Integer> bolasDisponibles;
    private ArrayList<Integer> bolasSacadas;
        
    //Rango de números para cada columna
    private final int[] rangoMin = {1, 16, 31, 46, 61};
    private final int[] rangoMax = {15, 30, 45, 60, 75};
    
    /**
     * Creates new form panatallaFullHouse
     */
    public pantallaFullHouse() {
        initComponents();
        this.setSize(930, 650); //Tamaño ventana
        this.setLocationRelativeTo(null); //Centrar pantalla
        generarCarton();
        mostrarCarton();
        inicializarBolas();
        
        //Imagen para decorar
        ImageIcon iconoDecoracion = new ImageIcon("imagenes/decoracion.png");
        Image imgDecoracion = iconoDecoracion.getImage().getScaledInstance(150, 120, Image.SCALE_SMOOTH);
        jLabelDecoracionFH.setIcon(new ImageIcon(imgDecoracion));
    }
    
    private void inicializarBolas() {
        bolasDisponibles = new ArrayList<>();
        bolasSacadas = new ArrayList<>();

        //Llenar con numeros del 1 al 75
        for (int i = 1; i <= 75; i++) {
            bolasDisponibles.add(i);
        }
    }

    private void generarCarton() {
        carton = new int[filas][columnas];
        cartonMarcado = new boolean[filas][columnas];
    
        //Generar números para cada columna
        for (int col = 0; col < columnas; col++) {
            //Crear una lista con todos los números posibles para esta columna
            ArrayList<Integer> numerosColumna = new ArrayList<>();
            for (int num = rangoMin[col]; num <= rangoMax[col]; num++) {
                numerosColumna.add(num);
            }

            //Mezclar la lista y tomar 5 números
            Collections.shuffle(numerosColumna);

            for (int fila = 0; fila < filas; fila++) {
                //Dejar el centro libre
                if (fila == 2 && col == 2) {
                    carton[fila][col] = 0;
                    cartonMarcado[fila][col] = true;
                } else {
                    carton[fila][col] = numerosColumna.remove(0);
                    cartonMarcado[fila][col] = false;
                }
            }
        }
    }
    
    private void mostrarCarton() {
        //Limpiar el panel antes de mostrar el nuevo cartón
        panelCartonFH.removeAll();

        //Crear un layout de grid 6x5 
        panelCartonFH.setLayout(new java.awt.GridLayout(filas + 1, columnas, 4, 4));

        Color colorCarton = new Color(40, 160, 255);  // Azul para encabezado
        Color colorFree = new Color(230, 230, 230);   // Gris para FREE

        String[] letrasBingo = {"B", "I", "N", "G", "O"};

        //Primera fila: Letras BINGO
        for (int j = 0; j < columnas; j++) {
            JLabel letraLabel = new JLabel(letrasBingo[j]);
            letraLabel.setOpaque(true);
            letraLabel.setBackground(colorCarton);
            letraLabel.setForeground(Color.WHITE);
            letraLabel.setBorder(javax.swing.BorderFactory.createLineBorder(Color.BLACK, 2));
            letraLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            letraLabel.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 28));
            panelCartonFH.add(letraLabel);
        }

        //Números del cartón
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                JLabel celda = new JLabel();
                celda.setOpaque(true);

                //Fondo azul claro o gris si es free
                if (carton[i][j] == 0) {
                    celda.setText("FREE");
                    celda.setBackground(colorFree);
                } else {
                    celda.setText(String.valueOf(carton[i][j]));
                    celda.setBackground(Color.WHITE);
                }

                celda.setBorder(javax.swing.BorderFactory.createLineBorder(Color.BLACK, 2));
                celda.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                celda.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 24));

                final int filaActual = i;
                final int columnaActual = j;

                celda.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseClicked(java.awt.event.MouseEvent evt) {
                        int numero = carton[filaActual][columnaActual];

                        if (numero != 0 && !cartonMarcado[filaActual][columnaActual] && bolasSacadas.contains(numero)){
                            cartonMarcado[filaActual][columnaActual] = true;
                            actualizarVisualCarton();
                            verificarGanador();
                        } else if (numero != 0 && !bolasSacadas.contains(numero)) {
                            javax.swing.JOptionPane.showMessageDialog(pantallaFullHouse.this,"El número " + numero + " no ha salido todavía","Aviso",javax.swing.JOptionPane.WARNING_MESSAGE);
                        }
                    }
                });

                panelCartonFH.add(celda);
            }
        }

        //Actualizar la visualizacion
        panelCartonFH.revalidate();
        panelCartonFH.repaint();
    }
    
    private void marcarNumeroEnCarton(int numero) {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (carton[i][j] == numero) {
                    cartonMarcado[i][j] = true;
                    actualizarVisualCarton(); // Actualizar el carton visualmente
                    return; //Salir del método una vez encontrado
                }
            }
        }
    }
    
    private void actualizarVisualCarton() {
        Component[] componentes = panelCartonFH.getComponents();
        int index = columnas;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (index < componentes.length) {
                    JLabel celda = (JLabel) componentes[index];
                    if (cartonMarcado[i][j]) {
                        celda.setBackground(Color.GREEN); //Marcar en verde
                        celda.setForeground(Color.WHITE); //Texto blanco
                    }
                    index++;
                }
            }
        }
    }

    private void actualizarListaBolasSacadas() {
        StringBuilder lista = new StringBuilder();
        lista.append("Bolas sacadas:\n");

        for (int i = 0; i < bolasSacadas.size(); i++) {
            int bola = bolasSacadas.get(i);
            String letra = "";
            if (bola >= 1 && bola <= 15) {
                letra = "B";
            }else if (bola >= 16 && bola <= 30){ 
                letra = "I";
            }else if (bola >= 31 && bola <= 45){
                letra = "N";
            }else if (bola >= 46 && bola <= 60) 
                letra = "G";
            else if (bola >= 61 && bola <= 75){ 
                letra = "O";
            }

            lista.append(letra).append("-").append(bola);

            //Nueva línea cada 3 bolas
            if ((i + 1) % 3 == 0) lista.append("\n");
            else lista.append("   ");
        }

        txtBolasSacadasFH.setText(lista.toString());
    }
   
    private void verificarGanador() {
        //Verificar que todos los números estén marcados
        boolean todosMarcados = true;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                //Solo verificar numeros
                if (carton[i][j] != 0 && !cartonMarcado[i][j]) {
                    todosMarcados = false;
                    break;
                }
            }
            if (!todosMarcados) break;
        }
        if (todosMarcados) {
            //Mostrar mensaje de ganador
            javax.swing.JOptionPane.showMessageDialog(this,"¡FULL HOUSE! ¡Has ganado!","¡GANADOR!",javax.swing.JOptionPane.INFORMATION_MESSAGE);
        }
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
        jButtonFHMenu = new javax.swing.JButton();
        jButtonFHSacarBola = new javax.swing.JButton();
        panelCartonFH = new javax.swing.JPanel();
        labelBolaFH = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtBolasSacadasFH = new javax.swing.JTextPane();
        jLabelDecoracionFH = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(0, 0, 51));

        jButtonFHMenu.setBackground(new java.awt.Color(255, 102, 51));
        jButtonFHMenu.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        jButtonFHMenu.setForeground(new java.awt.Color(255, 255, 255));
        jButtonFHMenu.setText("<- Menu");
        jButtonFHMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonFHMenuActionPerformed(evt);
            }
        });

        jButtonFHSacarBola.setBackground(new java.awt.Color(255, 102, 51));
        jButtonFHSacarBola.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jButtonFHSacarBola.setForeground(new java.awt.Color(255, 255, 255));
        jButtonFHSacarBola.setText("Sacar Bola");
        jButtonFHSacarBola.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonFHSacarBolaActionPerformed(evt);
            }
        });

        panelCartonFH.setPreferredSize(new java.awt.Dimension(700, 600));

        javax.swing.GroupLayout panelCartonFHLayout = new javax.swing.GroupLayout(panelCartonFH);
        panelCartonFH.setLayout(panelCartonFHLayout);
        panelCartonFHLayout.setHorizontalGroup(
            panelCartonFHLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 700, Short.MAX_VALUE)
        );
        panelCartonFHLayout.setVerticalGroup(
            panelCartonFHLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );

        labelBolaFH.setBackground(new java.awt.Color(255, 255, 255));
        labelBolaFH.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        labelBolaFH.setForeground(new java.awt.Color(255, 255, 255));

        txtBolasSacadasFH.setEditable(false);
        txtBolasSacadasFH.setBackground(new java.awt.Color(0, 0, 153));
        txtBolasSacadasFH.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        txtBolasSacadasFH.setForeground(new java.awt.Color(255, 102, 51));
        jScrollPane2.setViewportView(txtBolasSacadasFH);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButtonFHMenu)
                            .addComponent(jButtonFHSacarBola, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabelDecoracionFH, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addComponent(labelBolaFH, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelCartonFH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(12, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 11, Short.MAX_VALUE)
                        .addComponent(panelCartonFH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButtonFHMenu)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelDecoracionFH, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(28, 28, 28)
                        .addComponent(labelBolaFH, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonFHSacarBola, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonFHMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonFHMenuActionPerformed
        // TODO add your handling code here:
        Pantalla_Menu pm=new Pantalla_Menu();
        pm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonFHMenuActionPerformed

    private void jButtonFHSacarBolaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonFHSacarBolaActionPerformed
        // TODO add your handling code here:
        if (bolasDisponibles.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,"¡No hay más bolas!","¡Aviso!",javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        //Sacar una bola aleatoria
        int indiceAleatorio = (int) (Math.random() * bolasDisponibles.size());
        int bola = bolasDisponibles.remove(indiceAleatorio);
        bolasSacadas.add(bola);

        //Determinar la letra según el rango del número
        String letra = "";
        if (bola >= 1 && bola <= 15) {
            letra = "B";
        }else if (bola >= 16 && bola <= 30) {
            letra = "I";
        }else if (bola >= 31 && bola <= 45) {
            letra = "N";
        }else if (bola >= 46 && bola <= 60) {
            letra = "G";
        }else if (bola >= 61 && bola <= 75) { 
            letra = "O";
        }

        //Mostrar la bola con letra en la pantalla
        labelBolaFH.setText(letra + "-" + bola);

        //Actualizar la lista de bolas sacadas en pantalla
        actualizarListaBolasSacadas();      
    }//GEN-LAST:event_jButtonFHSacarBolaActionPerformed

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
            java.util.logging.Logger.getLogger(pantallaFullHouse.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(pantallaFullHouse.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(pantallaFullHouse.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(pantallaFullHouse.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new pantallaFullHouse().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonFHMenu;
    private javax.swing.JButton jButtonFHSacarBola;
    private javax.swing.JLabel jLabelDecoracionFH;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel labelBolaFH;
    private javax.swing.JPanel panelCartonFH;
    private javax.swing.JTextPane txtBolasSacadasFH;
    // End of variables declaration//GEN-END:variables
}
