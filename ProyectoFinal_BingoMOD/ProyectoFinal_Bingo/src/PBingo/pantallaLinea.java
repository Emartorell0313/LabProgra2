/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package PBingo;

/**
 *
 * @author Gabriel
 */
import java.util.Collections;
import java.util.ArrayList;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Component;
import java.awt.Image;
import javax.swing.ImageIcon;

public class pantallaLinea extends javax.swing.JFrame {

    //Variables para el cartón y control de números
    private int[][] carton;
    private boolean[][] cartonMarcado; 
    private final int filas = 5;
    private final int columnas = 5;
    private ArrayList<Integer> bolasDisponibles;
    private ArrayList<Integer> bolasSacadas;
        
    
    // Rango de números para cada columna
    private final int[] rangoMin = {1, 16, 31, 46, 61};
    private final int[] rangoMax = {15, 30, 45, 60, 75};
    
    /**
     * Creates new form panatallaFullHouse
     */
    public pantallaLinea() {
        initComponents();
        this.setSize(930, 800);//Tamaño ventana
        this.setLocationRelativeTo(null); //Centrar pantalla
        generarCarton();
        mostrarCarton();
        inicializarBolas();    
        
        ImageIcon iconoHorizontal = new ImageIcon("imagenes/horizontal.png");
        Image imgHorizontal = iconoHorizontal.getImage().getScaledInstance(120, 150, Image.SCALE_SMOOTH);
        jLabelHorizontal.setIcon(new ImageIcon(imgHorizontal));

        ImageIcon iconoVertical = new ImageIcon("imagenes/vertical.png");
        Image imgVertical = iconoVertical.getImage().getScaledInstance(120, 150, Image.SCALE_SMOOTH);
        jLabelVertical.setIcon(new ImageIcon(imgVertical));

        ImageIcon iconoDiagonal1 = new ImageIcon("imagenes/diagonal1.png");
        Image imgDiagonal1 = iconoDiagonal1.getImage().getScaledInstance(120, 150, Image.SCALE_SMOOTH);
        jLabelDiagonal1.setIcon(new ImageIcon(imgDiagonal1));

        ImageIcon iconoDiagonal2 = new ImageIcon("imagenes/diagonal2.png");
        Image imgDiagonal2 = iconoDiagonal2.getImage().getScaledInstance(120, 150, Image.SCALE_SMOOTH);
        jLabelDiagonal2.setIcon(new ImageIcon(imgDiagonal2));
        
        ImageIcon iconoDecoracion = new ImageIcon("imagenes/decoracion.png");
        Image imgDecoracion = iconoDecoracion.getImage().getScaledInstance(190, 200, Image.SCALE_SMOOTH);
        jLabelDecoracionL.setIcon(new ImageIcon(imgDecoracion));
    }
    
