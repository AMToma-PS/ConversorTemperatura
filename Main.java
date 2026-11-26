public class Main {
    public static void main(String[] args) {
        ConversorTemperatura conversor = new ConversorTemperatura();
        System.out.println("100 C en Grados Fahrenheit: " + conversor.celsiusAFahrenheit(100));
        System.out.println("212 F en Grados Celsius: " + conversor.fahrenheitACelsius(212));
    }
}
