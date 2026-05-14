package MovieRental;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private List<Rental> rentals;

    public Customer(String name) {
        this.name = name;
        this.rentals = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public double calculateTotalPoints() {
        double totalPoints = 0.0;
        for (Rental rental : rentals) {
            totalPoints += rental.getPoints();
        }
        return totalPoints;
    }

    public double calculateTotalPrice() {
        double totalPrice = 0.0;
        for (Rental rental : rentals) {
            totalPrice += rental.getPrice();
        }
        return totalPrice;
    }

    // 產生報表 (符合題目要求印出各項資訊)
    public String statement() {
        StringBuilder sb = new StringBuilder();
        sb.append("客戶 ").append(name).append(" 的租借紀錄：\n");
        for (Rental rental : rentals) {
            sb.append("\t").append(rental.getMovie().getName())
              .append("\t租期: ").append(rental.getRentalDays()).append(" 天")
              .append("\t費用: $").append(rental.getPrice()).append("\n");
        }
        sb.append("花費總額：$").append(calculateTotalPrice()).append("\n");
        sb.append("獲得常客積點：").append(calculateTotalPoints()).append(" 點\n");
        return sb.toString();
    }
}
