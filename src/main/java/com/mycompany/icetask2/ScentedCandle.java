/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.icetask2;

/**
 *
 * @author emeris
 */
public class ScentedCandle extends Candle {
   private String scent;
   public String getScent(){
 return this.scent;}
   public void setColor(String scent)
{
    this.scent=scent;
}  
    public double calcPrice()
  {
       price=height*3;
      return price;
  }
}
