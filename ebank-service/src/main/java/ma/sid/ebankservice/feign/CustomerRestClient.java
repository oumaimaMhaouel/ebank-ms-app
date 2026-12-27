package ma.sid.ebankservice.feign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.Builder;
import ma.sid.ebankservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {

    @GetMapping("/customers/{id}")
    @CircuitBreaker(name="customer", fallbackMethod = "getDefaultCustomer")
    Customer getCustomerById(@PathVariable Long id  );


    default Customer getDefaultCustomer( Long id,Exception e){
        return new Customer(id,"no name","no email");
    }

}
