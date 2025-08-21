class Car{
    String brand;
    String model;
    int year;
    public void startEngine(){
        System.out.println("Двигатель запущен.");
    }
    public void stopEngine(){
        System.out.println("Двигатель остановлен.");
    }
}
class ElectricCar extends Car{
    String brand;
    String model;
    int year;
    @Override
    public void startEngine(){
        System.out.println("Электродвигатель запущен.");
    }
    @Override
    public void stopEngine(){
        System.out.println("Электродвигатель остановлен.");
    }
    public void checkCharge(int a){
        if (a < 20){
            System.out.println("Батарея разряжена, требуется зарядка.");
        }
    }
}


class CarData{
    private String brand;
    private String model;
    private int year;
    public String getBrand(){
        return brand;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    public String getModel(){
        return model;
    }
    public void setModel(String model){
        this.model = model;
    }
    public int getYear(){
        return year;
    }
    public void setYear(int year){
        this.year = year;
    }
}
class CarService{
    public void printCarInfo(CarData carData){
        System.out.println("Информация об автомобиле (анемичная модель)");
        System.out.println("Марка - " + carData.getBrand());
        System.out.println("Модель - " + carData.getModel());
        System.out.println("Год выпуска - " + carData.getYear());
    }
}
class FunctionalCar{
    private String brand;
    private String model;
    private int year;

    public String getBrand(){
        return brand;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    public String getModel(){
        return model;
    }
    public void setModel(String model){
        this.model = model;
    }
    public int getYear(){
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }

    public void startEngine(){
        System.out.println("Двигатель запущен.");
    }
    public void stopEngine(){
        System.out.println("Двигатель остановлен.");
    }
    public void printCarInfo(){
        System.out.println("Информация об автомобиле");
        System.out.println("Марка - " + getBrand());
        System.out.println("Модель - " + getModel());
        System.out.println("Год выпуска - " + getYear());
    }
    public void printCarInfoAndStartEngine(){
        System.out.println("Двигатель запущен.");
        System.out.println("Информация об автомобиле");
        System.out.println("Марка - " + getBrand());
        System.out.println("Модель - " + getModel());
        System.out.println("Год выпуска - " + getYear());
    }
    public void printCarInfoAndStopEngine(){
        System.out.println("Двигатель остановлен.");
        System.out.println("Информация об автомобиле");
        System.out.println("Марка - " + getBrand());
        System.out.println("Модель - " + getModel());
        System.out.println("Год выпуска - " + getYear());
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("Подзадание 1");
        Car car = new Car();
        car.startEngine();
        car.stopEngine();
        System.out.println();
        System.out.println("Подзадания 2-5");
        ElectricCar electricCar = new ElectricCar();
        try{
            electricCar.startEngine();
            electricCar.stopEngine();
            electricCar.checkCharge(15);
        }
        catch(NullPointerException exception){
            System.out.println("Произошло исключение: методы вызваны на null-объекте.");
        }
        System.out.println();
        System.out.println("Подзадание 6");
        CarData carData = new CarData(); //объект класса CarData (анемичная модель)
        CarService carService = new CarService(); //объект класса CarService (анемичная модель)
        carData.setBrand("Lada"); //установка марки машины, отделена от бизнес-логики (анемичная модель)
        carData.setModel("Granta"); //установка модели машины, отделена от бизнес-логики (анемичная модель)
        carData.setYear(2017); //установка года, выпуска машины, отделена от бизнес-логики (анемичная модель)
        carService.printCarInfo(carData); //начало бизнес-логики, вывод информации о машине (передается объект CarData) (анемичная модель)
        System.out.println();
        FunctionalCar functionalCar = new FunctionalCar(); //объект класса FunctionalCar
        functionalCar.setBrand("Lada"); //установка марки машины
        functionalCar.setModel("Granta"); //установка модели машины
        functionalCar.setYear(2017); //установка года выпуска машины
        functionalCar.startEngine(); //запуск двигателя
        System.out.println();
        functionalCar.stopEngine(); //остановка двигателя
        System.out.println();
        functionalCar.printCarInfo(); //вывод информации о машине, по сравнению с анем. моделью более компактно
        System.out.println();
        functionalCar.printCarInfoAndStartEngine(); //вывод информации о машине и запуск двигателя
        System.out.println();
        functionalCar.printCarInfoAndStopEngine(); //вывод информации о машине и остановка двигателя
    }
}