package com.example.SHMS.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.SHMS.DTO.Inventory;
import com.example.SHMS.Service.InventoryService;

@Controller
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    // Show all inventory items
    @GetMapping
    public String showInventory(Model model) {
        List<Inventory> inventoryItems = inventoryService.getAllInventory();
        markExpiredItems(inventoryItems);
        model.addAttribute("inventoryItems", inventoryItems);
        return "inventory";
    }

    // Search inventory by name or keyword
    @GetMapping("/search")
    public String searchInventory(@RequestParam(value = "search", required = false) String search, Model model) {
        List<Inventory> inventoryItems = inventoryService.getAllInventory(); // You can later apply filtering based on 'search'
        markExpiredItems(inventoryItems);
        model.addAttribute("inventoryItems", inventoryItems);
        model.addAttribute("search", search);
        return "inventory";
    }
 
    // Show only low stock items
    @GetMapping("/lowStock")
    public String viewLowStockItems(Model model) {
        List<Inventory> lowStockItems = inventoryService.getLowStocksItem(null); // Can be enhanced with filter parameters
        markExpiredItems(lowStockItems);
        model.addAttribute("inventoryItems", lowStockItems);
        return "inventory";
    }

    // Show the edit form for a particular inventory item
    @GetMapping("/edit/{id}")
    public String editInventoryItem(@PathVariable Long id, Model model) {
        Inventory item = inventoryService.getInventoryById(id);
        if (item.getExpiryDate() != null) {
            item.setExpired(item.getExpiryDate().isBefore(LocalDate.now()));
        }
        model.addAttribute("item", item);
        return "inventoryEdit";
    }

    // Redirect from /inventory/{id} to /inventory/edit/{id}
    @GetMapping("/{id}")
    public String redirectToEdit(@PathVariable Long id) {
        return "redirect:/inventory/edit/" + id;
    }

    // Handle update form submission
    @PostMapping("/update/{id}")
    public String updateInventory(@PathVariable Long id, @ModelAttribute("item") Inventory updatedItem) {
        inventoryService.updateInventory(id, updatedItem);
        return "redirect:/inventory/edit/" + id; // Redirect to the edit page to show updated data
    }

    // Helper method to mark expired items
    private void markExpiredItems(List<Inventory> items) {
        LocalDate today = LocalDate.now();
        for (Inventory item : items) {
            if (item.getExpiryDate() != null) {
                item.setExpired(item.getExpiryDate().isBefore(today));
            }
        }
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("item", new Inventory());
        return "inventoryAddItem";
    }

    @PostMapping("/add")
    public String addItem(@ModelAttribute Inventory item) {
        inventoryService.addItem(item); 
        return "redirect:/inventory";
    }

}
