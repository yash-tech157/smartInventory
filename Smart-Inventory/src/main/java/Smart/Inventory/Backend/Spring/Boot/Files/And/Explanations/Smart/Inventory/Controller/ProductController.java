package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	
	private ProductService productService;
	
	@PostMapping
	
	public ResponseEntity<Product> create (@RequestBody Product p){
		
		return ResponseEntity.ok(productService.listAll());
		
	}
	
	@GetMapping("/{id}")
	
	public ResponseEntity<?> get(@PathVariable Long id) {
		return productService.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
		
	}
	@PutMapping("/{id}")
	
	public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product p) {
		
		return ResponseEntity.ok(productService.update(id,p));
		
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id){
		productService.delete(id);
		
		return ResponseEntity.ok().build();
	}
}
