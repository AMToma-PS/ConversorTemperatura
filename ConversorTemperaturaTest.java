public class ConversorTemperaturaTest {
    public static void main(String[] args) {
        ConversorTemperatura conversor = new ConversorTemperatura();

        assert conversor.celsiusAFahrenheit(100) == 212 : "Error en celsiusAFahrenheit()";
        assert conversor.fahrenheitACelsius(212) == 100 : "Error en fahrenheitACelsius()";

        System.out.println("Todos los tests pasaron correctamente.");
    }
}
