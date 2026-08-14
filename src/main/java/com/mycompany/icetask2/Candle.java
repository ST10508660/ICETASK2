/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.icetask2;

/**
 *
 * @author emeris
 */
public class Candle {
 private String color;
 public int height;
 public double price;
 public String getColor(){
 return this.color;}
  public int getheight(){
 return this.height;}
  public double getPrice()
  {
      return this.price;
  }
  public double calcPrice()
  {
       price=height*2;
      return price;
  }
public void setColor(String color)
{
    this.color=color;
}  

public void setHeight(int height)
{
    this.height=height;
}  
}

