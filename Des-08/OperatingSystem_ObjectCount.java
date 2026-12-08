package Desember.Constructor05.task4_TotalObjects;

import java.util.Scanner;

public class OperatingSystem_ObjectCount {
    private String name;
    private String developer;
    private String type;
    private int architecture;
    public static int count=0;           // Created a Static veriable to carry only one copy throught the program.

    public OperatingSystem_ObjectCount(){
        count++;    // here count increases by 1 each time object created .
        acceptData();
        showData();
    }
    public OperatingSystem_ObjectCount(String name, String developer, String type, int architecture){
        count++;    // here count increases by one each time object created
        setName(name);
        setDeveloper(developer);
        setType(type);
        setArchitecture(architecture);
        showData();
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setDeveloper(String developer){
        this.developer=developer;
    }
    public String getDeveloper(){
        return developer;
    }
    public void setType(String type){
        this.type=type;
    }
    public String getType(){
        return type;
    }
    public void setArchitecture(int architecture){
        this.architecture=architecture;
    }
    public int getArchitecture(){
        return architecture;
    }

    public void acceptData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter O/S Name : ");
        setName(sc.next());
        System.out.print("Enter Developer : ");
        setDeveloper(sc.next());
        System.out.print("Enter Type (Desktop/Mobile/Server) : ");
        setType(sc.next());
        System.out.print("Enter Architecture (32/64) : ");
        setArchitecture(Integer.parseInt(sc.nextLine().trim()));
        System.out.println();
    }

    public void showData(){
        System.out.println("O/s Name IS : "+getName());
        System.out.println("O/S Developed By : "+getDeveloper());
        System.out.println("O/S Type : "+getType());
        System.out.println("O/S Architecture : "+getArchitecture());
        System.out.println();
    }

}
