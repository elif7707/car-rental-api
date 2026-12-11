package com.carrental.system;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String brand;
    private String model;

    @Column(name = "daily_price") // If the column name in the database uses an underscore, this is how we map it in Java
    private Double dailyPrice;
    private Integer year;
    private String segment;

    @Column(name = "available")
    private Boolean available;

}
