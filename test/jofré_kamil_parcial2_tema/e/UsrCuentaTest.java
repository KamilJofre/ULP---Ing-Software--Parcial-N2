/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package jofré_kamil_parcial2_tema.e;

import java.time.LocalDate;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author kamil
 */
public class UsrCuentaTest {
    private static UsrCuenta usr;
    private static int i=0;
    
    public UsrCuentaTest() {
    }

    public static UsrCuenta getUsr() {
        return usr;
    }

    public static void setUsr(UsrCuenta usr) {
        UsrCuentaTest.usr = usr;
    }

    public static int getI() {
        return i;
    }

    public static void setI(int i) {
        UsrCuentaTest.i = i;
    }
    
    //---------------------------------------------------------------------
    @Before public void before(){
        i++;
        System.out.println("Test N"+i);}
    @After public void after(){
        System.out.println("--------------------");}
    //---------------------------------------------------------------------
    @BeforeClass public static void antesDeTodo(){
        usr = new UsrCuenta("Juanjo",1212);
        System.out.println("TEST de usuario");}
    @AfterClass public static void despuesDeTodo(){
        LocalDate ayer = LocalDate.now().minusDays(1);
        System.out.println("Fin de las pruebas"+ayer);}
    //---------------------------------------------------------------------
    
    

    
    @Test
    public void testValidarUsr(){
        int contra = 2222;
        
        boolean resultado = usr.validarPassword(contra);
        
        assertTrue(resultado);
    }
   
    @Test
    public void testValidarEmail(){
        String email = "abcde@fgh.ulp";
        
        boolean valido = email.contains("@") && email.contains(".") && email.length()<20;
        assertTrue(valido);
    }

    @Test
    public void testCambioPass(){
        String newPass="1234";
        
        usr.cambioPassword(newPass);
        assertEquals(1234, usr.getPassword());
        
        System.out.println("Nueva contraseña: "+usr.getPassword());
    }

    @Test(timeout=30)
    public void testDelay(){
        usr.delay(50);
    }

    @Test
    public void testUsuariosDiferentes(){
        UsrCuenta u1 = new UsrCuenta("Ana", 1111);
        UsrCuenta u2 = new UsrCuenta("Pablo", 2222);
        
        boolean resultado= u1.usuariosDiferentes(u2);
        
        System.out.println("Usuarios diferentes: "+resultado);
        assertNotSame("mismo usuario", u1,u2);
    }
   
   
}
