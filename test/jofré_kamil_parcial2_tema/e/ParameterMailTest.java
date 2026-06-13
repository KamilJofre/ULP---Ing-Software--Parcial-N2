/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jofré_kamil_parcial2_tema.e;

import java.util.Arrays;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

/**
 *
 * @author kamil
 */
@RunWith(Parameterized.class)
public class ParameterMailTest {
    private String email;
    private boolean resultadoEsperando;

    public ParameterMailTest(String email, boolean resultadoEsperando) {
        this.email = email;
        this.resultadoEsperando = resultadoEsperando;
    }
            
    @Parameterized.Parameters
    public static Collection<Object[]> datosMail(){
        return Arrays.asList(new Object[][]{
            {"jorgeys@tototita.com", true},
            {"jorgeys@tototita", false},
            {"jorgeys@tototita.com", false},
            {"@jorgeystototita.com", false},
            {".jorgeystototita@com", false}
        });
    }
    
    public static boolean validarMail(String email){
        Pattern pattern = Pattern.compile(
                "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
        
        Matcher matcher= pattern.matcher(email);
        return matcher.find();
    }
    
    @Test
    public void restValidarEmail(){
        assertEquals(resultadoEsperando, validarMail(email));
        
        System.out.println("Email: "+email+
                " ->"+validarMail(email));
    }
}
