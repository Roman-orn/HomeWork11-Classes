public class Person {

    String name;
    int age;
    String profession;

    Person(String name, int age, String profession){
        this.name = name;
        this.age = age;
        this.profession = profession;
    }

    void printInfo(){
        System.out.printf("Name: %-6s, Age: %d, Profession: %-10s\n", name, age, profession);
    }

    void changeProfession(String newProfession){
        this.profession = newProfession;
    }
}
