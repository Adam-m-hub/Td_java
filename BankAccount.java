 
public class BankAccount {
 
    private String iban;
 
    private long balanceInCents;
 
    public BankAccount(String iban, long initialBalance) {
        
       
        if (iban == null || iban.isBlank()) {
            throw new IllegalArgumentException("L'IBAN ne peut pas être vide.");
        }
 
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Le solde initial ne peut pas être négatif.");
        }

        this.iban = iban;
        this.balanceInCents = initialBalance;
    }
 
    public void deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du dépôt doit être positif.");
        }
        balanceInCents += amount;
    }
 
    public void withdraw(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du retrait doit être positif.");
        }

        if (amount > balanceInCents) {
            throw new IllegalArgumentException("Fonds insuffisants pour ce retrait.");
        }

        balanceInCents -= amount;
    }
 
    public long getBalanceInCents() {
        return balanceInCents;
    }

 
    public String getFormattedBalance() {
        long euros = balanceInCents / 100;
        long cents = balanceInCents % 100;

        String centsFormatted = (cents < 10) ? ("0" + cents) : String.valueOf(cents);

        return euros + "." + centsFormatted + " EUR";
    }
}


class main{
    public static void main (String[] arg){
       BankAccount compte = new BankAccount("MA123456789", 5000); 
       compte.deposit(2000); 
       compte.withdraw(1000); 
        System.out.println(compte.getFormattedBalance());
    try {
        BankAccount compte2=new BankAccount("esy4589",-4670);
    }catch(Exception e){
        System.out.println(e.getMessage());
    }


    }
}