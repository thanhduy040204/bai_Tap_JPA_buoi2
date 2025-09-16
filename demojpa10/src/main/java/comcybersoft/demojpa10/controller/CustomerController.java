package comcybersoft.demojpa10.controller;

import comcybersoft.demojpa10.dto.CustomerDTO;
import comcybersoft.demojpa10.entity.Customer;
import comcybersoft.demojpa10.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping
    public List<CustomerDTO> getAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        // mapping entity → dto
        return customers.stream()
                .map(c -> new CustomerDTO(c.getId(), c.getName(), c.getPhone()))
                .collect(Collectors.toList());
    }
    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerRepository.save(customer);
    }
}
