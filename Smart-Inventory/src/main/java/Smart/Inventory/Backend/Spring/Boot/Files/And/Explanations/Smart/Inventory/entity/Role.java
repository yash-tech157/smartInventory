package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.entity;

//package com.example.smartinventory.entity;

import lombok.*;

@Entity
@Table(name ="roles")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Role {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(unique = true, nullable = false)
	    private String name;

	    public Role(String name) { this.name = name; }
	    
	    
}

