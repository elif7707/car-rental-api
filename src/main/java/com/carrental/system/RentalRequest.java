package com.carrental.system;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RentalRequest {
    private Long carId;
    private Long customerId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long pickupBranchId;
}
