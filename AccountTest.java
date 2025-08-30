public class AccountTest {
    public static void main(String[] args) {
        SavingsAccount sa0001 = new SavingsAccount();
        sa0001.balance = 1000;
        sa0001.name = "Amira";
        sa0001.deposit(1000);
        sa0001.interestRate = 0.02;
        sa0001.balance += sa0001.calsInterest();
        sa0001.withdraw(500);

        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.balance = 2000;
        sa0002.deposit(2000);
        sa0002.name = "Celestielle";
        sa0002.interestRate = 0.03;
        sa0002.balance += sa0002.calsInterest();
        sa0002.withdraw(1000);
        sa0001.displayAccount();
        sa0002.displayAccount();

        System.out.println("\n=== Simulasi Obligasi ===");
        
        Bond bond1 = new Bond();
        bond1.name = "Amira";
        bond1.balance = 1540.0;
        bond1.setTermAndRate(45); 

        while (bond1.monthsRemaining > 0) {
            bond1.earnInterest();
        }

        System.out.println("--------------------------");
        System.out.println("Obligasi Milik "+bond1.name+" Sudah Jatuh Tempo! ");
        System.out.println("--------------------------");

        Bond bond2 = new Bond();
        bond2.name = "Celestielle";
        bond2.balance = 3120.0;
        bond2.setTermAndRate(20); 


        while (bond2.monthsRemaining > 0) {
            bond2.earnInterest();
        }

        System.out.println("--------------------------");
        System.out.println("Obligasi Milik "+bond2.name+" Sudah Jatuh Tempo! ");
        System.out.println("--------------------------");
    }
    }
    

    

