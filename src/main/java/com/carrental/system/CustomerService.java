package com.carrental.system;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public List<Customer> getAllCustomers() {

        return customerRepository.findAll();
    }

    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public Customer getCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }

    public Customer updateCustomer(Long id, Customer updatedCustomer) {

        Customer existing = getCustomer(id);

        existing.setFirstName(updatedCustomer.getFirstName());
        existing.setAge(updatedCustomer.getAge());
        existing.setLastName(updatedCustomer.getLastName());
        existing.setLicenseYear(updatedCustomer.getLicenseYear());

        return customerRepository.save(existing); // to write the changes on db, we should save it. Otherwise it will stay only in the memory of Java.
    }

    public void deleteCustomer(Long id) {

        Customer customerToDelete = getCustomer(id);
        customerRepository.delete(customerToDelete);
    }

}
