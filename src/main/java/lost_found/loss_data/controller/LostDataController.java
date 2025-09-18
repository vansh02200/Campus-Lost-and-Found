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
import lost_found.loss_data.Services.LostDataService;
import lost_found.loss_data.model.LostData;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/lost-items") // Update the mapping to "lost-items"
public class LostDataController {
    private final LostDataService lostDataService;

    public LostDataController(LostDataService lostDataService) {
        this.lostDataService = lostDataService;
    }

    @PostMapping
    public LostData createLostData(@Valid @RequestBody LostData lostData) {
        return lostDataService.saveLostData(lostData);
    }

    @GetMapping
    public List<LostData> getAllLostData() {
        return lostDataService.getAllLostData();
    }

    @GetMapping("/{id}")
    public LostData getLostDataById(@PathVariable Long id) {
        return lostDataService.getLostDataById(id);
    }

    @PutMapping("/{id}")
    public LostData updateLostData(@PathVariable Long id, @RequestBody LostData updatedLostData) {
        return lostDataService.updateLostData(id, updatedLostData);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLostData(@PathVariable Long id) {
        lostDataService.deleteLostData(id);
        return ResponseEntity.ok("Lost data deleted successfully");
    }

    // @ExceptionHandler(RuntimeException.class)
    // public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
    //     return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
    // }
}