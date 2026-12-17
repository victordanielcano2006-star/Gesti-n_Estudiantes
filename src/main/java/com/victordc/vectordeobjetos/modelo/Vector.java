/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.vectordeobjetos.modelo;

/**
 *
 * @author Victor Daniel
 */
public class Vector {
private Estudiante estudi[];
private int contador;


public Vector(int tam){ 
    this.estudi = new Estudiante[tam];
    this.contador = 0;
    
}
    public Estudiante getEstudi(int pos) {
        return estudi[pos];
    }

    public void setEstudi(int pos, Estudiante valor) {
        this.estudi[pos] = valor;
    }

    public int getContador() {
        return contador;
    }

    
public void adicionar(Estudiante data){
if(contador<estudi.length){
    estudi[contador]=data;
    contador++;
            
}
}

public void intercambiar(int pos1, int pos2){
Estudiante temp = getEstudi(pos1);
    setEstudi(pos1, getEstudi(pos2));
        setEstudi(pos2, temp);

}

public boolean compararNotaMayoraMenor(int pos1, int pos2){
return getEstudi(pos1).getNota() < getEstudi(pos2).getNota();  
}

public boolean compararNotaMenoraMayor(int pos1, int pos2){
return getEstudi(pos1).getNota() > getEstudi(pos2).getNota(); 
}

public boolean compararIdMayoraMenor(int pos1, int pos2){
return getEstudi(pos1).getId() < getEstudi(pos2).getId();  
}

public boolean compararIdMenoraMayor(int pos1, int pos2){
return getEstudi(pos1).getId() > getEstudi(pos2).getId();  
}

public void ordernarNotaMayoraMenor(){
for(int i=0;i<this.contador;i++){
for(int j=i;j<this.contador-1;j++){
if(compararNotaMayoraMenor(i, j+1)){
    intercambiar(i, j+1);
}   
}
}
}

public void ordernarNotaMenoraMayor(){
for(int i=0;i<this.contador;i++){
for(int j=i;j<this.contador-1;j++){
if(compararNotaMenoraMayor(i, j+1)){
    intercambiar(i, j+1);
}   
}
}
}

public void ordernarIdMayoraMenor(){
for(int i=0;i<this.contador;i++){
for(int j=i;j<this.contador-1;j++){
if(compararIdMayoraMenor(i, j+1)){
    intercambiar(i, j+1);
}   
}
}
}

public void ordernarIdMenoraMayor(){
for(int i=0;i<this.contador;i++){
for(int j=i;j<this.contador-1;j++){
if(compararIdMenoraMayor(i, j+1)){
    intercambiar(i, j+1);
}   
}
}
}

}
    

