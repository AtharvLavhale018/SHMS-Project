package com.example.SHMS.Rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SHMS.DTO.Billing;
import com.example.SHMS.DTO.BillingRequest;
import com.example.SHMS.Service.BillingService;

@RestController
@RequestMapping("/billing")
public class BillingRestController {

	@Autowired
	private BillingService billingService;
	
	
	// create bill
	@PostMapping
	public Billing createBill(@RequestBody BillingRequest request) {
		return billingService.createBill(request);
	}
	
	
	// edit bill
	@PutMapping("/{id}")
	public Billing updateBill(@PathVariable Long id,@RequestBody BillingRequest request) {
		return billingService.updateBill(id, request);
	}
	 
	
	// get all bills
	@GetMapping
	public List<Billing> getAllBills(){
		return billingService.getAllBills();
	}
	
	
	// get bills by Id
	@GetMapping("/{id}")
	public Billing getBillById(@PathVariable Long id) {
		return billingService.getBillByID(id);
	}
	
	
	// delete bill
	@DeleteMapping("/{id}")
	public void deleteBill(@PathVariable Long id) {
		billingService.deleteBill(id);
	}
	
	
}
