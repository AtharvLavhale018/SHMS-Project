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

import com.example.SHMS.DTO.Inventory;
import com.example.SHMS.Service.InventoryService;

@RestController
@RequestMapping("/api/inventory")
public class InventoryRestController {

	@Autowired
	private InventoryService inventoryService;
	
	
	// Add inventory items
	@PostMapping
	public Inventory addInventory(@RequestBody Inventory inventory) {
		return inventoryService.addInventory(inventory);
	}
	
	
	// Get all inventory items
	@GetMapping
	public List<Inventory> getAllInventory(){
		return inventoryService.getAllInventory();
	}
	
	
	// Get inventory by id
	@GetMapping("/{id}")
	public Inventory getInventoryById(@PathVariable Long id) {
		return inventoryService.getInventoryById(id);
	}
	
	
	
	
	// update inventory item
	@PutMapping("/{id}")
	public Inventory updateInventory(@PathVariable Long id, @RequestBody Inventory inventory) {
		return inventoryService.updateInventory(id, inventory);
	}
	
	
	// Delete inventory item
	@DeleteMapping("/{id}")
	public void deleteInventory(@PathVariable Long id) {
		 inventoryService.deleteInventory(id);
	}
	
}
