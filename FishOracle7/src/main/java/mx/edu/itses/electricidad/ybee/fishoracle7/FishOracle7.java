/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.ybee.fishoracle7;

/**
 *
 * @author erick
 */
public class FishOracle7 {

    public static void main(String[] args) {
        Fish Amber = new Fish("ErickFish", 5);
        Fish James = new Fish("doris", 3);
        
        Fish nice = nicestFish(Amber, James);
        System.out.println("El más amigable es: " + nice.typeOfFish);
    }
}
