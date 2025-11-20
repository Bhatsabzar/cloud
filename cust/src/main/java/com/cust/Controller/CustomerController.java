package com.cust.Controller;

import com.cust.Entity.Customer;
import com.cust.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequestMapping("/cust")
public class CustomerController {

   @Autowired
    CustomerService service;


    @PostMapping("/create")
    public Customer ceateCust(@RequestBody Customer customer){
        return service.createCust(customer);
    }

    @GetMapping("/get/{id}")
    public Customer getCustById(@PathVariable Long id){
        return service.getById(id);
    }
//
//    @GetMapping("/getAll")
//    public List<Customer>getAll(){
//        return service.getAll();
//    }
//
//    @PutMapping("/update/{id}")
//    public Customer updateCust(@RequestBody Customer customer,@PathVariable long id){
//        return service.updateCust(customer,id);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delCust(@PathVariable Long id){
//        service.delcust(id);
//    }

    @GetMapping("/check")
public String fun(){
        return "Hello World ";
}

//@GetMapping("/getcal/{id}")
//public Calculation FetchAllById(@PathVariable long id){
//
//        return   client.getData(id);
//}

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Customer Controller!";
    }


}
