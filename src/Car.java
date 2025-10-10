public class Car {
    private String make; //(марка)
    private String model; //(модель)
    private int year; //(год выпуска)
    private double price;//(цена)

    public Car (String make, String model, int year, double price){
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    void getCarDetails(){
        System.out.println(String.format("Машина имеет следующие характеристики: марка - %s, модель - %s, год выпуска - %d, цена - %.2f.", make, model, year, price));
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
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
