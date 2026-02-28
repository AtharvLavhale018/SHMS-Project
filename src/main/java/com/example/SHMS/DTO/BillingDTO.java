package com.example.SHMS.DTO;

import java.time.LocalDate;
import java.util.List;

public class BillingDTO {

    private Long id;
    private Long patientId;
    private double discount;
    private double tax;
    private double totalAmount;
    private boolean paid;
    private LocalDate invoiceDate;
    private List<BillingItem> items;
    private Double amount; 
    private LocalDate date;
    private String status;
	private String invoiceNumber;
	private String description;
	private double subtotal;
	
    
 
    public BillingDTO(Billing bill) {
    	 this.invoiceNumber = bill.getInvoiceNumber();
         this.amount = bill.getTotalAmount();
         this.date = bill.getInvoiceDate();
         this.status = bill.isPaid() ? "PAID" : "PENDING";
         this.description = "Invoice for patient";
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	// Derived fields
    public double getSubtotal() {
        double discounted = totalAmount / (1 + (tax / 100));
        return discounted / (1 - (discount / 100));
    }

    public double getDiscountAmount() {
        return getSubtotal() * (discount / 100);
    }

    public double getTaxAmount() {
        double discounted = getSubtotal() - getDiscountAmount();
        return discounted * (tax / 100);
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getPatientId() {
        return patientId;
    }
    public void setPatientId(Long patientId) {
        this.patientId = patientId;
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
    public void setSubtotal(double subtotal) {
		this.subtotal = subtotal;
	}
}
