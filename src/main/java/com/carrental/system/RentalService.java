package com.carrental.system;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RentalService {

    // Rental process needs the data of these three classes, that's why we created fields for them, Spring will fill these fields with objects. (dependency injection)
    private final RentalRepository rentalRepository;
    private final CarService carService;
    private final CustomerService customerService;
    private final BranchService branchService;

    public List<RentalResponse> getAllRentals() {
        return rentalRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public RentalResponse createRental(RentalRequest request) {
        // 1-2. Do the car, customer and branch exist? If not → 404
        Car car = carService.getCar(request.getCarId());
        Customer customer = customerService.getCustomer(request.getCustomerId());
        Branch pickupBranch = branchService.getBranch(request.getPickupBranchId());

        // 3. The end date cannot be before the start date → 400
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new InvalidRequestException("End date cannot be before start date");
        }

        // 4. Is the car available? → 409
        if (!car.getAvailable()) {
            throw new ConflictException("Car is not available for rental");
        }

        // 5. Date overlap for the same car → 409
        if (rentalRepository.existsByCarIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                car.getId(), request.getEndDate(), request.getStartDate())) {
            throw new ConflictException("Car is already rented for these dates");
        }

        // 6. Price: number of days × daily price
        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;
        double totalPrice = days * car.getDailyPrice();

        // 7. Create rental process and save.
        // NOTE: Repositories save only entities, so we map the DTO (RentalRequest) to a Rental entity first.
        Rental rental = new Rental();
        rental.setCar(car);
        rental.setCustomer(customer);
        rental.setStartDate(request.getStartDate());
        rental.setEndDate(request.getEndDate());
        rental.setTotalPrice(totalPrice);
        rental.setPickupBranch(pickupBranch);

        Rental saved = rentalRepository.save(rental);
        return toResponse(saved);
    }

    private RentalResponse toResponse(Rental rental) {
        RentalResponse response = new RentalResponse();

        response.setRentalId(rental.getId());
        response.setCarBrand(rental.getCar().getBrand());
        response.setCarModel(rental.getCar().getModel());
        response.setCustomerFirstName(rental.getCustomer().getFirstName());
        response.setCustomerLastName(rental.getCustomer().getLastName());
        response.setBranchName(rental.getPickupBranch().getName());
        response.setStartDate(rental.getStartDate());
        response.setEndDate(rental.getEndDate());
        response.setTotalPrice(rental.getTotalPrice());

        return response;
    }
}
