package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.Controller;

import java.util.concurrent.ExecutorService;

import org.apache.catalina.servlets.DefaultServlet.SortManager.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class OrderController {

	@Autowired
	private ExecutorService orderService;
	
	@PostMapping
	
	public ResponseEntity<Order> create (@RequestBody Order order) {
		return ResponseEntity.ok(orderService.create(order));
		
	}
	
	@GetMapping("/{id}")
	
	public ResponseEntity<?>  get(@PathVariable Long id) {
		return ExecutorService.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
		
	}
	
	@PutMapping("/{id}/status")
	public ResponseEntity<Order> updateStatus(@PathVariable Long id, @RequestBody String status) {
		return ResponseEntity.ok(ExecutorService.updateStatus(id, status));
		
	}
}
