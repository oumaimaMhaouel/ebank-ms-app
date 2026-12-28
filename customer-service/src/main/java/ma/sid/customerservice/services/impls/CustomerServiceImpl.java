package ma.sid.customerservice.services.impls;

import lombok.AllArgsConstructor;
import ma.sid.customerservice.entities.Customer;
import ma.sid.customerservice.repositories.CustomerRepository;
import ma.sid.customerservice.services.CustomerService;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    @McpTool(description = "Get All customers")
    @Override
    public List<Customer> getAllCustomers(){
        return (List<Customer>) customerRepository.findAll();
    }

    @McpTool(description = "Find customer by id")
    @Override
    public Customer getCustomerById(@McpToolParam(description = "Customer id")
            Long id){
        return customerRepository.findById(id).orElseThrow(()-> new RuntimeException("Customer not found"));
    }
    @McpTool(description = "Save customer")
    @Override
    public Customer saveCustomer(@McpToolParam(description = "the customer to save (name,email)") Customer customer){
        return customerRepository.save(customer);
    }


}
