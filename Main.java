public class Main {
    public static void main(String[] args) {
        ConversorTemperatura conversor = new ConversorTemperatura();
        System.out.println("100 C en Fahrenheit: " + conversor.celsiusAFahrenheit(100));
        System.out.println("212 F en Celsius: " + conversor.fahrenheitACelsius(212));
    }
}
