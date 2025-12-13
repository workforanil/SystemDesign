package observerDesignPattern.push;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation {
    private final List<Observer> observerList = new ArrayList<Observer>();
    private WeatherData weatherData;

    public void addObserver(Observer observer) {
        observerList.add(observer);
    }

    public void removeObserver(Observer observer) {}

    public void sendWeatherData(WeatherData weatherData) {
        this.weatherData = weatherData;
        notifyObservers();
    }

    public void notifyObservers() {
        for(Observer observer : observerList) {
            observer.update(weatherData);
        }
    }
}
