package com.pluralsight;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Vehicle extends Asset{
    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }
    @Override
    public double getValue(){
        double reduced = getOriginalCost();
        int age = (2026-year);
        if(age<=3){
            reduced -= getOriginalCost()*(age * 0.03);
        }
        else if(age>=4 && age<=6){
            reduced -= getOriginalCost()*(age *0.06);
        }else if(age>=7 && age<=10){
            reduced -= getOriginalCost()*(age *0.08);}
        else{
            reduced = 1000.00;
        }
        boolean isRelaible = makeModel.toLowerCase().contains("honda") || makeModel.toLowerCase().contains("toyota");
        if(odometer > 100000 && !isRelaible){
                reduced =(reduced * 0.75);
            }
            return reduced;
        }

    }

