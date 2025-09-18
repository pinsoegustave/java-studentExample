public class Student {

//    Instance variables
    String name;
    int age;
    String hairColor;

    public Student() {
        name = "no name";
        age = 0;
        hairColor = "black";
    }

//    Another constructor with arguments
    public Student(String argName) {
        name = argName;
        age = 0;
        hairColor = "blackArg";
    }

    public Student(String argName, int argAge, String argHairColor) {
        name = argName;
        age = argAge;
        hairColor = argHairColor;
    }
}
