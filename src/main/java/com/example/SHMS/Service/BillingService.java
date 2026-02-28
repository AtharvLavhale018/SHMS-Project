package com.example.SHMS.Service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SHMS.DTO.Billing;
import com.example.SHMS.DTO.BillingItem;
import com.example.SHMS.DTO.BillingRequest;
import com.example.SHMS.DTO.Patient;
import com.example.SHMS.Repository.BillingItemRepository;
import com.example.SHMS.Repository.BillingRepository;
import com.example.SHMS.Repository.PatientRepository;

@Service
public class BillingService {

	@Autowired
	BillingRepository billingRepo;

	@Autowired
	BillingItemRepository billingItemRepo;

	@Autowired
	PatientRepository patientRepo;

	// create a full bill
	public Billing createBill(BillingRequest request) {
		// 1. Get patient
		Patient patient = patientRepo.findById(request.getPatientId())
				.orElseThrow(() -> new RuntimeException("Patient not found"));

		// 2. create billing
		Billing billing = new Billing();
		billing.setPatient(patient);
		billing.setInvoiceDate(request.getInvoiceDate() != null ? request.getInvoiceDate() : LocalDate.now());
		billing.setPaid(request.isPaid());

		// 3. calculate subTotal
		double subTotal = 0.0;
		for (BillingItem item : request.getItems()) {
			subTotal = subTotal + item.getQuantity() * item.getPricePerUnit();

		}

		// 4. Apply discount & tax
		double discount = request.getDiscount();
		double tax = request.getTax();
		double discountedAmount = subTotal - (subTotal * (discount / 100));
		double totalAmount = discountedAmount + (discountedAmount * (tax / 100));

		billing.setTotalAmount(totalAmount);
		billing.setDiscount(discount);
		billing.setTax(tax);

		// 5. save billing
		Billing savedBilling = billingRepo.save(billing);

		// 6. save billing items
		for (BillingItem item : request.getItems()) {
			item.setBilling(savedBilling);
			billingItemRepo.save(item);
		}

		return savedBilling;
	}
	
	
	// edit bill
	public BillingRequest editBill(Billing bill) {
		BillingRequest req = new BillingRequest();
		req.setPatientId(bill.getPatient().getId());
		req.setInvoiceDate(bill.getInvoiceDate());
		req.setPaid(bill.isPaid());
		req.setDiscount(bill.getDiscount());
		req.setTax(bill.getTax());
		req.setItems(bill.getItems());
		return req;
	}
	 
	

	// update bill
	public Billing updateBill(Long id, BillingRequest request) {
	    Billing bill = billingRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Bill not found"));

	    Patient patient = patientRepo.findById(request.getPatientId())
	            .orElseThrow(() -> new RuntimeException("Patient not found"));

	    bill.setPatient(patient);
	    bill.setInvoiceDate(request.getInvoiceDate() != null ? request.getInvoiceDate() : LocalDate.now());
	    bill.setPaid(request.isPaid());

	    billingItemRepo.deleteAll(bill.getItems());
	    bill.getItems().clear();

	    double subTotal = 0.0;
	    for (BillingItem item : request.getItems()) {
	        subTotal += item.getQuantity() * item.getPricePerUnit();
	    }

	    double discount = request.getDiscount();
	    double tax = request.getTax();
	    double discountedAmount = subTotal - (subTotal * (discount / 100));
	    double totalAmount = discountedAmount + (discountedAmount * (tax / 100));

	    bill.setTotalAmount(totalAmount);
	    bill.setDiscount(discount);
	    bill.setTax(tax);

	    for (BillingItem item : request.getItems()) {
	        BillingItem newItem = new BillingItem();
	        newItem.setDescription(item.getDescription());
	        newItem.setQuantity(item.getQuantity());
	        newItem.setPricePerUnit(item.getPricePerUnit());
	        newItem.setBilling(bill);
	        bill.getItems().add(newItem);
	    }

	    return billingRepo.save(bill);
	}


	// get all bills
	public List<Billing> getAllBills() {
		return billingRepo.findAll();
	}

	// get bill by id
	public Billing getBillByID(Long id) {
		return billingRepo.findById(id).orElseThrow(() -> new RuntimeException("Billing not found"));
	}

	// delete bill
	public void deleteBill(Long id) {
		billingRepo.deleteById(id);
	}

}
