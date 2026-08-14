/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.icetask2;

import java.util.Scanner;

/**
 *
 * @author emeris
 */
public class DemoCandles {
     public static void main(String[] args) {
         Candle candle=new Candle();
          ScentedCandle scentedCandle=new ScentedCandle();
       Scanner rs=new Scanner(System.in);
         System.out.println("*".repeat(10)+"REGULAR CANDLE"+"*".repeat(10));
         System.out.println("Enter candle color:");
         candle.setColor(rs.next());
         System.out.println("Enter candle height in inches: ");
         candle.setHeight(rs.nextInt());
         System.out.println("*".repeat(10)+"SCENTED CANDLE"+"*".repeat(10));
         System.out.println("Enter candle color: ");
         scentedCandle.setColor(rs.nextLine());
         System.out.println("Enter candle height:");
         scentedCandle.setHeight(rs.nextInt());
}
}