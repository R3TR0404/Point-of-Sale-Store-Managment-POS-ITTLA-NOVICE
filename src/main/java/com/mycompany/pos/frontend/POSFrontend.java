/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pos.frontend;


//importamos las librerias necesarias para SWING Y FLATLAF
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;

/**
 *
 * @author CapeU
 */

//DEV BY ELSEKO (PÉREZ).
//Está Clase será la Main Class del FRONTEND Para el POS del Managment de la Store.
public class POSFrontend {

    public static void main(String[] args) {
        //Aplicamos el Look y Feel moderno de FlatLaf.
        
        //Basicamente el Try junto con el Catch se encargaran de Lanzar una Excepcion si el UIManager
        //no manda a llamar al método SetLookAndFeel con los parametros de Look de Swing y FlatLaf.
        //para mandar a llamar el método necesitamos del import de las librerías.
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        //INICIALIZAMOS EL SWING
        SwingUtilities.invokeLater(() -> {
            
            //Definimos un nuevo objeto Frame (Marco) para el FRONTEND.
            JFrame frame = new JFrame("POS FRONTED");
            
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//El POS podra Detenerse.
            
            frame.setSize(800, 600); //Añadimos una Resolución de 800x600
                                     //Ya que se busca Rendimiento en el POS.
                                     
            frame.setLocationRelativeTo(null); //El Método SetLocation Deja el Frame Fijo/Libre.
            
            //Declaramos un nuevo Objeto Etiqueta.
            JLabel label = new JLabel("Bienvenido al POS");
            //Mandamos a llamar el método SetHorizontalAligment paara centrar el label.
            label.setHorizontalAlignment(SwingConstants.CENTER);
            
            frame.add(label); //Agregamos el Label al Frame.
            
            frame.setVisible(true); //Se le indica True de Visible al Frame.
            
        });
    }
}
