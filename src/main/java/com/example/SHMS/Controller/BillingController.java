package com.example.SHMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.SHMS.DTO.Billing;
import com.example.SHMS.DTO.BillingRequest;
import com.example.SHMS.Service.BillingService;
import com.example.SHMS.Service.PatientService;



@Controller
@RequestMapping("/billing")
public class BillingController {

	@Autowired
	private BillingService billingService;
	
	@Autowired
	private PatientService patientService;
	
	
	// show biiling form
	@GetMapping("/new") 
	public String showBillingFrom(Model model) {
		 model.addAttribute("billingRequest", new BillingRequest());
		 model.addAttribute("patients", patientService.getAllPatients());
		 model.addAttribute("formAction", "/billing/save");
		 model.addAttribute("isEdit", false);
	     return "billing-form";
	} 
	
	
	// save bill
	@PostMapping("/save")
	public String saveBill(@ModelAttribute BillingRequest billingRequest) {
		billingService.createBill(billingRequest);
		return "redirect:/billing/list";
	}
	
	// edit bill
	@GetMapping("/edit/{id}")
	public String editBill(@PathVariable Long id,Model model) {
		Billing bill = billingService.getBillByID(id);
		BillingRequest billingRequest = billingService.editBill(bill);
		model.addAttribute("billingRequest", billingRequest);
		model.addAttribute("patients", patientService.getAllPatients());
		model.addAttribute("isEdit", true);
		model.addAttribute("formAction", "/billing/update");
	    model.addAttribute("billId", id);
	    return "billing-form";
	}
	
	
	// update bill
	@PostMapping("/update")
	public String updateBill(@ModelAttribute BillingRequest billingRequest, @RequestParam Long id) {
	    billingService.updateBill(id, billingRequest);
	    return "redirect:/billing/list";
	}

	
	// show all bills
	@GetMapping("/list")
	public String showAllBills(Model model) {
		List<Billing> bills = billingService.getAllBills();
		model.addAttribute("bills", bills);
		return "billing-list";
	}
	
	
	//single bills details
	@GetMapping("/view/{id}")
	public String viewBill(@PathVariable Long id, Model model) {
	    Billing bill = billingService.getBillByID(id);

	    // Calculate subtotal
	    double subtotal = bill.getSubtotal();

	    // Convert percentage values stored in bill to rupee amounts
	    double discountAmount = (subtotal * bill.getDiscount()) / 100;
	    double taxAmount = ((subtotal - discountAmount) * bill.getTax()) / 100;

	    // Calculate total amount
	    double totalAmount = subtotal - discountAmount + taxAmount;

	  
	    bill.setSubtotal(subtotal);
	    bill.setDiscount(discountAmount); 
	    bill.setTax(taxAmount);           
	    bill.setTotalAmount(totalAmount);

	    model.addAttribute("bill", bill);
	    return "billing-view";
	}

	
	
	// delete bill
	@GetMapping("delete/{id}")
	public String deleteBill(@PathVariable Long id) {
		billingService.deleteBill(id);
		return "redirect:/billing/list";

	}
	
}
