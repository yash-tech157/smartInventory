package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.entity;

import lombok.*;
import jakarta.annotation.Generated;
import jakarta.persistance.*;
import java.util.Set;

import org.hibernate.validator.constraints.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
	 @ID
	    @Generated(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(unique = true, nullable = false)
	    private String username;

	    @Column(nullable = false)
	    private String password;

	    private String fullName;

	    @ManyToMany(fetch = FetchType.EAGER)
	    @JoinTable(name = "user_roles",
	        joinColumns = @JoinColumn(name = "user_id"),
	        inverseJoinColumns = @JoinColumn(name = "role_id"))
	    private Set<Role> roles;

}
