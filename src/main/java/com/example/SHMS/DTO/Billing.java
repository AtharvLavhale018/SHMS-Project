package com.example.SHMS.DTO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
public class Billing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Patient patient;

    private double discount;
    private double tax;
    private double totalAmount;
    private boolean paid;
    private LocalDate invoiceDate;
    private String invoiceNumber;
    private double subtotal;
    
    
    @OneToMany(mappedBy = "billing", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BillingItem> items = new ArrayList<>();

    // Getters and Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }
    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public double getDiscount() {
        return discount;
    }
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getTax() {
        return tax;
    }
    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public boolean isPaid() {
        return paid;
    }
    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }
    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public List<BillingItem> getItems() {
        return items;
    }
    public void setItems(List<BillingItem> items) {
        this.items = items;
    }
    public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	
	 public double getSubtotal() {
	        double subtotal = 0.0;
	        if (items != null) {
	            for (BillingItem item : items) {
	                subtotal += item.getPricePerUnit() * item.getQuantity();
	            }
	        }
	        return subtotal;
	    }
	
	 // Discount in Rs
	    public double getDiscountAmount() {
	        return (getSubtotal() * discount) / 100.0;
	    }

	    // Tax in Rs (applied after discount)
	    public double getTaxAmount() {
	        double afterDiscount = getSubtotal() - getDiscountAmount();
	        return (afterDiscount * tax) / 100.0;
	    }

	    // Final Total = subtotal - discount + tax
	    public double getFinalTotal() {
	        return getSubtotal() - getDiscountAmount() + getTaxAmount();
	    }
		public void setSubtotal(double subtotal) {
			this.subtotal = subtotal;
			
		}
	
}
