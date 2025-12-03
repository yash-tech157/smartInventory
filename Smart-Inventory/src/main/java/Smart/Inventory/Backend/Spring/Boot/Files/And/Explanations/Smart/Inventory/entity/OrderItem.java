package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.entity;

import org.hibernate.validator.constraints.UUID;

import jakarta.annotation.Generated;

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(nullable = false)

private String name;

private String sku;
private String description;
private Double price;
private Integer quantity; // current stock
public class OrderItem {

    @UUID
    @Generated(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private String productName;
    private Integer quantity;
    private Double unitPrice;
}
