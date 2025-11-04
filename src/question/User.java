package question;

public class User {
    int id;
    String name;
    int age;
    String email;

    public User(int id, String name,int age, String email){
        this.id=id;
        this.name=name;
        this.age=age;
        this.email=email;
    }

    public String toString(){
        return id + "-" + name + "-" + age + "-" + email ;
    }
}
