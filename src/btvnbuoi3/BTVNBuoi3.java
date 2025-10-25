/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package btvnbuoi3;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class BTVNBuoi3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ; 
        
        System.out.println("Nhập mã sản phẩm : ");
        String id = sc.nextLine();
        System.out.println("Nhập tên sản phầm : ");
        String name = sc.nextLine(); 
        System.out.println("Nhập giá gốc : ");
        Double price = sc.nextDouble(); 
        System.out.println("Nhập % giảm giá ");
        Double discount = sc.nextDouble(); 
        
        Product p = new Product(id, name, price, discount); 
        System.out.println("---Thông tin sản phẩm---");
        
        System.out.println("Mã : " + p.id);
        System.out.println("Tên : " + p.name);
        System.out.printf("Giá gốc :%.0f " + p.price);
        System.out.printf("Giảm giá :%.0f " + p.discount + "%");
        System.out.printf("Giá sau giảm :%.0f " + p.getFinalPrice());
        
        Product.storeInfo();
        sc.close();
    }
    
}
