/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package goggapractice105;
import it.*;
import java.awt.Color;
/**
 *
 * @author Contributor
 */
public class GoggaPractice105 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Gogga jah =new Gogga();
     Gogga me =new Gogga();
      jah.setColor(Color.GREEN);
       me.setColor(Color.cyan);
      me.move();  
      me.turnLeft();
       me.move();  
        me.move();  
         me.move();  
     jah.setPosition(3, 3);
        
        
        
        
    }
    
}