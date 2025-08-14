/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.javar;

/**
 *
 * @author jm
 */

public class Javar {

    public static void main(String[] args) {
    String[] wordListOne= {"30,000 based", "dynamic" , "smart"};
    String[] wordListTwo= {"value-added", "oriented" , "branded"};
    String[] wordListThree= {"empowered", "centric" , "distributed"};
    
    int oneLength = wordListOne.length;
    int twoLength = wordListTwo.length; 
    int threeLength = wordListThree.length;
    
    int ran1 = (int) (Math.random()  * oneLength );
    int ran2 = (int) (Math.random()  * twoLength );
    int ran3 = (int) (Math.random()  * threeLength );
    
    String phrase = wordListOne[ran1] + "  " + wordListTwo[ran2] + "  " + wordListThree[ran3];
    
    System.out.println("What we need is a " + phrase);
        
    }   
}