    private void inicializarBolas() {
        bolasDisponibles = new ArrayList<>();
        bolasSacadas = new ArrayList<>();

        // Llenar con números del 1 al 75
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

            // Mezclar la lista y tomar 5 números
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
        panelCartonL.removeAll();

        //Crear un layout de grid 6x5 
        panelCartonL.setLayout(new java.awt.GridLayout(filas + 1, columnas, 4, 4));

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
            panelCartonL.add(letraLabel);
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
                            javax.swing.JOptionPane.showMessageDialog(pantallaLinea.this,"El número " + numero + " no ha salido todavía","Aviso",javax.swing.JOptionPane.WARNING_MESSAGE);
                        }
                    }
                });

                panelCartonL.add(celda);
            }
        }

        //Actualizar la visualizacion
        panelCartonL.revalidate();
        panelCartonL.repaint();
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
        Component[] componentes = panelCartonL.getComponents();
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

        txtBolasSacadasL.setText(lista.toString());
    }
   
    private void verificarGanador() {
        //Verificar líneas horizontales
        for (int i = 0; i < filas; i++) {
            boolean lineaCompleta = true;
            for (int j = 0; j < columnas; j++) {
                if (carton[i][j] != 0 && !cartonMarcado[i][j]) {
                    lineaCompleta = false;
                    break;
                }
            }
            if (lineaCompleta) {
                mostrarMensajeGanador("LÍNEA HORIZONTAL");
                return;
            }
        }
    
        //Verificar líneas verticales
        for (int j = 0; j < columnas; j++) {
            boolean lineaCompleta = true;
            for (int i = 0; i < filas; i++) {
                if (carton[i][j] != 0 && !cartonMarcado[i][j]) {
                    lineaCompleta = false;
                    break;
                }
            }
            if (lineaCompleta) {
                mostrarMensajeGanador("LÍNEA VERTICAL");
                return;
            }
        }

        //Verificar diagonal1 (/)
        boolean diagonal1Completa = true;
        for (int i = 0; i < filas; i++) {
            if (carton[i][columnas - 1 - i] != 0 && !cartonMarcado[i][columnas - 1 - i]) {
                diagonal1Completa = false;
                break;
            }
        }
        if (diagonal1Completa) {
            mostrarMensajeGanador("LÍNEA DIAGONAL");
            return;
        }
        
        //Verificar diagonal2 (\)
        boolean diagonal2Completa = true;
        for (int i = 0; i < filas; i++) {
            if (carton[i][i] != 0 && !cartonMarcado[i][i]) {
                diagonal2Completa = false;
                break;
            }
        }
        if (diagonal2Completa) {
            mostrarMensajeGanador("LÍNEA DIAGONAL");
            return;
        }
    }

    private void mostrarMensajeGanador(String tipoLinea) {
        javax.swing.JOptionPane.showMessageDialog(this,"¡" + tipoLinea + "! ¡Has ganado!","¡GANADOR!",javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jPanel1 = new javax.swing.JPanel();
        jButtonLMenu = new javax.swing.JButton();
        panelCartonL = new javax.swing.JPanel();
        jButtonLSacarBola = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtBolasSacadasL = new javax.swing.JTextPane();
        labelBolaL = new javax.swing.JLabel();
        jLabelHorizontal = new javax.swing.JLabel();
        jLabelVertical = new javax.swing.JLabel();
        jLabelDiagonal1 = new javax.swing.JLabel();
        jLabelDiagonal2 = new javax.swing.JLabel();
        jLabelDecoracionL = new javax.swing.JLabel();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(0, 0, 51));

        jButtonLMenu.setBackground(new java.awt.Color(255, 102, 51));
        jButtonLMenu.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        jButtonLMenu.setForeground(new java.awt.Color(255, 255, 255));
        jButtonLMenu.setText("<- Menu");
        jButtonLMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonLMenuActionPerformed(evt);
            }
        });

        panelCartonL.setPreferredSize(new java.awt.Dimension(700, 600));

        javax.swing.GroupLayout panelCartonLLayout = new javax.swing.GroupLayout(panelCartonL);
        panelCartonL.setLayout(panelCartonLLayout);
        panelCartonLLayout.setHorizontalGroup(
            panelCartonLLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 700, Short.MAX_VALUE)
        );
        panelCartonLLayout.setVerticalGroup(
            panelCartonLLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 589, Short.MAX_VALUE)
        );

        jButtonLSacarBola.setBackground(new java.awt.Color(255, 102, 51));
        jButtonLSacarBola.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jButtonLSacarBola.setForeground(new java.awt.Color(255, 255, 255));
        jButtonLSacarBola.setText("Sacar Bola");
        jButtonLSacarBola.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonLSacarBolaActionPerformed(evt);
            }
        });

        txtBolasSacadasL.setBackground(new java.awt.Color(0, 0, 153));
        txtBolasSacadasL.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        txtBolasSacadasL.setForeground(new java.awt.Color(255, 102, 51));
        txtBolasSacadasL.setMinimumSize(new java.awt.Dimension(62, 26));
        jScrollPane1.setViewportView(txtBolasSacadasL);

        labelBolaL.setBackground(new java.awt.Color(255, 255, 255));
        labelBolaL.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        labelBolaL.setForeground(new java.awt.Color(255, 255, 255));

        jLabelHorizontal.setText("jLabel1");

        jLabelVertical.setText("jLabel1");

        jLabelDiagonal1.setText("jLabel2");

        jLabelDiagonal2.setText("jLabel3");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButtonLSacarBola, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(labelBolaL, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(jLabelDecoracionL))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(panelCartonL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButtonLMenu)
                        .addGap(123, 123, 123)
                        .addComponent(jLabelHorizontal)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelVertical)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelDiagonal1)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelDiagonal2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelHorizontal)
                            .addComponent(jLabelVertical)
                            .addComponent(jLabelDiagonal1)
                            .addComponent(jLabelDiagonal2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(panelCartonL, javax.swing.GroupLayout.PREFERRED_SIZE, 589, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButtonLMenu)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelDecoracionL)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(labelBolaL, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(jButtonLSacarBola, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(23, 23, 23))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonLMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonLMenuActionPerformed
        // TODO add your handling code here:
        Pantalla_Menu pm=new Pantalla_Menu();
        pm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonLMenuActionPerformed

    private void jButtonLSacarBolaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonLSacarBolaActionPerformed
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
        labelBolaL.setText(letra + "-" + bola);

        //Actualizar la lista de bolas sacadas en pantalla
        actualizarListaBolasSacadas();      
    }//GEN-LAST:event_jButtonLSacarBolaActionPerformed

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
            java.util.logging.Logger.getLogger(pantallaLinea.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(pantallaLinea.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(pantallaLinea.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(pantallaLinea.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new pantallaLinea().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonLMenu;
    private javax.swing.JButton jButtonLSacarBola;
    private javax.swing.JLabel jLabelDecoracionL;
    private javax.swing.JLabel jLabelDiagonal1;
    private javax.swing.JLabel jLabelDiagonal2;
    private javax.swing.JLabel jLabelHorizontal;
    private javax.swing.JLabel jLabelVertical;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel labelBolaL;
    private javax.swing.JPanel panelCartonL;
    private javax.swing.JTextPane txtBolasSacadasL;
    // End of variables declaration//GEN-END:variables
}
