package observerDesignPattern.push;

public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();
        Observer radioObserver = new RadioObserver();
        Observer tvObserver = new  TvObserver();

        weatherStation.addObserver(radioObserver);
        weatherStation.addObserver(tvObserver);

        WeatherData weatherData = new WeatherData("Good", "32C");

        weatherStation.sendWeatherData(weatherData);

    }

}
