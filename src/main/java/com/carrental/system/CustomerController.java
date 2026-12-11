package com.carrental.system;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // states that this class is a controller which meets the HTTP requests
@RequestMapping("/api/customers")

public class CustomerController {

    private final CustomerService customerService; // encapsulation

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // The structure that lists all customers when an HTTP GET request arrives
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable Long id) {
        return customerService.getCustomer(id);
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerService.addCustomer(customer);
    }


    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id, @RequestBody Customer updatedCustomer) {
        return customerService.updateCustomer(id, updatedCustomer);
    }


    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
    }



}
