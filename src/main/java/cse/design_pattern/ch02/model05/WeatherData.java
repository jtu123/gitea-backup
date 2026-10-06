/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cse.design_pattern.ch02.model05;

import java.util.concurrent.SubmissionPublisher;

/**
 *
 * @author 916-stu
 */
public class WeatherData extends SubmissionPublisher<WeatherData.Values> {
    
    private WeatherData.Values values = new WeatherData.Values(0.0f,0.f,0f);
    
    public void setMeasurements(float temperature, float humidity, float pressure){
        this.values.setTemperature(temperature);
        this.values.setHumidity(humidity);
        this.values.setPressure(pressure);
        
        this.submit(values);
        try{
            Thread.sleep(150); //'msec
        } catch (InterruptedException ex){
            System.getLogger(WeatherData.class.getName()).log(System.Logger.Level.ERROR,(String) null,ex);
        }
    }
    
    public class Values {
        private float temperature;
        private float humidity;
        private float pressure;

        public Values(float temperature, float humidity, float pressure) {
            this.temperature = temperature;
            this.humidity = humidity;
            this.pressure = pressure;
        }

        public float getTemperature() {
            return temperature;
        }

        public float getHumidity() {
            return humidity;
        }

        public float getPressure() {
            return pressure;
        }

        public void setTemperature(float temperature) {
            this.temperature = temperature;
        }

        public void setHumidity(float humidity) {
            this.humidity = humidity;
        }

        public void setPressure(float pressure) {
            this.pressure = pressure;
        }
        
        
    }
    
}
