package observerDesignPattern.push;

public class RadioObserver implements Observer {

    @Override
    public void update(WeatherData weatherData) {
        IO.println("Radio updates: " + weatherData.weatherCondition() + " : " + weatherData.temperature());
    }
}
