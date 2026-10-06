/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cse.design_pattern.ch02.model05;

import cse.design_pattern.ch02.model05.WeatherData.Values;
import java.util.concurrent.Flow;

/**
 *
 * @author 916-stu
 */
public class CurrentConditonsDisplay implements Flow.Subscriber<WeatherData.Values>, DisplayElement {

    private float temperature;
    private float humidity;
    // private float pressure;
    
    private Flow.Subscription subscription = null; // 구독하는 데이터를 획득할 수 있게 해주는 객체

    @Override
    public void onSubscribe(Flow.Subscription subscription) {
        this.subscription = subscription;
        subscription.request(1);
    }

    @Override
    public void onNext(Values item) {
        this.temperature = item.getTemperature();
        this.humidity = item.getHumidity();
        display();
        
        subscription.request(1); // 필수!
    }

    @Override
    public void onError(Throwable throwable) {
        throw new UnsupportedOperationException("CurrentConditonsDisplay.onError. Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void onComplete() {
        throw new UnsupportedOperationException("CurrentConditonsDisplay.onComplete. Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void display(){
        System.out.printf("Current conditions: %f F degrees and %f humidity%n", 
                this.temperature, this.humidity);
    }
}
