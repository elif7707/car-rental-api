package com.carrental.system;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "rentals")
@Getter
@Setter
@NoArgsConstructor

public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many is for Rental because it's the name of the class, and One is for both car and customer.
    @ManyToOne
    @JoinColumn(name = "car_id", nullable = false) // nullable = false means this column cannot be left blank
    private Car car;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "pickup_branch_id", nullable = false)
    private Branch pickupBranch;

    private LocalDate startDate;
    private LocalDate endDate;
    private Double totalPrice;

}
