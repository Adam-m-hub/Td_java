public final class Email {
    private String value;
    public Email(String address){
        if(address == null) {
            throw new IllegalArgumentException("Email ne peut pas etre nul");
        }
        if(!address.contains("@")) {
            throw new IllegalArgumentException("L'email doit contenir '@' ");
        }
        if(!address.contains(".")) {
            throw new IllegalArgumentException("L'email doit contenir '.' ");
        }
        if(address.contains(" ")) {
            throw new IllegalArgumentException("L'email ne doit pas contenir un space ");
        }
        this.value=address;

    }
    public String getValue(){
        return this.value;
    }

    public String toString(){
        return value;
    }
    
}
class  Main {
    public static void main(String[] arg){

        Email email1=new Email("adam@example.com");
        System.out.println("L'email est :"+email1.getValue());
        
        try{
            Email email2=new Email("Adam example.com");
        } catch(IllegalArgumentException e){
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    
}
