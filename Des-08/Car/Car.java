package Desember.Constructor05.task5_Car;

import java.util.Scanner;

public class Car {
    private String name;
    private String brand;
    private String color;
    private String type;
    private double price;

    public Car(){
        acceptData();
        showData();
    }
    public Car(String name,String brand ,String color,String type,double price){
        setName(name);
        setBrand(brand);
        setColor(color);
        setType(type);
        setPrice(price);
        showData();
    }


    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setBrand(String brand){
        this.brand=brand;
    }
    public String getBrand(){
        return brand;
    }
    public void setColor(String  color){
        this.color=color;
    }
    public String getColor(){
        return color;
    }
    public void setType(String type){
        this.type=type;
    }
    public String getType(){
        return type;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public double getPrice(){
        return price;
    }

    public void acceptData(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Car Name : ");
        setName(sc.next());
        System.out.print("Enter Brand Of Car : ");
        setBrand(sc.next());
        System.out.print("Enter Car color : ");
        setColor(sc.next());
        System.out.print("Type of Vehicle : ");
        setType(sc.next());
        System.out.print("Price of Car : ");
        setPrice(sc.nextDouble());
    }

    public void showData(){
        System.out.println("Car Name Is : "+getName());
        System.out.println("Brand of Car Is : "+getBrand());
        System.out.println("Color of Car Is : "+getColor());
        System.out.println(getName()+" Is : "+getType());
        System.out.println("Price is : "+getPrice());

    }


}
