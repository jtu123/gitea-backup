/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cse.design_pattern.ch02.model05;

/**
 *
 * @author 권준한
 */
public class WeatherStation {
    
     public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        CurrentConditonsDisplay currentDisplay =
                new CurrentConditonsDisplay();
        StatisticsDisplay statisticsDisplay =
                new StatisticsDisplay();

        weatherData.subscribe(currentDisplay);
        weatherData.subscribe(statisticsDisplay);

        weatherData.setMeasurements(80, 65, 30.4f);
        weatherData.setMeasurements(82, 70, 29.2f);
        weatherData.setMeasurements(78, 90, 29.2f);
    }
    
}
