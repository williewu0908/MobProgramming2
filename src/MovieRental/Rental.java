package MovieRental;

public class Rental {
    private Movie movie;
    private int rentalDays;

    public Rental(Movie movie, int rentalDays) {
        this.movie = movie;
        this.rentalDays = rentalDays;
    }

    public double getPrice() {
        // 委派給 Movie 處理計價邏輯 (Tell, Don't Ask 原則)
        return movie.calculatePrice(rentalDays);
    }

    public double getPoints() {
        // 委派給 Movie 處理點數邏輯
        return movie.calculatePoints(rentalDays);
    }

    public Movie getMovie() {
        return movie;
    }

    public int getRentalDays() {
        return rentalDays;
    }
}
