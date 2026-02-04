public class Main {

    public static void main(String[] args){

        Person billi = new Person("Billi", 33, "Programmer");
        Person anna = new Person("Anna", 25, "Teacher");
        Person bob = new Person("Bob", 23, "Engineer");

        billi.printInfo();
        anna.printInfo();
        bob.printInfo();

        System.out.println("\nInformation before");
        bob.printInfo();
        bob.changeProfession("Programmer");
        System.out.println("Information after");
        bob.printInfo();

    }
}
