package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import id.*;


@Entity
@Table (name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private String name;

	    private String sku;
	    private String description;
	    private Double price;
	    private Integer quantity; // current stock
}
