/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask2;

import java.util.Scanner;

/**
 *
 * @author emeris
 */
public class ICETASK2 {

    public static void main(String[] args) {
      //Q1.1
      Scanner rs= new Scanner(System.in);
     int agents=2;
     int months=3;
     int sales[][] =new int[agents][months];
     
     for (int row = 0; row < agents; row++) {
            for (int column = 0; column < months; column++) {
                System.out.println("Enter agent "+(row+1)+" sale for month "+(column+1));  
                sales[row][column]=rs.nextInt();
            }
        }
        System.out.println("");
    }
}
