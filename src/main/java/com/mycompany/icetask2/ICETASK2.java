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
         System.out.println("*".repeat(10)+"Student Marks"+"*".repeat(10));
        for (int row = 0; row < sales.length; row++) {
            System.out.println("Student: "+(row+1));
            for (int column = 0; column < sales[row].length; column++) {
                System.out.print(" mark: "+(column+1)+" : "+sales[row][column] +" ");   
            }
        }
        
        int joeSales=(sales[0][0]+sales[1][0]+sales[2][0]);
            int janeSales=(sales[0][1]+sales[1][1]+sales[2][1]);
            System.out.println();
            System.out.println("Total property sales for Joe Bloggs: R"+joeSales);
            System.out.println("Total property sales for Jane Doe: R"+janeSales);
            System.out.println("\nSales Commission for Joe Bloggs: R"+(joeSales/100*2));
            System.out.println("Sales Commission for Jane Doe: R"+(janeSales/100*2));
            if (janeSales>joeSales)
            {
                System.out.println("Top performing agent: Jane Doe");
            } 
            else
            {
                System.out.println("Top performing agent: Joe Bloggs");  
            }
    }
}
