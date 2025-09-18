

public class StudentDriver {
    public static void main(String[] args) {

//        Create a new student
        Student student1 = new Student();
        Student student2 = new Student("Alice");
        Student student3 = new Student("Bob", 32, "Grey");

//        Assign values
//        student1.age = 20;

//        Access values
        System.out.println("Name: " + student1.name);
        System.out.println("Age: " + student1.age);
        System.out.println("Hair Color: "+ student1.hairColor);

//        Access values of second student
        System.out.println("Name: " + student2.name);
        System.out.println("Age: " + student2.age);
        System.out.println("Hair Color: "+ student2.hairColor);

//        Access the values of the third student
        System.out.println("Name: " + student3.name);
        System.out.println("Age: " + student3.age);
        System.out.println("Hair Color: "+ student3.hairColor);

    }
}