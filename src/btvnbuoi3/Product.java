/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btvnbuoi3;

/**
 *
 * @author ADMIN
 */
public class Product {
    String id ; 
    String name ; 
    Double price  ; 
    Double discount ; 
     
    

    public Product(String id, String name, Double  price, Double  discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double  price) {
        this.price = price;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }
    
    public double getFinalPrice(){
        return price - (price*discount/100) ; 
    }
    
    public static void storeInfo(){
        System.out.println("Cửa hàng FunnyCode-FPT University ");
        
    }
    
    
}
