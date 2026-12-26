import java.util.Scanner;

public class SukliCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("Magkano ang binili? ");
            double presyo = input.nextDouble();

            System.out.print("Magkano ang bayad? ");
            double bayad = input.nextDouble();

            if (bayad >= presyo) {
                double sukli = bayad - presyo;
                System.out.println("Sukli mo: " + sukli);
            } else {    
                double kulang = presyo - bayad;
                System.out.println("Kulang ang bayad ng: " + kulang);
            }
            
            System.out.print("May susunod paba? (oo/hindi): ");
            String sagot = input.next();

            if (sagot.equalsIgnoreCase("hindi")) {
                break;
            }
            
            System.out.println();
        }
        System.out.println("Salamat!");
        input.close();
    }
}           
      

    

