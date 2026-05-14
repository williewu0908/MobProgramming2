package MovieRental;

public class MovieRentalSystem {

    public static void main(String[] args) {
        // Use Case A: 建立 4 部電影
        Movie newFilm = new Movie("我的名字", new NewMoviePricing());
        Movie oldFilm1 = new Movie("K-O", new OldMoviePricing());
        Movie oldFilm2 = new Movie("涼宮春日的", new OldMoviePricing());
        Movie childFilm = new Movie("GIVEN", new ChildMoviePricing());

        // Use Case B: 建立 4 位顧客
        Customer lunlun = new Customer("倫倫");
        Customer rikka = new Customer("六花醬");
        Customer keon = new Customer("K昂");
        Customer shijia = new Customer("史家瑩");

        // Use Case C: 建立 7 筆租借資料
        lunlun.addRental(new Rental(childFilm, 8)); // 倫倫: GIVEN/8天
        lunlun.addRental(new Rental(newFilm, 7));   // 倫倫: 我的名字/7天
        
        rikka.addRental(new Rental(newFilm, 8));    // 六花醬: 我的名字/8天
        rikka.addRental(new Rental(oldFilm1, 7));   // 六花醬: K-O/7天
        rikka.addRental(new Rental(oldFilm2, 8));   // 六花醬: 涼宮春日的/8天
        
        keon.addRental(new Rental(oldFilm1, 7));    // K昂: K-O/7天
        
        shijia.addRental(new Rental(childFilm, 8)); // 史家瑩: GIVEN/8天

        // Use Case D: 印出 4 位顧客的 statement()
        System.out.println(lunlun.statement());
        System.out.println("--------------------------------------------------");
        System.out.println(rikka.statement());
        System.out.println("--------------------------------------------------");
        System.out.println(keon.statement());
        System.out.println("--------------------------------------------------");
        System.out.println(shijia.statement());
        System.out.println("--------------------------------------------------");

        // Use Case E: 新片- 我的名字，在上檔了2個月之後，變成舊片
        System.out.println("=== 兩個月後，「我的名字」變為舊片 ===");
        newFilm.setPricingStrategy(new OldMoviePricing());

        // 再次驗證轉換後的計算結果
        Customer lunlunTest = new Customer("倫倫(兩個月後)");
        lunlunTest.addRental(new Rental(newFilm, 7)); // 倫倫: 我的名字/7天 (但是用舊片計價)
        System.out.println(lunlunTest.statement());
    }
}
