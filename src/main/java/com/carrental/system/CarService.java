package com.carrental.system;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {

    // By making it 'final' we guarantee that this helper is never changed later.
    private final CarRepository carRepository;

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    // public: This method can be accessed from outside.
    // List<Car>: A list of cars will be returned.
    // findAll(): not a function you defined yourself, but one provided out-of-the-box by Spring Data JPA (JpaRepository).

    public Car getCar(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " + id));
    }

    public Car addCar(Car car) {

        return carRepository.save(car);
    }

    public Car updateCar(Long id, Car updatedCar) {
        Car existing = getCar(id);

        existing.setBrand(updatedCar.getBrand());
        existing.setModel(updatedCar.getModel());
        existing.setDailyPrice(updatedCar.getDailyPrice());
        existing.setYear(updatedCar.getYear());
        existing.setSegment(updatedCar.getSegment());
        existing.setAvailable(updatedCar.getAvailable());

        return carRepository.save(existing);
    }

    public void deleteCar(Long id) {

        Car carToDelete = getCar(id);
        carRepository.delete(carToDelete);
    }


}
