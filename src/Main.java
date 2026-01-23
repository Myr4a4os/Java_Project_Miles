public class Main {
    public static void main(String[] args) {
        int ticketPrice = 13_676; // стоимость билета в рублях (можно изменить)

        int miles = ticketPrice / 20; // целочисленное деление — дроби отбрасываются

        System.out.println("Начислено миль: " + miles);
    }
}