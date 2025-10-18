package com.directi.training.srp.exercise;

import java.util.List;

public class CarManager {
    CarRepository repository = new CarRepository();
    CarFormatter formatter = new CarFormatter();
    CarComparator specifications = new CarComparator();

    public Car getFromDb(final String carId)
    {
        return repository.getFromDb(carId);
    }

    public List<Car> getAllCars()
    {
        return repository.getAllCars();
    }

    public String getCarsNames(List<Car> cars)
    {
        return formatter.getCarsNames(cars);
    }

    public Car getBestCar(List<Car> cars)
    {
        return specifications.getBestCar(cars);
    }

}
