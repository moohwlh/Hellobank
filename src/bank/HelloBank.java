package bank;

public class HelloBank  {
    private String bankName;
    private String city;
    int yearFounded; 
    
    public HelloBank(String name, String city, int year) {
        this.bankName = name;
        this.city = city;
        this.yearFounded = year;
    }
    public void greetCustomer(String customerName) {
        System.out.println("Bienvenue à " + bankName + " (" + city + ") depuis " + yearFounded + ", cher " + customerName + "!");

    }
    public static void info() {
        System.out.println("UPPA Bank - Systéme de démonstration Java. ");


    }
}