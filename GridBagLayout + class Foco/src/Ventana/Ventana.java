package Ventana;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;

public class Ventana extends JFrame {
    GridBagConstraints gbc;
    private JLabel peso, altura, imc;
    private JTextField campoPeso, campoAltura, campoImc;
    private JButton botonCalcular, botonBorrar, botonCerrar;
    
    public Ventana(){
        super("Calculadora de Masa Corporal");
        this.setSize(400, 300);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Container c = this.getContentPane();
        c.setLayout(new GridBagLayout());
        gbc = new GridBagConstraints();
        this.setResizable(false);
        
        gbc.gridwidth= 1;
        gbc.gridheight = 1;
        
        peso = new JLabel("PESO");
        gbc.gridx = 0;
        gbc.gridy = 0;
        c.add(peso, gbc);
        
        campoPeso = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 0;
        c.add(campoPeso, gbc);
        
        campoPeso.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                campoAltura.requestFocus();
            }
        });
        
        altura = new JLabel("ALTURA");
        gbc.gridx = 0;
        gbc.gridy = 1;
        c.add(altura, gbc);
        
        campoAltura = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 1;
        c.add(campoAltura, gbc);
        
        campoAltura.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                botonCalcular.requestFocus();
            }
        });
        
        imc = new JLabel("IMC");
        gbc.gridx = 0;
        gbc.gridy = 2;
        c.add(imc, gbc);
        
        campoImc = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 2;
        c.add(campoImc, gbc);
        DecimalFormat f = new DecimalFormat("###0.00");
        
        botonCalcular = new JButton("Calcular");
        gbc.gridx = 0;
        gbc.gridy = 3;
        c.add(botonCalcular, gbc);
        
        botonCalcular.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                try{
                    double peso = Double.parseDouble(campoPeso.getText());
                    double altura = Double.parseDouble(campoAltura.getText());
                    double imc = peso/Math.pow(altura, 2);
                    campoImc.setText(""+f.format(imc));
                }
                catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(null, "Ingrese valores numéricos");
                }
            }
        });
        
        botonBorrar = new JButton("Borrar");
        gbc.gridx = 1;
        gbc.gridy = 3;
        c.add(botonBorrar, gbc);
        
        botonBorrar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                campoPeso.setText("");
                campoAltura.setText("");
                campoImc.setText("");
                campoPeso.requestFocus();
            }
        });
        
        botonCerrar = new JButton("Cerrar");
        gbc.gridx = 2;
        gbc.gridy = 3;
        c.add(botonCerrar, gbc);
        
        botonCerrar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                System.exit(0);
            }
        });
        campoPeso.addFocusListener(new Focus());
        campoAltura.addFocusListener(new Focus());
        campoImc.addFocusListener(new Focus());
    }
}
