package q5;

public class Main {

    public static void main(String[] args) {
        Parent obj = new Child();

        obj.display(); // "Child display"
        System.out.println(obj.name); // "Parent"

    }

}
