public class Person {
    String name;
    String phoneNumber;
    Person left, right;

    public Person(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.left = this.right = null;
    }
}
