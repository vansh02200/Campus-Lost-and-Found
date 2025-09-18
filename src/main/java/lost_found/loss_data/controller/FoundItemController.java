package lost_found.loss_data.controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lost_found.loss_data.Services.FoundItemService;
import lost_found.loss_data.model.FoundItem;
// http://localhost:9090/api/found-items
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/found-items")
public class FoundItemController {
    
    private final FoundItemService foundItemService;

    public FoundItemController(FoundItemService foundItemService) {
        this.foundItemService = foundItemService;
    }
    

    @PostMapping
    public FoundItem createFoundItem(@Valid @RequestBody FoundItem foundItem) {
        return foundItemService.saveFoundItem(foundItem);
    }

    @GetMapping
    public List<FoundItem> getAllFoundItems() {
        return foundItemService.getAllFoundItems();
    }

    @GetMapping("/{id}")
    public FoundItem getFoundItemById(@PathVariable Long id) {
        return foundItemService.getFoundItemById(id);
    }

    @PutMapping("/{id}")
    public FoundItem updateFoundItem(@PathVariable Long id, @RequestBody FoundItem updatedFoundItem) {
        return foundItemService.updateFoundItem(id, updatedFoundItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFoundItem(@PathVariable Long id) {
        foundItemService.deleteFoundItem(id);
        return ResponseEntity.ok("Found item deleted successfully");
    }
}