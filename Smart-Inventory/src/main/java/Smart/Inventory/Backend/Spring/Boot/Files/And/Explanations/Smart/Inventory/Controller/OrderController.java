package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

public class OrderController {

	@Autowired
	private OrderService orderService;
	
	@PostMapping
	
	public ResponseEntity<Order> create (@RequestBody Order order) {
		return ResponseEntity.ok(orderService.create(order));
		
	}
	
	@GetMapping("/{id}")
	
	public ResponseEntity<?>  get(@PathVarible Long id) {
		return orderService.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
		
	}
	
	@PutMapping("/{id}/status")
	public ResponseEntity<Order> updateStatus(@PathVariable Long id, @RequestBody String status) {
		return ResponseEntity.ok(orderService.updateStatus(id, status));
		
	}
}
