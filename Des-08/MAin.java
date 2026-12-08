package Desember.Constructor05.task4_TotalObjects;

public class MAin {
    static void main(String[] args) {
        OperatingSystem_ObjectCount obj1 = new OperatingSystem_ObjectCount("Windows", "Microsoft", "Desktop", 64);
        System.out.println();
        OperatingSystem_ObjectCount obj2 = new OperatingSystem_ObjectCount("Windows", "Microsoft", "Desktop", 64);
        System.out.println();
        OperatingSystem_ObjectCount obj3 = new OperatingSystem_ObjectCount("Windows", "Microsoft", "Desktop", 64);
        System.out.println();
        OperatingSystem_ObjectCount obj4 = new OperatingSystem_ObjectCount("Windows", "Microsoft", "Desktop", 64);
        System.out.println();
        OperatingSystem_ObjectCount obj5 = new OperatingSystem_ObjectCount();
        System.out.println();
        System.out.println("Total object Created : "+ OperatingSystem_ObjectCount.count);


    }
}
