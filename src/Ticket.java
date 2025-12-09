public class Ticket {
    private double basePrice;
    private String dayOfWeek;
    private int age;

    public Ticket(String dayOfWeek, double basePrice, int age) {
        this.basePrice = basePrice;
        this.age = age;
        this.dayOfWeek = dayOfWeek.toLowerCase();
    }

    // Calculate ticket price based on day of week and age
    public double calculatePrice() {
        double price = basePrice;

        // Apply discounts for weekdays
    if (dayOfWeek.equals("monday") || dayOfWeek.equals("tuesday") ||
            dayOfWeek.equals("wednesday") || dayOfWeek.equals("thursday") ||
            dayOfWeek.equals("friday")) {
        price = price * 0.90; // 10% off
    }

        // Apply age-based discounts
if (age <= 12) {              // child
        price = price * 0.90;     // 10% off
    } else if (age >= 65) {       // senior
        price = price * 0.95;     // 5% off
    }
        return price;
    }

    // Display the ticket details
    public void displayTicketDetails() {
        System.out.printf("Ticket Details: [Age: %d, Day: %s, Price: $%.2f]%n",
                          age, dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), calculatePrice());
    }

    @Override
    public String toString() {
        return String.format("Ticket [Day: %s, Age: %d, Price: $%.2f]",
                             dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), 
                             age, calculatePrice());
    }
}
