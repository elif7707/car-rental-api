package com.carrental.system;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")

public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService){
        this.rentalService = rentalService;
    }

    @GetMapping
    public List<RentalResponse> getAllRentals(){
        return rentalService.getAllRentals();
    }

    @PostMapping
    public RentalResponse createRental(@RequestBody RentalRequest request){
        return rentalService.createRental(request);
    }

}
