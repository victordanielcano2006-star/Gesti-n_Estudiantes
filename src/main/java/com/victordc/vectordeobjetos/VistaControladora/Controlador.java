/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.vectordeobjetos.VistaControladora;

import com.victordc.vectordeobjetos.Vista.vista;
import com.victordc.vectordeobjetos.modelo.Estudiante;
import com.victordc.vectordeobjetos.modelo.Vector;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Victor Daniel
 */
public class Controlador implements ActionListener{
private Vector modelo;
private vista Jframe;
    
public Controlador(Vector modelo1, vista Jframe1){
    this.modelo = modelo1;
    this.Jframe = Jframe1;
    
    this.Jframe.getBtnAñadirEstudi().addActionListener((e)->{
            accionAñadirEstudiante();
        });
    this.Jframe.getBtnMayorMenorID().addActionListener((e)->{
            accionOrdenarMayoraMenorID();
        });
    this.Jframe.getBtnMenorMayorID().addActionListener((e)->{
            accionOrdenarMenoraMayorID();
        });
    this.Jframe.getBtnMayorMenorNotas().addActionListener((e)->{
            accionOrdenarMayoraMenorNotas();
        });
    this.Jframe.getBtnMenorMayorNotas().addActionListener((e)->{
            accionOrdenarMenoraMayorNotas();
        });

}

public void iniciar(){
    this.Jframe.setTitle("Estudiante");
        this.Jframe.setLocationRelativeTo(null);
        this.Jframe.setVisible(true);
}

private void accionOrdenarMayoraMenorID(){
this.modelo.ordernarIdMayoraMenor();
accionResultado();
}

private void accionOrdenarMenoraMayorID(){
this.modelo.ordernarIdMenoraMayor();
accionResultado();
}

private void accionOrdenarMayoraMenorNotas(){
this.modelo.ordernarNotaMayoraMenor();
accionResultado();
}

private void accionOrdenarMenoraMayorNotas(){
this.modelo.ordernarNotaMenoraMayor();
accionResultado();
}

private void accionAñadirEstudiante(){
try{
int ID = Integer.parseInt(this.Jframe.getTxtIDEstudiante().getText());    
String Nomb = this.Jframe.getTxtNombreEstudi().getText();
float notas = Float.parseFloat(this.Jframe.getTxtNotas().getText()); 
if(notas<1.0 ||notas>5.0){
javax.swing.JOptionPane.showMessageDialog(null, "La nota debe estar entre 1.0 a 5.0");
return;
        }
Estudiante estu = new Estudiante(ID, Nomb, notas);
this.modelo.adicionar(estu);
accionResultado();
limpiar();
}
catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(null,"Datos incorrectos o faltantes");
}
}

private void accionResultado(){
    String [] columnas = {"ID","Nombre del Estudiante", "Notas"};
    DefaultTableModel tabla = new DefaultTableModel(columnas, 0);
    for(int i = 0;i<this.modelo.getContador();i++){
        Estudiante estu = modelo.getEstudi(i);
        String ID = String.valueOf(estu.getId());
        String Nomb= estu.getNombre();
        String Notas= String.valueOf(estu.getNota());
        
        
    Object[]fila = {ID, Nomb, Notas};
        tabla.addRow(fila);
    }
    
    
    
    this.Jframe.getTableresult().setModel(tabla);
}
    
    
    
    
    
    
    
    
private void limpiar(){
        this.Jframe.getTxtIDEstudiante().setText("");
        this.Jframe.getTxtNombreEstudi().setText("");
        this.Jframe.getTxtNotas().setText(""); 
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    

@Override
    public void actionPerformed(ActionEvent e) {
        
    } }