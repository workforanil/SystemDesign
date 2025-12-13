package observerDesignPattern.push;

public class TvObserver implements Observer {
    @Override
    public void update(WeatherData weatherData) {
        IO.println("TV updates: " + weatherData.weatherCondition() + " : " + weatherData.temperature());
    }
}
