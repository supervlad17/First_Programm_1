public class Main {
    public static void main(String[] args) {

        // Количество миль = стоимость билета / 20
        int ticketCost = 5000;
        int rublesForMile = 20;

        int amountOfMiles = ticketCost / rublesForMile;

        int bonus = amountOfMiles;

        System.out.println("Количество начисленных миль за купленный билет: " + bonus);
    }
}




