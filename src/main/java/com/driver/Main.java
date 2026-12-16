package com.driver;

public class Main {

  public static void main(String[] args) {
    Product p = new Product();
    p.product(2, 3);
    p.product(2, 3, 4);
    p.product(5.0, 3.0);
    
  }
  static class Product {
    public int product(int x, int y) {
      return x+y;
    }
    public int product(int x, int y, int z) {
      return x+y+z;
    }
    public int product(double x, double y) {
      return x+y;
    }
  }
}
