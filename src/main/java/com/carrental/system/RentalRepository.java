package com.carrental.system;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import org.springframework.stereotype.Repository;
@Repository
public interface RentalRepository extends JpaRepository<Rental, Long>{

    boolean existsByCarIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long carId, LocalDate endDate, LocalDate startDate);

}

// existsByCarIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual is a derived query

// exists by: checks is there any record that fits to the condition, returns true or false
// CarId: id of the car to be rented


// StartDateLessThanEqual: means StartDate + LessThanEqual
// EndDateGreaterThanEqual: means EndDate + GreaterThanEqual
// Checks for date overlap: an existing rental of this car starts on or before the new end date AND ends on or after the new start date.
