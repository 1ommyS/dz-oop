public class Car {
    private String make;
    private String model;
    private int year;
    private double price;

    public Car(String make, String model, int year, double price){
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 2025) {
            System.err.println("неправильно указан год");
            return;
        }
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0){
            System.err.println("неправильно указана цена");
            return;
        }
        this.price = price;
    }
    void getCarDetails(){
        System.out.println(String.format(
                "Марка: %s, Модель: %s, Год выпуска %d, Цена %f",
                make,model,year,price
        ));
    }
}

