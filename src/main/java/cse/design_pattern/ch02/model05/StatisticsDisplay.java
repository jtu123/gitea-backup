/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cse.design_pattern.ch02.model05;

import java.util.concurrent.Flow;
import java.util.concurrent.Flow.Subscriber;

/**
 *
 * @author 916-stu
 */
public class StatisticsDisplay implements Subscriber<WeatherData.Values>, DisplayElement {
    
    private float maxTemp = 0.0f;
    private float minTemp=200.f;
    private float tempSum = 0.0f;
    private int numReadings = 0;
    
    private Flow.Subscription subscription = null; //구독하는 데이터를 획득할 수 있게 해주는 객체
    
     @Override
    public void onSubscribe(Flow.Subscription subscription) {
        this.subscription=subscription;
        subscription.request(1);
    }

    @Override
    public void onNext(WeatherData.Values item) {
        float temp = item.getTemperature();
        tempSum +=temp;
        numReadings +=1;
        
        if(temp > maxTemp) {
            maxTemp = temp;
        }
        if(temp < minTemp){
            minTemp = temp;
        }
        display();
        
        subscription.request(1); //필수
    }

    @Override
    public void onError(Throwable throwable) {
        throw new UnsupportedOperationException("CurrentConditionsDisplay.onError: Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void onComplete() {
        throw new UnsupportedOperationException("CurrentConditionsDisplay.onComplete: Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void display() {
        System.out.printf("Avg/Max/Min temperature = %2.f / %2.f / %2.f%n",
                tempSum / numReadings / maxTemp / minTemp);
    }
    
}
