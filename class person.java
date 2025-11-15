class  person {
    char name= "mohammad";
    int age = 23;


    void display() {
        system.out.println(extracted());
        
    }


    private String extracted() {
        return name+ " " + age;
    }
}

public class Main {
    public static void main (String[] args) {
        person p = new person();
        p.display();
        }
    
}
