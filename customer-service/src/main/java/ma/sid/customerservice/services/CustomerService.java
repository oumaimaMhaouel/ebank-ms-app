package ma.sid.customerservice.services;

import ma.sid.customerservice.entities.Customer;

import java.util.List;

public interface CustomerService {

    List<Customer> getAllCustomers();
    Customer getCustomerById(Long id);
    Customer saveCustomer(Customer customer);


}
