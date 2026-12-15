class student {

    String Name;
    int age;

    public void setName(String Name) {
        this.Name = Name;
    }

    public void setage(int age) {
        this.age = age;
    }

    public String getName() {
        return Name;
    }

    public int getage() {
        return age;
    }
}

public class Main {

    public static void main(String[] args) {

        student sc = new student();

        sc.setName("sandhya");
        sc.setage(21);

        System.out.println("name:" + sc.getName());
        System.out.println("age:" + sc.getage());
    }

}
