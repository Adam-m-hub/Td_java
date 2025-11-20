public class User {
    private String username;
    private String email;
    public User(String name, String email){
        this.username=name;
        this.email=email; 
    }
    public String toString() {
        return "User{" +
                "Username='" + username + '\'' +
                ", Email='" + email + '\'' +
                '}';
    }
    
}
 class Main {
public static void main(String[] arg){
    User u1= new User("Adam", "adam@gmail.com");
    User u2= new User("Ali", "Ali@gmail.com");
    System.out.println(u1);
    System.out.println(u2);
    u2 = u1 ; // Ici on assigne la reference de u1 a u2
    System.out.println(u2); // Affiche les memes informations que u1
}
}
