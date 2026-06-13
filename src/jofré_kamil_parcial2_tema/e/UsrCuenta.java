/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package jofré_kamil_parcial2_tema.e;

import static java.lang.Integer.parseInt;

/**
 *
 * @author kamil
 */
public class UsrCuenta {
    
    private String user;
    private int password;
    
    public UsrCuenta(){}
    
    public UsrCuenta(String user, int password){
        this.user=user;
        this.password=password;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public int getPassword() {
        return password;
    }

    public void setPassword(int password) {
        this.password = password;
    }
    
    
    
    public boolean validarPassword(int pass){
        return  getPassword()==pass;
    }
    
    public void cambioPassword(String newPass){
        setPassword(parseInt(newPass));
    }
    
    public  void delay(int mili){
        try{
            Thread.sleep(mili);
        } catch(InterruptedException e){
            System.out.println("Delay de "+mili+" milisegundos");
        }
    }
    
    public boolean usuariosDiferentes(UsrCuenta u2){
        return !this.equals(u2);
    }
    
}
