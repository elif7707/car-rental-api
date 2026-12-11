package com.carrental.system;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter

public class RentalResponse {

    private Long rentalId;
    private String customerFirstName;
    private String carBrand;
    private String carModel;
    private String customerLastName;
    private String branchName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double totalPrice;
}
