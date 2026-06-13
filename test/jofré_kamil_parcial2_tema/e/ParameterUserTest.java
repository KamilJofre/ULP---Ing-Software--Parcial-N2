/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jofré_kamil_parcial2_tema.e;

import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

/**
 *
 * @author kamil
 */
@RunWith(value=Parameterized.class)
public class ParameterUserTest {
    
    private String nuevaPass;
    private UsrCuenta usr;
    private int esperado;

    public ParameterUserTest(String nuevaPass, UsrCuenta usr, int esperado) {
        this.nuevaPass = nuevaPass;
        this.usr = usr;
        this.esperado = esperado;
    }
    
    @Parameterized.Parameters
    public static Collection<Object[]> datos(){
        
        return Arrays.asList(new Object[][]{
            {"1234", new UsrCuenta("Juanjo",1212),1234},
            {"123", new UsrCuenta("Juanjo",1212),1234},
            {"1111", new UsrCuenta("Juanjo",1212),1234}
        });
    }
    
    @Test
    public void testCambioPass(){
        usr.cambioPassword(nuevaPass);
        
        System.out.println(
                "Pass actual: "+ usr.getPassword()+
              "\nEsperado: "+ esperado
        );
        
        assertEquals(esperado, usr.getPassword());
    }
}
