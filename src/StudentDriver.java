

public class StudentDriver {
    public static void main(String[] args) {

//        Create a new student
        Student student1 = new Student();
        Student student2 = new Student("Alice");
        Student student3 = new Student("Bob", 32, "Grey");



//        Modify hair color
        student1.setHairColor("pink");
        student2.setHairColor("pink");
        student3.setHairColor("pink");

        student3.haveBirthday();

//        Access information
        System.out.println(student2.getName());
        System.out.println(student2.getAge());
        System.out.println(student3.getName());
        System.out.println(student3.getAge());



//        Access values
//        System.out.println(student1);

    }
}