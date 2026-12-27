package ma.sid.customerservice.services.impls;

import lombok.AllArgsConstructor;
import ma.sid.customerservice.entities.Customer;
import ma.sid.customerservice.repositories.CustomerRepository;
import ma.sid.customerservice.services.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    @Override
    public List<Customer> getAllCustomers(){
        return (List<Customer>) customerRepository.findAll();
    }
    @Override
    public Customer getCustomerById(Long id){
        return customerRepository.findById(id).orElseThrow(()-> new RuntimeException("Customer not found"));
    }
    @Override
    public Customer saveCustomer(Customer customer){
        return customerRepository.save(customer);
    }


}
