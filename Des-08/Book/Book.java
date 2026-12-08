package Desember.Constructor05.task6_Book;

import java.util.Scanner;

public class Book {
    private String name;
    private String category;
    private double price;

    public Book(){
        acceptData();
        showData();
    }

    public Book(String name,String category,double price){
        setName(name);
        setCategory(category);
        setPrice(price);
        showData();
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setCategory(String category){
        this.category=category;
    }
    public String getCategory(){
        return category;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public double getPrice(){
        return price;
    }

    public void acceptData(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book Name : ");
        setName(sc.next());
        System.out.print("Book Category : ");
        setCategory(sc.next());
        System.out.print("Enter the Price Of Book : ");
        setPrice(sc.nextDouble());
        System.out.println();
    }

    public void showData(){
        System.out.println("Book Name is : "+getName());
        System.out.println("Category : "+getCategory());
        System.out.println("Price Of Book is : "+getPrice());
        System.out.println();
    }

}
