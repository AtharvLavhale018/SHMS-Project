package com.example.SHMS.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SHMS.DTO.Inventory;
import com.example.SHMS.Repository.InventoryRepository;

@Service 
public class InventoryService {

	@Autowired
	private InventoryRepository inventoryRepo;

	// Add new inventory item
	public Inventory addInventory(Inventory inventory) {
		return inventoryRepo.save(inventory);
	}

	// Get all inventory items
	public List<Inventory> getAllInventory() {
		return inventoryRepo.findAll();
	}

	// Get inventory item by ID
	public Inventory getInventoryById(Long id) {
		return inventoryRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Inventory not found with id: " + id));
	} 

	// Update inventory item
	public Inventory updateInventory(Long id, Inventory updatedInventory) {
		Inventory existingInventory = getInventoryById(id);
		existingInventory.setItemName(updatedInventory.getItemName());
		existingInventory.setQuantity(updatedInventory.getQuantity());
		existingInventory.setExpiryDate(updatedInventory.getExpiryDate());
		return inventoryRepo.save(existingInventory);
	}

	 public Inventory addItem(Inventory item) {
	        return inventoryRepo.save(item);
	    } 
	
	// Delete inventory item
	public void deleteInventory(Long id) {
		inventoryRepo.deleteById(id);
	}

	
	// Get low Stock items (LowStock = 10)
	public List<Inventory> getLowStocksItem(Long id) {
		return inventoryRepo.findByQuantityLessThan(10);
	}



}
