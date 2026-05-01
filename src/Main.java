public class Main {
    public static void main(String[] args) {
        int ticketPrice = 13676;
        int rublesPerMile = 20;
        int bonusMiles = ticketPrice / rublesPerMile;
        System.out.println("За билет стоимостью " + ticketPrice + " руб. начислено " + bonusMiles + " миль.");
    }
}