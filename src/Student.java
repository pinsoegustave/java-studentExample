public class Student {

//    Instance variables
    private String name;
    private int age;
    private  String hairColor;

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

//    Used for printing
    public String toString() {

        String display = "Name: " + name;
        display += " - Age: " + getAge();
        display += " - Hair Color: " + hairColor;
        return display;
    }

//    Accessor methods (getters)
    public String getName() {
        return name;
    }

    public int getAge() {
        if (age > 35) {
            return 35;
        }
        else  {
            return age;
        }
    }

//    Mutator methods (setters)
    public void setHairColor(String newColor) {

        if (age >= 16) {
            hairColor = newColor;
        }
    }

//    This causes the student to have a birthday
    public void haveBirthday() {
        System.out.println(name + ": Happy birthday to me!");
        age++;
    }
}
