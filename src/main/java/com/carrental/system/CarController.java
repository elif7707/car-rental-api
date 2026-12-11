package com.carrental.system; // The address of the file in the project. Just like the postal address of a house,
// it shows where Java can find this class in the project.


// Imports the ready-made tools Spring Boot offers us (@RestController, @GetMapping, etc.) and Java's
// list structure (List) so that we can use them in this file.

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Hangs a "REST API Door" sign on this class. It tells Spring Boot: "This class will not show a web
// page (HTML); it will return data directly (raw text in JSON format)."

@RequestMapping("/api/cars") // Sets the main web address people from the outside world use to reach this class. When
// http://localhost:8080/api/cars is typed into a web browser, the request goes straight to this class.


public class CarController {

    private final CarService carService;

    // We connect to the Service with the constructor method
    public CarController(CarService carService) {

        this.carService = carService;
    }

    // The door that lists all cars when an HTTP GET request arrives
    @GetMapping
    public List<Car> getAllCars() {

        return carService.getAllCars();
    }

    @GetMapping("/{id}")
    public Car getCar(@PathVariable Long id) {
        return carService.getCar(id);
    }

    @PostMapping
    public Car addCar(@RequestBody Car car) {
        return carService.addCar(car);
    }

    @PutMapping("/{id}")
    public Car updateCar(@PathVariable Long id, @RequestBody Car updatedCar) {
        return carService.updateCar(id, updatedCar);
    }

    @DeleteMapping("/{id}")
    public void deleteCar(@PathVariable Long id) {
        carService.deleteCar(id);
    }
}
