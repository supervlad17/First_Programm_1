public class Main {
    public static void main(String[] args) {

        // Количество миль = стоимость билета / 20
        int ticketcost = 10000;
        int rubles_for_a_mile = 20;

        int amount_of_miles = ticketcost / rubles_for_a_mile;

        int bonus = amount_of_miles;

        System.out.println("Количество начисленных миль за купленный билет: " + bonus);
    }
}




