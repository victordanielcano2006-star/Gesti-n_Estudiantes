/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.victordc.vectordeobjetos.APP;

import com.victordc.vectordeobjetos.Vista.vista;
import com.victordc.vectordeobjetos.VistaControladora.Controlador;
import com.victordc.vectordeobjetos.modelo.Vector;

/**
 *
 * @author Victor Daniel
 */
public class Main {

    public static void main(String[] args) {
    Vector modelo = new Vector(10);
     vista Jframe = new vista();
    Controlador vistacontroladora = new Controlador(modelo, Jframe);
     vistacontroladora.iniciar();
    }
    
    }

